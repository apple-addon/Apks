package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3714u0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U5.C2449x f44787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44789c;

    public C3714u0(U5.C2449x r1, Q7.e r2, com.apple.android.music.collection.mediaapi.fragment.U0 r3) {
            r0 = this;
            r0.<init>()
            r0.f44787a = r1
            r0.f44788b = r2
            r0.f44789c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            S.A r11 = (S.A) r11
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.String r0 = "$this$Card"
            kotlin.jvm.internal.l.g(r11, r0)
            r11 = r13 & 17
            r13 = 16
            if (r11 != r13) goto L21
            boolean r11 = r12.j()
            if (r11 != 0) goto L1c
            goto L21
        L1c:
            r12.I()
            goto L103
        L21:
            O0.i$a r11 = O0.i.a.f14365a
            r13 = 0
            r0 = 3
            O0.i r11 = S.C2062f1.v(r11, r13, r0)
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r11, r13)
            r13 = -1003410150(0xffffffffc4312d1a, float:-708.7047)
            r12.P(r13)
            r13 = 212064437(0xca3d8b5, float:2.5244552E-31)
            r12.P(r13)
            r12.J()
            z0.E1 r13 = p312p1.C5675o0.f67966h
            java.lang.Object r13 = r12.y(r13)
            O1.c r13 = (O1.c) r13
            java.lang.Object r0 = r12.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L56
            U1.F r0 = new U1.F
            r0.<init>(r13)
            r12.t(r0)
        L56:
            U1.F r0 = (U1.F) r0
            java.lang.Object r13 = r12.A()
            if (r13 != r1) goto L66
            U1.n r13 = new U1.n
            r13.<init>()
            r12.t(r13)
        L66:
            r4 = r13
            U1.n r4 = (U1.n) r4
            java.lang.Object r13 = r12.A()
            if (r13 != r1) goto L78
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            z0.C0 r13 = C4.f.h(r13)
            r12.t(r13)
        L78:
            z0.t0 r13 = (p506z0.InterfaceC7000t0) r13
            java.lang.Object r2 = r12.A()
            if (r2 != r1) goto L88
            U1.q r2 = new U1.q
            r2.<init>(r4)
            r12.t(r2)
        L88:
            U1.q r2 = (U1.q) r2
            java.lang.Object r3 = r12.A()
            if (r3 != r1) goto L9d
            kotlin.Unit r3 = kotlin.Unit.f62964a
            z0.v0 r5 = p506z0.C7004v0.f86196a
            z0.C0 r6 = new z0.C0
            r6.<init>(r3, r5)
            r12.t(r6)
            r3 = r6
        L9d:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            boolean r5 = r12.C(r0)
            r6 = 257(0x101, float:3.6E-43)
            boolean r6 = r12.e(r6)
            r5 = r5 | r6
            java.lang.Object r6 = r12.A()
            if (r5 != 0) goto Lb2
            if (r6 != r1) goto Lba
        Lb2:
            com.apple.android.music.library3.q0 r6 = new com.apple.android.music.library3.q0
            r6.<init>(r3, r0, r2, r13)
            r12.t(r6)
        Lba:
            r9 = r6
            m1.a0 r9 = (p252m1.InterfaceC5434a0) r9
            java.lang.Object r5 = r12.A()
            if (r5 != r1) goto Lcb
            com.apple.android.music.library3.r0 r5 = new com.apple.android.music.library3.r0
            r5.<init>(r13, r2)
            r12.t(r5)
        Lcb:
            oi.a r5 = (p308oi.a) r5
            boolean r13 = r12.C(r0)
            java.lang.Object r2 = r12.A()
            if (r13 != 0) goto Ld9
            if (r2 != r1) goto Le1
        Ld9:
            com.apple.android.music.library3.s0 r2 = new com.apple.android.music.library3.s0
            r2.<init>(r0)
            r12.t(r2)
        Le1:
            oi.l r2 = (p308oi.l) r2
            r13 = 0
            O0.i r11 = p447w1.v.b(r11, r13, r2)
            com.apple.android.music.library3.t0 r2 = new com.apple.android.music.library3.t0
            com.apple.android.music.collection.mediaapi.fragment.U0 r8 = r10.f44789c
            U5.x r6 = r10.f44787a
            Q7.e r7 = r10.f44788b
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10 = 1200550679(0x478ef317, float:73190.18)
            r13 = 1
            H0.h r10 = H0.i.c(r10, r13, r2, r12)
            r13 = 48
            p252m1.L.a(r11, r10, r9, r12, r13)
            r12.J()
        L103:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
