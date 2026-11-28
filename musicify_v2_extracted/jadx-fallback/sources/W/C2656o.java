package W;

/* JADX INFO: renamed from: W.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2656o extends O0.i.c implements p291o1.B, p252m1.InterfaceC5449i, p252m1.InterfaceC5445g {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final W.C2656o.a f24555T = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public W.InterfaceC2657p f24556L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public W.C2649k f24557M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f24558Q;

    /* JADX INFO: renamed from: W.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5445g.a {
        @Override // p252m1.InterfaceC5445g.a
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: W.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24559a = null;

        static {
                O1.n[] r0 = O1.n.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O1.n r1 = O1.n.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O1.n r1 = O1.n.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                W.C2656o.b.f24559a = r0
                return
        }
    }

    /* JADX INFO: renamed from: W.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p252m1.InterfaceC5445g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W.C2656o f24560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<W.C2649k.a> f24561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f24562c;

        public c(W.C2656o r1, kotlin.jvm.internal.F<W.C2649k.a> r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f24560a = r1
                r0.f24561b = r2
                r0.f24562c = r3
                return
        }

        @Override // p252m1.InterfaceC5445g.a
        public final boolean a() {
                r2 = this;
                kotlin.jvm.internal.F<W.k$a> r0 = r2.f24561b
                T r0 = r0.f62969a
                W.k$a r0 = (W.C2649k.a) r0
                W.o r1 = r2.f24560a
                int r2 = r2.f24562c
                boolean r2 = r1.r2(r0, r2)
                return r2
        }
    }

    static {
            W.o$a r0 = new W.o$a
            r0.<init>()
            W.C2656o.f24555T = r0
            return
    }

    @Override // p252m1.InterfaceC5449i
    public final W.C2656o I1() {
            r0 = this;
            return r0
    }

    @Override // p252m1.InterfaceC5445g
    public final java.lang.Object X0(p308oi.l r8, int r9) {
            r7 = this;
            W.p r0 = r7.f24556L
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto Lb5
            W.p r0 = r7.f24556L
            boolean r0 = r0.b()
            if (r0 == 0) goto Lb5
            boolean r0 = r7.f14366H
            if (r0 != 0) goto L16
            goto Lb5
        L16:
            boolean r0 = r7.s2(r9)
            if (r0 == 0) goto L23
            W.p r0 = r7.f24556L
            int r0 = r0.d()
            goto L29
        L23:
            W.p r0 = r7.f24556L
            int r0 = r0.c()
        L29:
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            W.k r2 = r7.f24557M
            r2.getClass()
            W.k$a r3 = new W.k$a
            r3.<init>(r0, r0)
            B0.c<W.k$a> r0 = r2.f24520a
            r0.e(r3)
            r1.f62969a = r3
            W.p r0 = r7.f24556L
            int r0 = r0.a()
            int r0 = r0 * 2
            W.p r2 = r7.f24556L
            int r2 = r2.getItemCount()
            if (r0 <= r2) goto L50
            r0 = r2
        L50:
            r2 = 0
            r3 = 0
        L52:
            if (r2 != 0) goto La2
            T r4 = r1.f62969a
            W.k$a r4 = (W.C2649k.a) r4
            boolean r4 = r7.r2(r4, r9)
            if (r4 == 0) goto La2
            if (r3 >= r0) goto La2
            T r2 = r1.f62969a
            W.k$a r2 = (W.C2649k.a) r2
            int r4 = r2.f24521a
            boolean r5 = r7.s2(r9)
            int r2 = r2.f24522b
            if (r5 == 0) goto L71
            int r2 = r2 + 1
            goto L73
        L71:
            int r4 = r4 + (-1)
        L73:
            W.k r5 = r7.f24557M
            r5.getClass()
            W.k$a r6 = new W.k$a
            r6.<init>(r4, r2)
            B0.c<W.k$a> r2 = r5.f24520a
            r2.e(r6)
            W.k r2 = r7.f24557M
            T r4 = r1.f62969a
            W.k$a r4 = (W.C2649k.a) r4
            B0.c<W.k$a> r2 = r2.f24520a
            r2.s(r4)
            r1.f62969a = r6
            int r3 = r3 + 1
            o1.E r2 = p291o1.C5571k.g(r7)
            r2.f()
            W.o$c r2 = new W.o$c
            r2.<init>(r7, r1, r9)
            java.lang.Object r2 = r8.invoke(r2)
            goto L52
        La2:
            W.k r8 = r7.f24557M
            T r9 = r1.f62969a
            W.k$a r9 = (W.C2649k.a) r9
            B0.c<W.k$a> r8 = r8.f24520a
            r8.s(r9)
            o1.E r7 = p291o1.C5571k.g(r7)
            r7.f()
            return r2
        Lb5:
            W.o$a r7 = W.C2656o.f24555T
            java.lang.Object r7 = r8.invoke(r7)
            return r7
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r2, p252m1.Z r3, long r4) {
            r1 = this;
            m1.y0 r1 = r3.z(r4)
            int r3 = r1.f65019a
            int r4 = r1.f65020b
            W.n r5 = new W.n
            r0 = 0
            r5.<init>(r1, r0)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r1 = r2.G0(r3, r4, r1, r5)
            return r1
    }

    public final boolean r2(W.C2649k.a r4, int r5) {
            r3 = this;
            r0 = 5
            r1 = 1
            if (r5 != r0) goto L5
            goto L8
        L5:
            r0 = 6
            if (r5 != r0) goto Lf
        L8:
            O.D0 r0 = r3.f24558Q
            O.D0 r2 = O.D0.Horizontal
            if (r0 != r2) goto L23
            goto L3a
        Lf:
            r0 = 3
            if (r5 != r0) goto L13
            goto L16
        L13:
            r0 = 4
            if (r5 != r0) goto L1d
        L16:
            O.D0 r0 = r3.f24558Q
            O.D0 r2 = O.D0.Vertical
            if (r0 != r2) goto L23
            goto L3a
        L1d:
            if (r5 != r1) goto L20
            goto L23
        L20:
            r0 = 2
            if (r5 != r0) goto L3c
        L23:
            boolean r5 = r3.s2(r5)
            if (r5 == 0) goto L35
            int r4 = r4.f24522b
            W.p r3 = r3.f24556L
            int r3 = r3.getItemCount()
            int r3 = r3 - r1
            if (r4 >= r3) goto L3a
            goto L39
        L35:
            int r3 = r4.f24521a
            if (r3 <= 0) goto L3a
        L39:
            return r1
        L3a:
            r3 = 0
            return r3
        L3c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Lazy list does not support beyond bounds layout for the specified direction"
            r3.<init>(r4)
            throw r3
    }

    public final boolean s2(int r5) {
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L5
            return r0
        L5:
            r2 = 2
            if (r5 != r2) goto L9
            return r1
        L9:
            r3 = 5
            if (r5 != r3) goto Ld
            return r0
        Ld:
            r3 = 6
            if (r5 != r3) goto L11
            return r1
        L11:
            r3 = 3
            if (r5 != r3) goto L2e
            o1.E r4 = p291o1.C5571k.g(r4)
            O1.n r4 = r4.f66483c0
            int[] r5 = W.C2656o.b.f24559a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 == r1) goto L2d
            if (r4 != r2) goto L27
            return r1
        L27:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L2d:
            return r0
        L2e:
            r3 = 4
            if (r5 != r3) goto L4b
            o1.E r4 = p291o1.C5571k.g(r4)
            O1.n r4 = r4.f66483c0
            int[] r5 = W.C2656o.b.f24559a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 == r1) goto L4a
            if (r4 != r2) goto L44
            return r0
        L44:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L4a:
            return r1
        L4b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Lazy list does not support beyond bounds layout for the specified direction"
            r4.<init>(r5)
            throw r4
    }
}
