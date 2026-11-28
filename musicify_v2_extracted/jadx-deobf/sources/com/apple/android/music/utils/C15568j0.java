package com.apple.android.music.utils;

import android.os.Build;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1732w;

/* JADX INFO: renamed from: com.apple.android.music.utils.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15568j0 {
    /* JADX INFO: renamed from: a */
    public static final String m19459a() {
        String strM19460b = m19460b("7.0.3");
        String strM19460b2 = m19460b("1626");
        String RELEASE = Build.VERSION.RELEASE;
        C19981l.m26524f(RELEASE, "RELEASE");
        String strM19460b3 = m19460b(RELEASE);
        String BRAND = Build.BRAND;
        C19981l.m26524f(BRAND, "BRAND");
        String strM19460b4 = m19460b(BRAND);
        String MODEL = Build.MODEL;
        C19981l.m26524f(MODEL, "MODEL");
        String strM19460b5 = m19460b(MODEL);
        String DEVICE = Build.DEVICE;
        C19981l.m26524f(DEVICE, "DEVICE");
        return C1364j.m2297c("(function() { var androidRadio = document.getElementById('android');if (androidRadio) {androidRadio.checked = true;}document.addEventListener('submit', function(e) {var commentField = document.getElementById('feedback_comment');if (!commentField) { return; }var config = '", String.format("version: %s (%s) | Android %s | brand: %s | model: %s | codename: %s", Arrays.copyOf(new Object[]{strM19460b, strM19460b2, strM19460b3, strM19460b4, strM19460b5, m19460b(DEVICE)}, 6)), "';if (commentField.value.indexOf(config) !== -1) { return; }commentField.value = commentField.value + '\\n' + config;}, true);var devicesClass = document.getElementsByClassName('form-group form-fieldset-group devices checkbox-group');if (devicesClass && devicesClass.length > 0) {var grouping = devicesClass[0];grouping.style.display = 'none';}})()");
    }

    /* JADX INFO: renamed from: b */
    public static String m19460b(String str) {
        return C1732w.m2970B(C1732w.m2970B(str, "\\", "\\\\"), "'", "\\'");
    }
}
