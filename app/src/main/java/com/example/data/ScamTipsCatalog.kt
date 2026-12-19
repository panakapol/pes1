package com.example.data

enum class TipIconType {
    SHIELD,
    BANK,
    PHONE,
    NOTIFICATION
}

data class HomeCarouselTip(
    val id: String,
    val badge: String,
    val title: String,
    val subtitle: String
)

data class ScamTipDetail(
    val id: String,
    val title: String,
    val summary: String,
    val iconType: TipIconType,
    val redFlags: List<String>,
    val whatToDo: List<String>
)

object ScamTipsCatalog {
    val thaiBanks: List<String> = listOf(
        "ธนาคารกสิกรไทย",
        "ธนาคารไทยพาณิชย์",
        "ธนาคารกรุงไทย",
        "ธนาคารกรุงเทพ",
        "ธนาคารกรุงศรีอยุธยา",
        "ธนาคารทหารไทยธนชาต (ttb)",
        "ธนาคารออมสิน",
        "พร้อมเพย์ (PromptPay)"
    )

    val scamPatterns: List<String> = listOf(
        "แอบอ้างเจ้าหน้าที่รัฐ",
        "ชวนลงทุนกำไรสูงเกินจริง",
        "แอบอ้างเป็นญาติขอเงินด่วน",
        "ลิงก์พัสดุและ SMS ปลอม",
        "บัญชีม้าหลอกโอนเงินออนไลน์",
        "หลอกขอรหัส OTP / ข้อมูลธนาคาร"
    )

    val homeCarouselTips: List<HomeCarouselTip> = listOf(
        HomeCarouselTip(
            id = "calm_transfer",
            badge = "ทริคกันมิจฉาชีพ",
            title = "ใจเย็น ๆ อย่าเพิ่งรีบโอนเงิน",
            subtitle = "ถ้าถูกเร่งให้โอนทันที นั่นคือสัญญาณมิจฉาชีพเด้อ"
        ),
        HomeCarouselTip(
            id = "no_otp",
            badge = "ทริคกันมิจฉาชีพ",
            title = "ไม่บอกรหัส OTP กับใครเด้อ",
            subtitle = "ธนาคารไม่เคยโทรมาขอรหัสจากคุณ"
        ),
        HomeCarouselTip(
            id = "police_never_transfer",
            badge = "ทริคกันมิจฉาชีพ",
            title = "ตำรวจ ไม่สั่งโอนเงินทางโทรศัพท์",
            subtitle = "วางสายแล้วโทรกลับเบอร์จริงของหน่วยงานก่อนเด้อ"
        )
    )

    val detailedTips: List<ScamTipDetail> = listOf(
        ScamTipDetail(
            id = "gov_impersonation",
            title = "แอบอ้างเป็นเจ้าหน้าที่รัฐ",
            summary = "หน่วยงานรัฐไม่โทรมาให้โอนเงินตรวจสอบ",
            iconType = TipIconType.SHIELD,
            redFlags = listOf(
                "อ้างว่าคุณมีคดีฟอกเงิน พัสดุผิดกฎหมาย หรือหมายจับ",
                "ขู่ให้โอนเงินเข้าบัญชี 'ตรวจสอบทรัพย์สิน' เพื่อแสดงความบริสุทธิ์",
                "สั่งห้ามบอกใครและห้ามวางสายระหว่างทำรายการ"
            ),
            whatToDo = listOf(
                "วางสายทันที ไม่ต้องกลัวคำขู่",
                "โทรตรวจสอบกับหน่วยงานโดยตรง หรือสายด่วน 1441",
                "จำไว้เสมอ: ตำรวจ ศาล และสรรพากรไม่สั่งโอนเงินผ่านโทรศัพท์"
            )
        ),
        ScamTipDetail(
            id = "fake_investment",
            title = "ชวนลงทุนกำไรสูงเกินจริง",
            summary = "ยิ่งเร่งให้รีบโอน ยิ่งต้องสงสัย",
            iconType = TipIconType.BANK,
            redFlags = listOf(
                "การันตีผลตอบแทนสูงผิดปกติภายในไม่กี่ชั่วโมงหรือกี่วัน",
                "ให้โหลดแอปนอกสโตร์หรือโอนเข้าบัญชีบุคคลธรรมดา",
                "ช่วงแรกถอนเงินได้จริง แล้วหลอกให้เติมเงินก้อนใหญ่ก่อนล็อกบัญชี"
            ),
            whatToDo = listOf(
                "ตรวจสอบรายชื่อผู้ให้บริการกับ ก.ล.ต. ก่อนลงทุนเสมอ",
                "นำเลขบัญชีมาตรวจในแอปเจ้าหลอกข่อยก่อนโอนทุกครั้ง",
                "อย่าโอนเงินเพิ่มเพื่อ 'ปลดล็อก' หรือ 'จ่ายภาษี' การถอนเงิน"
            )
        ),
        ScamTipDetail(
            id = "urgent_relative",
            title = "ญาติขอเงินด่วน",
            summary = "วางสายแล้วโทรหาญาติโดยตรงก่อนโอน",
            iconType = TipIconType.PHONE,
            redFlags = listOf(
                "โทรมาจากเบอร์แปลกหรือบัญชีแชตใหม่ แล้วอ้างว่าเปลี่ยนเบอร์",
                "อ้างเหตุฉุกเฉิน เช่น รถชน เข้าโรงพยาบาล ต้องใช้เงินเดี๋ยวนี้",
                "ขอให้โอนเข้าบัญชีชื่อคนอื่นที่ไม่ใช่ชื่อญาติ"
            ),
            whatToDo = listOf(
                "วางสายก่อนแล้วโทรกลับเบอร์เดิมของญาติหรือคนในครอบครัว",
                "สังเกตชื่อบัญชีก่อนกดยืนยันโอนเงินทุกครั้ง",
                "ตั้งคำถามส่วนตัวที่รู้กันเฉพาะในครอบครัวเพื่อยืนยันตัวตน"
            )
        ),
        ScamTipDetail(
            id = "fake_parcel_sms",
            title = "ลิงก์พัสดุและ SMS ปลอม",
            summary = "อย่ากดลิงก์จากเบอร์ที่ไม่รู้จัก",
            iconType = TipIconType.NOTIFICATION,
            redFlags = listOf(
                "ข้อความอ้างว่ามีพัสดุตกค้าง คะแนนหมดอายุ หรือคืนเงินค่าไฟ",
                "แนบลิงก์สั้นแปลก ๆ หรือให้ดาวน์โหลดไฟล์ .apk",
                "หน้าเว็บปลอมขอเลขบัตรประชาชน รหัสผ่าน หรือรหัส OTP"
            ),
            whatToDo = listOf(
                "ไม่กดลิงก์และไม่กรอกข้อมูลส่วนตัวจาก SMS แปลกหน้า",
                "เช็กสถานะพัสดุผ่านแอปทางการของขนส่งโดยตรง",
                "หากเผลอกดหรือกรอกข้อมูล ให้รีบโทรอายัดบัญชีธนาคารและโทร 1441"
            )
        )
    )
}
