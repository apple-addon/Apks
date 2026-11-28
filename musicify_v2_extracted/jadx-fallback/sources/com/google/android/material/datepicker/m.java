package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54686d;

    public m(com.google.android.material.datepicker.j r1) {
            r0 = this;
            r0.f54686d = r1
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r2, p488y2.j r3) {
            r1 = this;
            android.view.View$AccessibilityDelegate r0 = r1.f82839a
            android.view.accessibility.AccessibilityNodeInfo r3 = r3.f84798a
            r0.onInitializeAccessibilityNodeInfo(r2, r3)
            com.google.android.material.datepicker.j r1 = r1.f54686d
            android.view.View r2 = r1.f54668H
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L19
            r2 = 2132019039(0x7f14075f, float:1.9676402E38)
            java.lang.String r1 = r1.getString(r2)
            goto L20
        L19:
            r2 = 2132019037(0x7f14075d, float:1.9676398E38)
            java.lang.String r1 = r1.getString(r2)
        L20:
            r3.setHintText(r1)
            return
    }
}
