package com.example.democss;


import com.example.democss.model.BookingSeat;
import com.example.democss.model.Member;
import com.example.democss.model.Movie;
import com.example.democss.model.Seat;

import com.example.democss.model.Theater;


import jakarta.servlet.http.HttpSession;

import com.example.democss.model.Showtime;
import com.example.democss.Repository.MemberRepository;
import com.example.democss.Repository.MovieRepository;
import com.example.democss.Repository.SeatRepository;
import com.example.democss.Repository.ShowtimeRepository;
import com.example.democss.Repository.TheaterRepository;
import com.example.democss.mail.MailService;
import com.example.democss.Repository.BookingRepository;
import com.example.democss.Repository.BookingSeatRepository;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class app {
   

    @Autowired
    private MemberRepository repository;
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private SeatRepository seatRepository;
     @Autowired
    private TheaterRepository theaterRepository;
     @Autowired
    private ShowtimeRepository showtimeRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingSeatRepository bookingseatRepository;

    @Autowired
    private MailService mailService;

   @GetMapping("/")
    public String index() {
        return "indexchat";
    }
   


    @RequestMapping("/hello")
    public String showList(Model model) {
       
        List<Member> member = repository.findAll();
        model.addAttribute("member", member);
       
       
        return "hello"; // templates/hello.html
    }

    @RequestMapping("/add")
    public String listCategory(Member c ,HttpSession session, Model model) {
      
        
        String email =c.getEmail();
        String code = String.valueOf((int)((Math.random() * 900000) + 100000));
      repository.save(c);
        session.setAttribute("verifyCode", code);
        session.setAttribute("verifyEmail", email);
        
        mailService.sendVerificationCode(email, code);
        model.addAttribute("message", "驗證碼已寄到：" + email);


         repository.save(c);
        
        return "hello";
    }
     
    
    @RequestMapping("/checkAccount")
    @ResponseBody
    public String checkAccount(@RequestParam String account) {
        Member member = repository.findByAccount(account);
        return (member != null) ? "exist" : "ok";
    }


    @RequestMapping("/movie")
    public String movie(Model model) {
        List<Movie> movies = movieRepository.findAll();
        List<Seat> seat = seatRepository.findAll();

        List<Theater> theaters = theaterRepository.findAll();
        model.addAttribute("showtimes", showtimeRepository.findAll());
        model.addAttribute("theaters", theaters);
        model.addAttribute("movies", movies);
        model.addAttribute("seat", seat);
       
        return "movie"; // templates/hello.html
    }

    @GetMapping("/seats")
    public String showSeats(@RequestParam Integer showtimeId, Model model) {
        Showtime showtime = showtimeRepository.findById(showtimeId).orElseThrow(() -> new RuntimeException("查無唱次"));
        List<Seat> seats = seatRepository.findByTheaterId(showtime.getTheater().getId());
        List<Integer> bookedSeatIds = bookingRepository.findBookedSeatIds(showtimeId);
        Theater theater = showtime.getTheater();
        model.addAttribute("showtime", showtime);
        model.addAttribute("seats", seats);
        model.addAttribute("booked", bookedSeatIds);
        model.addAttribute("theater",theater) ;
        return "seat-select";
    }
       
    @RequestMapping("/getTheaters")
    @ResponseBody
    public List<Theater> getTheaters(@RequestParam Integer movieId) {
        return showtimeRepository.findTheatersByMovie(movieId);
    }

    @RequestMapping("/getDates")
    @ResponseBody
    public List<Showtime> getDates(@RequestParam Integer movieId, @RequestParam Integer theaterId) {
        try {
    return showtimeRepository.findDatesByMovieAndTheater(movieId, theaterId);
} catch (Exception e) {
    e.printStackTrace();  // 印出真正錯誤的詳細資訊
    return new ArrayList<>(); // 讓頁面不會直接爆炸
}
    }

    @RequestMapping("/getTimes")
    @ResponseBody
    public List<Showtime> getTimes(@RequestParam Integer movieId, @RequestParam Integer theaterId, @RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {

       java.sql.Date x=java.sql.Date.valueOf(date);
      
        System.out.println("哈哈"+x+"哈哈");
        List<Showtime> times= showtimeRepository.findTimes(movieId, theaterId, date);
        System.out.println("印出"+times);
        return times;
       
    }
    
    @RequestMapping("/getSeatsByShowtimeId")
    @ResponseBody
    public Map<String, Object> getSeatsByShowtimeId(@RequestParam Integer showtimeId) {
    Showtime showtime = showtimeRepository.findById(showtimeId).orElseThrow();
    Theater theater = showtime.getTheater();
    Map<String, Object> result = new HashMap<>();
    result.put("rows", theater.getRows());
    result.put("cols", theater.getCols());
    
    List<BookingSeat> bookedSeats = bookingseatRepository.findByShowtimeId(showtimeId);
    List<Map<String, Integer >> booked = bookedSeats.stream()
            .map(bs -> Map.of(
                "row", bs.getSeat().getRowName(),
                "col", bs.getSeat().getColNumber()
            ))
            .toList();

    result.put("booked", booked);
    return result;
}


@PostMapping("/submitBookingSeats")
@ResponseBody
public String submitBookingSeats(@RequestBody List<Map<String, Integer>> selectedSeats,
                                                    @RequestParam Integer showtimeId) {
    Showtime showtime = showtimeRepository.findById(showtimeId).orElseThrow();
    Integer  threaterId=showtime.getTheater().getId();

    for (Map<String, Integer> seat : selectedSeats) {
        Integer row = seat.get("row");
        Integer col = seat.get("col");

       Optional<Seat>  targetSeat = seatRepository.findSeatByTheaterIdAndRowAndCol(threaterId,row,col);
          Seat seats =targetSeat.orElseThrow();
        BookingSeat bs = new BookingSeat();
        bs.setSeat(seats);
        bs.setShowtime(showtime);
        bookingseatRepository.save(bs);
    }

    return "success";
}


    
    @RequestMapping("/movies")
      public String showMovies(Model model) {
        List<Movie> movies = movieRepository.findAll();
        List<Seat> seat = seatRepository.findAll();

        List<Theater> theaters = theaterRepository.findAll();
        model.addAttribute("showtimes", showtimeRepository.findAll());
        model.addAttribute("theaters", theaters);
        model.addAttribute("movies", movies);
        model.addAttribute("seat", seat);
        return "movies"; // 對應 resources/templates/movies.html
    }

   


    @GetMapping("/index")
    public String showList1() {
      
       
        return "index"; // templates/hello.html
    }

      @GetMapping("/hello1")
    public String showList11() {
      
       
        return "service-details"; // templates/hello.html
    }


    @GetMapping("/hello2")
    public String showList2() {
      
       
        return "starter-page"; // templates/hello.html
    }

     @GetMapping("/hello3")
    public String showList3() {
      
       
        return "seat-select"; // templates/hello.html
    }

     @GetMapping("/hello4")
    public String showList4() {
    //   用這個
       
        return "portfolio-details"; // templates/hello.html
    }
}
