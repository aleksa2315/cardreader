package rs.aleksa.rfid.member;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) { this.memberService = memberService; }

    @GetMapping
    public List<MemberDtos.MemberResponse> all() { return memberService.getAll(); }

    @PostMapping
    public MemberDtos.MemberResponse create(@RequestBody MemberDtos.CreateMemberRequest request) { return memberService.create(request); }

    @PutMapping("/{id}")
    public MemberDtos.MemberResponse update(@PathVariable UUID id, @RequestBody MemberDtos.UpdateMemberRequest request) { return memberService.update(id, request); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) { memberService.delete(id); }
}
