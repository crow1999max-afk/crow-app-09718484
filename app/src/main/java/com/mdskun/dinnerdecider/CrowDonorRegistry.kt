package com.mdskun.dinnerdecider

/** سجلّ مانحي الغراب: ملفات جاهزة من مشاريع مرخّصة موحّدة داخل التطبيق. */
object CrowDonorRegistry {
    val donorTypes: List<Class<*>> = listOf(
        com.mdskun.dinnerdecider.crowdonors.donor2.WheelSpinAnim::class.java,
        com.mdskun.dinnerdecider.crowdonors.donor2.Plan::class.java,
        com.mdskun.dinnerdecider.crowdonors.donor3.OvalWheelPath::class.java)
    val donorSources: List<String> = listOf(
        "laurentyhuel/SpinWheelCompose (Apache-2.0) — app/src/main/java/com/lyh/spintest/util/ColorUtil.kt ← app/src/main/java/com/mdskun/dinnerdecider/crowdonors/donor1/ColorUtil.kt",
        "fosterbarnes/RNGesus (MIT) — app/src/main/java/com/fosterbarnes/rngesus/WheelSpinAnim.kt ← app/src/main/java/com/mdskun/dinnerdecider/crowdonors/donor2/WheelSpinAnim.kt",
        "myriadmobile/fortune (MIT) — app/src/main/java/com/myriadmobile/fortune/paths/OvalWheelPath.java ← app/src/main/java/com/mdskun/dinnerdecider/crowdonors/donor3/OvalWheelPath.java")
}
