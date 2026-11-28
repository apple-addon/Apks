package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43452a;

    public f(p506z0.InterfaceC7000t0<java.lang.String> r1) {
            r0 = this;
            r0.<init>()
            r0.f43452a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
            r15 = this;
            r11 = r16
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r0 = r17
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & 3
            r1 = 2
            if (r0 != r1) goto L1c
            boolean r0 = r11.j()
            if (r0 != 0) goto L18
            goto L1c
        L18:
            r11.I()
            goto L60
        L1c:
            int r0 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            z0.t0<java.lang.String> r15 = r15.f43452a
            java.lang.Object r0 = r15.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1 = -1826856314(0xffffffff931c6286, float:-1.9738544E-27)
            r11.P(r1)
            boolean r1 = r11.O(r15)
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L3a
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L43
        L3a:
            b9.n r2 = new b9.n
            r1 = 0
            r2.<init>(r15, r1)
            r11.t(r2)
        L43:
            r1 = r2
            oi.l r1 = (p308oi.l) r1
            r11.J()
            r15 = 2132017518(0x7f14016e, float:1.9673317E38)
            java.lang.String r5 = O1.q.s(r11, r15)
            r13 = 0
            r14 = 1756(0x6dc, float:2.46E-42)
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 7
            r9 = 0
            r10 = 0
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            p011a9.s.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L60:
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
    }
}
