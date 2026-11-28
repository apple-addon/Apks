package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3316r1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39278e;

    public /* synthetic */ C3316r1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f39274a = r5
            r0.f39275b = r1
            r0.f39276c = r2
            r0.f39277d = r3
            r0.f39278e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
            r17 = this;
            r0 = r17
            java.lang.Object r1 = r0.f39276c
            java.lang.Object r2 = r0.f39275b
            java.lang.Object r3 = r0.f39278e
            java.lang.Object r4 = r0.f39277d
            r5 = 0
            r6 = 2
            r7 = 1
            int r0 = r0.f39274a
            switch(r0) {
                case 0: goto L51;
                default: goto L12;
            }
        L12:
            r14 = r18
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r0 = r19
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r8 = r0 & 3
            if (r8 == r6) goto L23
            r5 = r7
        L23:
            r0 = r0 & r7
            boolean r0 = r14.s(r0, r5)
            if (r0 == 0) goto L4b
            com.apple.android.music.ui.modal.l1 r0 = new com.apple.android.music.ui.modal.l1
            b1.d r4 = (p025b1.d) r4
            java.lang.String r3 = (java.lang.String) r3
            r0.<init>(r4, r7, r3)
            r3 = -1301085432(0xffffffffb2730308, float:-1.4145151E-8)
            H0.h r13 = H0.i.c(r3, r7, r0, r14)
            r15 = 1572864(0x180000, float:2.204052E-39)
            r16 = 56
            r8 = r2
            oi.a r8 = (p308oi.a) r8
            r9 = r1
            O0.i r9 = (O0.i) r9
            r10 = 1
            r11 = 0
            r12 = 0
            p446w0.N1.b(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L4e
        L4b:
            r14.I()
        L4e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L51:
            r0 = r18
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r8 = r19
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            if (r8 != r6) goto L6c
            boolean r6 = r0.j()
            if (r6 != 0) goto L68
            goto L6c
        L68:
            r0.I()
            goto Lc5
        L6c:
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r10 = r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r10 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r10
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r10.A1()
            Qj.x0 r2 = r2.getTitleToShow()
            java.lang.Object r2 = r2.getValue()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 <= 0) goto L86
            goto L87
        L86:
            r7 = r5
        L87:
            r2 = -1070688350(0xffffffffc02e97a2, float:-2.728005)
            r0.P(r2)
            r9 = r1
            p1.a1 r9 = (p312p1.InterfaceC5645a1) r9
            boolean r1 = r0.O(r9)
            boolean r2 = r0.C(r10)
            r1 = r1 | r2
            r11 = r4
            Nj.G r11 = (Nj.G) r11
            boolean r2 = r0.C(r11)
            r1 = r1 | r2
            r12 = r3
            oi.l r12 = (p308oi.l) r12
            boolean r2 = r0.O(r12)
            r1 = r1 | r2
            java.lang.Object r2 = r0.A()
            if (r1 != 0) goto Lb3
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Lbd
        Lb3:
            com.apple.android.music.collection.mediaapi.fragment.q1 r8 = new com.apple.android.music.collection.mediaapi.fragment.q1
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r0.t(r8)
            r2 = r8
        Lbd:
            oi.a r2 = (p308oi.a) r2
            r0.J()
            p453w7.I.c(r7, r2, r0, r5)
        Lc5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
