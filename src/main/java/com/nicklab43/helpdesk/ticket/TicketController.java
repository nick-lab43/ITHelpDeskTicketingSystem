package com.nicklab43.helpdesk.ticket;
import com.nicklab43.helpdesk.user.*;import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/tickets") public class TicketController {private final TicketService service;private final UserRepository users;public TicketController(TicketService service,UserRepository users){this.service=service;this.users=users;}private Role role(Authentication a){return users.findByEmailIgnoreCase(a.getName()).orElseThrow().getRole();}
@PostMapping @ResponseStatus(HttpStatus.CREATED) public TicketResponse create(@Valid @RequestBody TicketRequest r,Authentication a){return service.create(r,a.getName());}
@GetMapping public List<TicketResponse> list(Authentication a){return service.list(a.getName(),role(a));}
@GetMapping("/{id}") public TicketResponse get(@PathVariable Long id,Authentication a){return service.get(id,a.getName(),role(a));}
@PutMapping("/{id}") public TicketResponse update(@PathVariable Long id,@Valid @RequestBody TicketRequest r,Authentication a){return service.update(id,r,a.getName(),role(a));}
@PatchMapping("/{id}/assign") public TicketResponse assign(@PathVariable Long id,@Valid @RequestBody AssignmentRequest r,Authentication a){return service.assign(id,r.assigneeId(),a.getName(),role(a));}
@PatchMapping("/{id}/status") public TicketResponse status(@PathVariable Long id,@Valid @RequestBody StatusRequest r,Authentication a){return service.changeStatus(id,r.status(),a.getName(),role(a));}
@GetMapping("/{id}/history") public List<TicketHistoryResponse> history(@PathVariable Long id,Authentication a){return service.getHistory(id,a.getName(),role(a));}
@GetMapping("/{id}/comments") public List<TicketCommentResponse> comments(@PathVariable Long id,Authentication a){return service.getComments(id,a.getName(),role(a));}
@PostMapping("/{id}/comments") @ResponseStatus(HttpStatus.CREATED) public TicketCommentResponse addComment(@PathVariable Long id,@Valid @RequestBody TicketCommentRequest r,Authentication a){return service.addComment(id,r.content(),a.getName(),role(a));}
@DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id,Authentication a){service.delete(id,role(a));}}