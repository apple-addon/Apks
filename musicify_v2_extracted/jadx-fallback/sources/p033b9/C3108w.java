package p033b9;

/* JADX INFO: renamed from: b9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3108w {

    /* JADX INFO: renamed from: b9.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f35572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f35573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f35574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f35575d;

        public a(java.lang.String r1, p308oi.a<kotlin.Unit> r2, java.lang.String r3, p308oi.l<? super java.lang.String, kotlin.Unit> r4) {
                r0 = this;
                r0.<init>()
                r0.f35572a = r1
                r0.f35573b = r2
                r0.f35574c = r3
                r0.f35575d = r4
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
                r17 = this;
                r0 = r17
                r1 = r18
                S.A r1 = (S.A) r1
                r12 = r19
                z0.n r12 = (p506z0.InterfaceC6988n) r12
                r2 = r20
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$PreferenceCard"
                kotlin.jvm.internal.l.g(r1, r3)
                r1 = r2 & 17
                r2 = 16
                if (r1 != r2) goto L28
                boolean r1 = r12.j()
                if (r1 != 0) goto L24
                goto L28
            L24:
                r12.I()
                goto L6d
            L28:
                r1 = 1054607670(0x3edc0936, float:0.42975777)
                r12.P(r1)
                java.lang.String r1 = r0.f35572a
                if (r1 != 0) goto L39
                r1 = 2132019457(0x7f140901, float:1.967725E38)
                java.lang.String r1 = O1.q.s(r12, r1)
            L39:
                r3 = r1
                r12.J()
                r13 = 3072(0xc00, float:4.305E-42)
                r14 = 885(0x375, float:1.24E-42)
                r2 = 0
                r4 = 0
                r5 = 1
                r6 = 0
                r7 = 0
                r8 = 0
                oi.a<kotlin.Unit> r9 = r0.f35573b
                r10 = 0
                r11 = 0
                Sb.S4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                r1 = 0
                p011a9.s.b(r12, r1)
                r1 = 2132019456(0x7f140900, float:1.9677247E38)
                java.lang.String r6 = O1.q.s(r12, r1)
                java.lang.String r7 = O1.q.s(r12, r1)
                java.lang.String r2 = r0.f35574c
                r15 = 0
                r16 = 1996(0x7cc, float:2.797E-42)
                oi.l<java.lang.String, kotlin.Unit> r3 = r0.f35575d
                r5 = 0
                r9 = 0
                r10 = 0
                r13 = r12
                r12 = 0
                r14 = 0
                p011a9.s.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            L6d:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.lang.String r6, java.lang.String r7, p308oi.l<? super java.lang.String, kotlin.Unit> r8, p308oi.a<kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1095728127(0x414f7bff, float:12.9677725)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.O(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r7)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            boolean r1 = r10.C(r8)
            if (r1 == 0) goto L26
            r1 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r1 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r1
            boolean r1 = r10.C(r9)
            if (r1 == 0) goto L32
            r1 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r1 = 1024(0x400, float:1.435E-42)
        L34:
            r0 = r0 | r1
            r0 = r0 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L46
            boolean r0 = r10.j()
            if (r0 != 0) goto L42
            goto L46
        L42:
            r10.I()
            goto L69
        L46:
            b9.w$a r0 = new b9.w$a
            r0.<init>(r6, r9, r7, r8)
            r1 = -1462429898(0xffffffffa8d51736, float:-2.3657817E-14)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r10)
            r1 = 0
            r3 = 48
            p011a9.s.a(r1, r0, r10, r3, r2)
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r1 = E1.M.f(r10, r1)
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r10)
        L69:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L7b
            b9.v r0 = new b9.v
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        L7b:
            return
    }
}
