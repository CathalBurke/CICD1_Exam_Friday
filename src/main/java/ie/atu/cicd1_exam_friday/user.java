package ie.atu.cicd1_exam_friday;

@ALLARGSCONSTRUCTOR
@NOARGSCONSTRUCTOR
@Entity
public class user {

    @NotBlank
    private String attendeeName;

    @Email
    private String email;

    @Pattern(regexp = "TK-[09]{4}")
    private String ticketCode;

    @Positive
    private int quantity;
}