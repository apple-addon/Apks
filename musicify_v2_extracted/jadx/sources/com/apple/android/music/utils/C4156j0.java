package com.apple.android.music.utils;

import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: com.apple.android.music.utils.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4156j0 {
    public static final String a() {
        String strB = b("7.0.3");
        String strB2 = b("1626");
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.l.f(RELEASE, "RELEASE");
        String strB3 = b(RELEASE);
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.l.f(BRAND, "BRAND");
        String strB4 = b(BRAND);
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.l.f(MODEL, "MODEL");
        String strB5 = b(MODEL);
        String DEVICE = Build.DEVICE;
        kotlin.jvm.internal.l.f(DEVICE, "DEVICE");
        return F9.j.c("(function() { var androidRadio = document.getElementById('android');if (androidRadio) {androidRadio.checked = true;}document.addEventListener('submit', function(e) {var commentField = document.getElementById('feedback_comment');if (!commentField) { return; }var config = '", String.format("version: %s (%s) | Android %s | brand: %s | model: %s | codename: %s", Arrays.copyOf(new Object[]{strB, strB2, strB3, strB4, strB5, b(DEVICE)}, 6)), "';if (commentField.value.indexOf(config) !== -1) { return; }commentField.value = commentField.value + '\\n' + config;}, true);var devicesClass = document.getElementsByClassName('form-group form-fieldset-group devices checkbox-group');if (devicesClass && devicesClass.length > 0) {var grouping = devicesClass[0];grouping.style.display = 'none';}})()");
    }

    public static String b(String str) {
        return Gj.w.B(Gj.w.B(str, "\\", "\\\\"), "'", "\\'");
    }
}
