package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4156j0 {
    public static final java.lang.String a() {
            java.lang.String r0 = "7.0.3"
            java.lang.String r1 = b(r0)
            java.lang.String r0 = "1626"
            java.lang.String r2 = b(r0)
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            java.lang.String r3 = "RELEASE"
            kotlin.jvm.internal.l.f(r0, r3)
            java.lang.String r3 = b(r0)
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r4 = "BRAND"
            kotlin.jvm.internal.l.f(r0, r4)
            java.lang.String r4 = b(r0)
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r5 = "MODEL"
            kotlin.jvm.internal.l.f(r0, r5)
            java.lang.String r5 = b(r0)
            java.lang.String r0 = android.os.Build.DEVICE
            java.lang.String r6 = "DEVICE"
            kotlin.jvm.internal.l.f(r0, r6)
            java.lang.String r6 = b(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            r1 = 6
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "version: %s (%s) | Android %s | brand: %s | model: %s | codename: %s"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.String r1 = "(function() { var androidRadio = document.getElementById('android');if (androidRadio) {androidRadio.checked = true;}document.addEventListener('submit', function(e) {var commentField = document.getElementById('feedback_comment');if (!commentField) { return; }var config = '"
            java.lang.String r2 = "';if (commentField.value.indexOf(config) !== -1) { return; }commentField.value = commentField.value + '\\n' + config;}, true);var devicesClass = document.getElementsByClassName('form-group form-fieldset-group devices checkbox-group');if (devicesClass && devicesClass.length > 0) {var grouping = devicesClass[0];grouping.style.display = 'none';}})()"
            java.lang.String r0 = F9.j.c(r1, r0, r2)
            return r0
    }

    public static java.lang.String b(java.lang.String r2) {
            java.lang.String r0 = "\\"
            java.lang.String r1 = "\\\\"
            java.lang.String r2 = Gj.w.B(r2, r0, r1)
            java.lang.String r0 = "'"
            java.lang.String r1 = "\\'"
            java.lang.String r2 = Gj.w.B(r2, r0, r1)
            return r2
    }
}
