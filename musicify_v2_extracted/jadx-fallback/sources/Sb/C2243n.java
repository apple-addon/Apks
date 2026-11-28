package Sb;

/* JADX INFO: renamed from: Sb.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2243n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20324b;

    public /* synthetic */ C2243n(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f20323a = r2
            r0.f20324b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C2243n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20323a = r2
            r0.f20324b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
            r18 = this;
            r0 = r18
            int r1 = r0.f20323a
            switch(r1) {
                case 0: goto L17c;
                case 1: goto L16b;
                case 2: goto L151;
                case 3: goto Lbb;
                default: goto L7;
            }
        L7:
            java.lang.Object r0 = r0.f20324b
            z0.U0 r0 = (p506z0.U0) r0
            r1 = r19
            java.util.Set r1 = (java.util.Set) r1
            r2 = r20
            M0.g r2 = (M0.g) r2
            java.lang.Object r2 = r0.f85932d
            monitor-enter(r2)
            Qj.y0 r3 = r0.f85949v     // Catch: java.lang.Throwable -> L74
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L74
            z0.U0$d r3 = (z0.U0.d) r3     // Catch: java.lang.Throwable -> L74
            z0.U0$d r4 = z0.U0.d.Idle     // Catch: java.lang.Throwable -> L74
            int r3 = r3.compareTo(r4)     // Catch: java.lang.Throwable -> L74
            if (r3 < 0) goto Lab
            F.L<java.lang.Object> r3 = r0.f85937i     // Catch: java.lang.Throwable -> L74
            boolean r4 = r1 instanceof B0.e     // Catch: java.lang.Throwable -> L74
            r5 = 1
            if (r4 == 0) goto L84
            B0.e r1 = (B0.e) r1     // Catch: java.lang.Throwable -> L74
            F.X<T> r1 = r1.f764a     // Catch: java.lang.Throwable -> L74
            java.lang.Object[] r4 = r1.f3555b     // Catch: java.lang.Throwable -> L74
            long[] r1 = r1.f3554a     // Catch: java.lang.Throwable -> L74
            int r6 = r1.length     // Catch: java.lang.Throwable -> L74
            int r6 = r6 + (-2)
            if (r6 < 0) goto La6
            r7 = 0
            r8 = r7
        L3c:
            r9 = r1[r8]     // Catch: java.lang.Throwable -> L74
            long r11 = ~r9     // Catch: java.lang.Throwable -> L74
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L7f
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L74
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L56:
            if (r13 >= r11) goto L7d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L79
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r4[r14]     // Catch: java.lang.Throwable -> L74
            boolean r15 = r14 instanceof M0.x     // Catch: java.lang.Throwable -> L74
            if (r15 == 0) goto L76
            r15 = r14
            M0.x r15 = (M0.x) r15     // Catch: java.lang.Throwable -> L74
            boolean r15 = r15.h(r5)     // Catch: java.lang.Throwable -> L74
            if (r15 != 0) goto L76
            goto L79
        L74:
            r0 = move-exception
            goto Lb9
        L76:
            r3.d(r14)     // Catch: java.lang.Throwable -> L74
        L79:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L56
        L7d:
            if (r11 != r12) goto La6
        L7f:
            if (r8 == r6) goto La6
            int r8 = r8 + 1
            goto L3c
        L84:
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L74
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L74
        L8a:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto La6
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L74
            boolean r6 = r4 instanceof M0.x     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto La2
            r6 = r4
            M0.x r6 = (M0.x) r6     // Catch: java.lang.Throwable -> L74
            boolean r6 = r6.h(r5)     // Catch: java.lang.Throwable -> L74
            if (r6 != 0) goto La2
            goto L8a
        La2:
            r3.d(r4)     // Catch: java.lang.Throwable -> L74
            goto L8a
        La6:
            Nj.j r0 = r0.B()     // Catch: java.lang.Throwable -> L74
            goto Lac
        Lab:
            r0 = 0
        Lac:
            monitor-exit(r2)
            if (r0 == 0) goto Lb6
            kotlin.Unit r1 = kotlin.Unit.f62964a
            Nj.l r0 = (Nj.C1709l) r0
            r0.resumeWith(r1)
        Lb6:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lb9:
            monitor-exit(r2)
            throw r0
        Lbb:
            r1 = r19
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r20
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == r4) goto Ld0
            r3 = r5
            goto Ld1
        Ld0:
            r3 = r6
        Ld1:
            r2 = r2 & r5
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L14b
            O0.i$a r2 = O0.i.a.f14365a
            float r3 = p331q0.C5752c0.f69106a
            O0.i r2 = S.C2062f1.a(r2, r3, r3)
            O0.e r3 = O0.c.a.f14343e
            m1.a0 r3 = S.C2076l.d(r3, r6)
            int r4 = r1.K()
            z0.J0 r5 = r1.q()
            O0.i r2 = O0.h.c(r2, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r1.k()
            if (r8 == 0) goto L146
            r1.G()
            boolean r8 = r1.g()
            if (r8 == 0) goto L10c
            r1.H(r7)
            goto L10f
        L10c:
            r1.r()
        L10f:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r1)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            boolean r5 = r1.g()
            if (r5 != 0) goto L12f
            java.lang.Object r5 = r1.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 != 0) goto L132
        L12f:
            F9.f.d(r4, r1, r4, r3)
        L132:
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.f20324b
            H0.h r0 = (H0.h) r0
            r0.invoke(r1, r2)
            r1.u()
            goto L14e
        L146:
            Nj.K.g()
            r0 = 0
            throw r0
        L14b:
            r1.I()
        L14e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L151:
            r1 = r19
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r20
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.Object r0 = r0.f20324b
            mc.s r0 = (p263mc.AbstractC5499s) r0
            r0.e1(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L16b:
            r1 = r19
            K9.a r1 = (K9.a) r1
            r2 = r20
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.f20324b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            kotlin.Unit r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.d(r0, r1, r2)
            return r0
        L17c:
            r1 = r19
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r20
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r2 = 55
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.Object r0 = r0.f20324b
            Sb.v r0 = (Sb.C2298v) r0
            r0.b(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
