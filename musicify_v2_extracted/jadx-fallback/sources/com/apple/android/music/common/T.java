package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements O4.C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f40701a;

    public T(com.apple.android.music.common.MainActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f40701a = r1
            return
    }

    @Override // O4.C1812w.b
    public final void a(O4.C1812w r7, O4.G r8, android.os.Bundle r9) {
            r6 = this;
            java.lang.String r9 = "controller"
            kotlin.jvm.internal.l.g(r7, r9)
            java.lang.String r9 = "destination"
            kotlin.jvm.internal.l.g(r8, r9)
            R4.o r9 = r8.f14633b
            int r9 = r9.f16919e
            r0 = 2131363870(0x7f0a081e, float:1.8347561E38)
            r1 = 1
            r2 = 0
            if (r9 != r0) goto L17
            r9 = r1
            goto L18
        L17:
            r9 = r2
        L18:
            java.lang.String r3 = "dialog"
            java.lang.String r8 = r8.f14632a
            boolean r8 = kotlin.jvm.internal.l.c(r8, r3)
            R4.m r7 = r7.f14735b
            bi.l<O4.s> r7 = r7.f16894f
            java.util.List r7 = p042bi.v.x0(r7)
            java.util.Iterator r7 = r7.iterator()
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L35
            r7.next()
        L35:
            Fj.i r7 = Fj.p.t(r7)
            Fj.a r7 = (Fj.a) r7
            java.util.Iterator r7 = r7.iterator()
        L3f:
            boolean r3 = r7.hasNext()
            r4 = 0
            if (r3 == 0) goto L54
            java.lang.Object r3 = r7.next()
            r5 = r3
            O4.s r5 = (O4.C1808s) r5
            O4.G r5 = r5.f14721b
            boolean r5 = r5 instanceof O4.H
            if (r5 != 0) goto L3f
            goto L55
        L54:
            r3 = r4
        L55:
            O4.s r3 = (O4.C1808s) r3
            if (r3 == 0) goto L65
            O4.G r7 = r3.f14721b
            if (r7 == 0) goto L65
            R4.o r7 = r7.f14633b
            int r7 = r7.f16919e
            if (r7 != r0) goto L65
            r7 = r1
            goto L66
        L65:
            r7 = r2
        L66:
            if (r8 == 0) goto L6b
            if (r7 == 0) goto L6b
            goto L6c
        L6b:
            r1 = r2
        L6c:
            int r7 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.common.MainActivity r6 = r6.f40701a
            q8.S r6 = r6.f40505c1
            if (r6 == 0) goto L86
            androidx.compose.ui.platform.ComposeView r6 = r6.f71057h0
            java.lang.String r7 = "topAndBottomGradients"
            kotlin.jvm.internal.l.f(r6, r7)
            if (r9 != 0) goto L80
            if (r1 != 0) goto L80
            goto L82
        L80:
            r2 = 8
        L82:
            r6.setVisibility(r2)
            return
        L86:
            java.lang.String r6 = "binding"
            kotlin.jvm.internal.l.m(r6)
            throw r4
    }
}
