# Bai 4 - Wizard Form dang ky nha ban hang

## 1. Hai giai phap mang du lieu qua 3 trang HTML

### Giai phap 1: dung `<input type="hidden">` trong Thymeleaf

Y tuong:

- Sau khi submit buoc 1, server render buoc 2 va nhung lai du lieu cu vao cac field hidden.
- Sau khi submit buoc 2, server nhan du lieu moi cua buoc 2 kem du lieu hidden cua buoc 1.
- Buoc 3 tiep tuc cach nay, cuoi cung moi save DB 1 lan duy nhat.

Vi du:

```html
<input type="hidden" name="fullName" th:value="${form.fullName}">
<input type="hidden" name="email" th:value="${form.email}">
<input type="hidden" name="phone" th:value="${form.phone}">
```

Nhan xet:

- Uu diem: khong ton session tam tren server, de hieu luc dau.
- Nhuoc diem: nguoi dung co the F12 sua hidden input, template phinh to khi so field lon.

### Giai phap 2: dung `@SessionAttributes` trong Spring MVC

Y tuong:

- Tao 1 object form dung chung cho ca wizard.
- Submit buoc 1 xong thi Spring giu object nay trong session.
- Buoc 2 bind tiep vao chinh object dang nam trong session.
- Buoc 3 doc lai object, save DB 1 lan duy nhat, roi clear session.

Vi du:

```java
@Controller
@SessionAttributes("merchantRegistration")
public class MerchantRegistrationController {
    @ModelAttribute("merchantRegistration")
    public MerchantRegistrationForm merchantRegistration() {
        return new MerchantRegistrationForm();
    }
}
```

Nhan xet:

- Uu diem: du lieu trung gian nam o server, client khong sua truc tiep duoc object session.
- Nhuoc diem: neu quen clear session thi RAM server se bi giu du lieu rac.

## 2. Bang so sanh va lua chon

| Tieu chi | Hidden Input | `@SessionAttributes` |
|---|---|---|
| Bao mat | Thap hon, user co the sua HTML hidden bang F12 | Cao hon, data trung gian nam o server |
| Do phuc tap code | Don gian khi form it field, roi khi form lon | Can hieu session, nhung gon hon khi form nhieu buoc |
| Rui ro phong RAM server | Thap | Co neu khong don session sau khi save xong |

Ket luan:

- Giai phap an toan hon la `@SessionAttributes`.
- Dieu kien bat buoc la phai clear session ngay sau khi luu DB thanh cong bang `SessionStatus.setComplete()`.
- De giam session rac do user bo do giua buoc 1/2, source nay cau hinh them `server.servlet.session.timeout=15m`.

## 3. Cach trien khai trong source nay

Stack:

- Spring Boot 3
- Spring MVC + Thymeleaf
- Spring Data JPA + H2

Luong xu ly:

1. `GET /merchant-registration/step-1`: nhap thong tin ca nhan.
2. `POST /merchant-registration/step-1`: validate va dua form vao session.
3. `GET/POST /merchant-registration/step-2`: nhap thong tin gian hang.
4. `GET /merchant-registration/step-3`: xem man xac nhan.
5. `POST /merchant-registration/complete`: save DB 1 lan va clear session.

Doan cleanup RAM bat buoc:

```java
MerchantSeller savedMerchant = merchantRegistrationService.register(merchantRegistration);
sessionStatus.setComplete();
```

Luu y bo sung:

- `setComplete()` chi xoa session cho luong da hoan tat.
- User bo do giua quy trinh van can session timeout de tu dong thu hoi RAM sau mot khoang thoi gian.

File chinh:

- `src/main/java/org/example/bai4ss9/controller/MerchantRegistrationController.java`
- `src/main/java/org/example/bai4ss9/service/MerchantRegistrationService.java`
- `src/main/resources/templates/merchant-registration/`

## 4. Chay ung dung

Yeu cau:

- JDK 17+

Lenh:

```bash
./gradlew bootRun
```

URL:

- `http://localhost:8080/`
- `http://localhost:8080/h2-console`

Thong tin H2:

- JDBC URL: `jdbc:h2:mem:rikkeimall`
- User: `sa`
- Password: de trong
