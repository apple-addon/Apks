package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sa.d0 f49546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.C1128g f49547b;

    public h(Sa.d0 r1, F7.C1128g r2) {
            r0 = this;
            r0.<init>()
            r0.f49546a = r1
            r0.f49547b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r26
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r27
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 17
            r3 = 16
            if (r1 != r3) goto L28
            boolean r1 = r2.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r2.I()
            goto L9b
        L28:
            r1 = 0
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.g(r2, r1)
            Sa.d0 r3 = r0.f49546a
            java.lang.String r4 = r3.f19280h
            if (r4 == 0) goto L43
            r4 = 263244919(0xfb0cc77, float:1.7433697E-29)
            r2.P(r4)
            F7.g r0 = r0.f49547b
            java.lang.String r3 = r3.f19280h
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.a(r3, r0, r2, r1)
            r2.J()
            goto L9b
        L43:
            java.lang.String r0 = r3.f19281i
            if (r0 == 0) goto L92
            r3 = 263477822(0xfb45a3e, float:1.778413E-29)
            r2.P(r3)
            r3 = 1719297457(0x667a65b1, float:2.9561687E23)
            r2.P(r3)
            int r3 = p507z1.C7015c.f86345e
            z1.S r3 = new z1.S
            z1.L r4 = new z1.L
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r2.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35623J
            K1.i r21 = K1.i.f9876c
            r22 = 0
            r23 = 61438(0xeffe, float:8.6093E-41)
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r4.<init>(r5, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23)
            r5 = 14
            r3.<init>(r4, r5)
            r4 = 4
            z1.c r0 = p507z1.C7026n.a(r0, r3, r4)
            r2.J()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.e(r0, r2, r1)
            r2.J()
            goto L9b
        L92:
            r0 = 263560468(0xfb59d14, float:1.7908482E-29)
            r2.P(r0)
            r2.J()
        L9b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
