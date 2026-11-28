package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements java.lang.Iterable<java.lang.Long>, p328pi.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M0.l f11892e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f11896d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {252, 256, 263}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super java.lang.Long>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long[] f11897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f11901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ M0.l f11902f;

        public a(M0.l r1, kotlin.coroutines.Continuation<? super M0.l.a> r2) {
                r0 = this;
                r0.f11902f = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                M0.l$a r0 = new M0.l$a
                M0.l r1 = r1.f11902f
                r0.<init>(r1, r3)
                r0.f11901e = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Fj.k<? super java.lang.Long> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                M0.l$a r0 = (M0.l.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                r23 = this;
                r0 = r23
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f11900d
                M0.l r3 = r0.f11902f
                r7 = 3
                r8 = 2
                r9 = 64
                long r13 = r3.f11893a
                r15 = 1
                long r5 = r3.f11895c
                r17 = 0
                long r10 = r3.f11894b
                r12 = 1
                if (r2 == 0) goto L59
                if (r2 == r12) goto L47
                if (r2 == r8) goto L38
                if (r2 != r7) goto L30
                int r2 = r0.f11898b
                java.lang.Object r3 = r0.f11901e
                Fj.k r3 = (Fj.k) r3
                p020ai.r.b(r24)
                r21 = r5
                r4 = r7
                r19 = r15
                r5 = 0
                goto Le4
            L30:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L38:
                int r2 = r0.f11898b
                java.lang.Object r3 = r0.f11901e
                Fj.k r3 = (Fj.k) r3
                p020ai.r.b(r24)
                r21 = r5
                r19 = r15
                goto Lb6
            L47:
                int r2 = r0.f11899c
                int r3 = r0.f11898b
                r19 = r15
                long[] r15 = r0.f11897a
                java.lang.Object r7 = r0.f11901e
                Fj.k r7 = (Fj.k) r7
                p020ai.r.b(r24)
                r21 = r5
                goto L88
            L59:
                r19 = r15
                p020ai.r.b(r24)
                java.lang.Object r2 = r0.f11901e
                Fj.k r2 = (Fj.k) r2
                long[] r3 = r3.f11896d
                if (r3 == 0) goto L8d
                int r7 = r3.length
                r15 = r7
                r7 = r2
                r2 = r15
                r15 = r3
                r3 = 0
            L6c:
                if (r3 >= r2) goto L8c
                r21 = r5
                r4 = r15[r3]
                java.lang.Long r6 = new java.lang.Long
                r6.<init>(r4)
                r0.f11901e = r7
                r0.f11897a = r15
                r0.f11898b = r3
                r0.f11899c = r2
                r0.f11900d = r12
                fi.a r4 = r7.a(r6, r0)
                if (r4 != r1) goto L88
                goto Le2
            L88:
                int r3 = r3 + r12
                r5 = r21
                goto L6c
            L8c:
                r2 = r7
            L8d:
                r21 = r5
                int r3 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
                if (r3 == 0) goto Lb9
                r3 = r2
                r2 = 0
            L95:
                if (r2 >= r9) goto Lb8
                long r4 = r19 << r2
                long r4 = r4 & r10
                int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
                if (r4 == 0) goto Lb6
                long r4 = (long) r2
                long r5 = r21 + r4
                java.lang.Long r4 = new java.lang.Long
                r4.<init>(r5)
                r0.f11901e = r3
                r5 = 0
                r0.f11897a = r5
                r0.f11898b = r2
                r0.f11900d = r8
                fi.a r4 = r3.a(r4, r0)
                if (r4 != r1) goto Lb6
                goto Le2
            Lb6:
                int r2 = r2 + r12
                goto L95
            Lb8:
                r2 = r3
            Lb9:
                int r3 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
                if (r3 == 0) goto Lea
                r3 = r2
                r10 = 0
            Lbf:
                if (r10 >= r9) goto Lea
                long r4 = r19 << r10
                long r4 = r4 & r13
                int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
                if (r2 == 0) goto Le6
                long r4 = (long) r10
                long r5 = r21 + r4
                long r7 = (long) r9
                long r5 = r5 + r7
                java.lang.Long r2 = new java.lang.Long
                r2.<init>(r5)
                r0.f11901e = r3
                r5 = 0
                r0.f11897a = r5
                r0.f11898b = r10
                r4 = 3
                r0.f11900d = r4
                fi.a r2 = r3.a(r2, r0)
                if (r2 != r1) goto Le3
            Le2:
                return r1
            Le3:
                r2 = r10
            Le4:
                r10 = r2
                goto Le8
            Le6:
                r4 = 3
                r5 = 0
            Le8:
                int r10 = r10 + r12
                goto Lbf
            Lea:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            M0.l r0 = new M0.l
            r2 = 0
            r4 = 0
            r6 = 0
            r1 = 0
            r0.<init>(r1, r2, r4, r6)
            M0.l.f11892e = r0
            return
    }

    public l(long[] r1, long r2, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.f11893a = r2
            r0.f11894b = r4
            r0.f11895c = r6
            r0.f11896d = r1
            return
    }

    public final M0.l d(M0.l r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            M0.l r2 = M0.l.f11892e
            if (r1 != r2) goto L9
            return r0
        L9:
            if (r0 != r2) goto Lc
            return r2
        Lc:
            long r2 = r1.f11895c
            long r10 = r0.f11895c
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            long[] r3 = r1.f11896d
            long r4 = r1.f11894b
            long r6 = r1.f11893a
            if (r2 != 0) goto L2e
            long[] r2 = r0.f11896d
            if (r3 != r2) goto L2e
            M0.l r1 = new M0.l
            long r8 = r0.f11893a
            long r6 = ~r6
            long r6 = r6 & r8
            long r8 = r0.f11894b
            long r3 = ~r4
            long r8 = r8 & r3
            r4 = r1
            r5 = r2
            r4.<init>(r5, r6, r8, r10)
            return r4
        L2e:
            if (r3 == 0) goto L3d
            int r8 = r3.length
            r9 = 0
        L32:
            if (r9 >= r8) goto L3d
            r10 = r3[r9]
            M0.l r0 = r0.e(r10)
            int r9 = r9 + 1
            goto L32
        L3d:
            r8 = 0
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r10 = 1
            r12 = 64
            long r13 = r1.f11895c
            if (r3 == 0) goto L5c
            r1 = 0
        L4a:
            if (r1 >= r12) goto L5c
            long r15 = r10 << r1
            long r15 = r15 & r4
            int r3 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r3 == 0) goto L59
            long r2 = (long) r1
            long r2 = r2 + r13
            M0.l r0 = r0.e(r2)
        L59:
            int r1 = r1 + 1
            goto L4a
        L5c:
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L77
            r2 = 0
        L61:
            if (r2 >= r12) goto L77
            long r3 = r10 << r2
            long r3 = r3 & r6
            int r1 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r1 == 0) goto L72
            long r3 = (long) r2
            long r3 = r3 + r13
            long r8 = (long) r12
            long r3 = r3 + r8
            M0.l r0 = r0.e(r3)
        L72:
            int r2 = r2 + 1
            r8 = 0
            goto L61
        L77:
            return r0
    }

    public final M0.l e(long r14) {
            r13 = this;
            long r0 = r13.f11895c
            long r0 = r14 - r0
            r2 = 0
            long r3 = (long) r2
            int r5 = kotlin.jvm.internal.l.i(r0, r3)
            r6 = 0
            r8 = 1
            r10 = 64
            if (r5 < 0) goto L33
            long r11 = (long) r10
            int r5 = kotlin.jvm.internal.l.i(r0, r11)
            if (r5 >= 0) goto L33
            int r14 = (int) r0
            long r14 = r8 << r14
            long r0 = r13.f11894b
            long r2 = r0 & r14
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 == 0) goto L90
            M0.l r3 = new M0.l
            long r14 = ~r14
            long r7 = r0 & r14
            long[] r4 = r13.f11896d
            long r5 = r13.f11893a
            long r9 = r13.f11895c
            r3.<init>(r4, r5, r7, r9)
            return r3
        L33:
            long r11 = (long) r10
            int r5 = kotlin.jvm.internal.l.i(r0, r11)
            if (r5 < 0) goto L5e
            r5 = 128(0x80, float:1.8E-43)
            long r11 = (long) r5
            int r5 = kotlin.jvm.internal.l.i(r0, r11)
            if (r5 >= 0) goto L5e
            int r14 = (int) r0
            int r14 = r14 - r10
            long r14 = r8 << r14
            long r0 = r13.f11893a
            long r2 = r0 & r14
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 == 0) goto L90
            M0.l r3 = new M0.l
            long r14 = ~r14
            long r5 = r0 & r14
            long[] r4 = r13.f11896d
            long r7 = r13.f11894b
            long r9 = r13.f11895c
            r3.<init>(r4, r5, r7, r9)
            return r3
        L5e:
            int r0 = kotlin.jvm.internal.l.i(r0, r3)
            if (r0 >= 0) goto L90
            long[] r0 = r13.f11896d
            if (r0 == 0) goto L90
            int r14 = Gj.r.d(r0, r14)
            if (r14 < 0) goto L90
            M0.l r3 = new M0.l
            int r15 = r0.length
            int r1 = r15 + (-1)
            if (r1 != 0) goto L78
            r14 = 0
            r4 = r14
            goto L86
        L78:
            long[] r4 = new long[r1]
            if (r14 <= 0) goto L7f
            p242la.C5335f0.j(r0, r4, r2, r2, r14)
        L7f:
            if (r14 >= r1) goto L86
            int r1 = r14 + 1
            p242la.C5335f0.j(r0, r4, r14, r1, r15)
        L86:
            long r7 = r13.f11894b
            long r9 = r13.f11895c
            long r5 = r13.f11893a
            r3.<init>(r4, r5, r7, r9)
            return r3
        L90:
            return r13
    }

    public final boolean f(long r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            long r3 = r0.f11895c
            long r3 = r1 - r3
            r5 = 0
            long r6 = (long) r5
            int r8 = kotlin.jvm.internal.l.i(r3, r6)
            r11 = 1
            r13 = 1
            r14 = 64
            r15 = 0
            if (r8 < 0) goto L2b
            long r9 = (long) r14
            int r8 = kotlin.jvm.internal.l.i(r3, r9)
            if (r8 >= 0) goto L2b
            int r1 = (int) r3
            long r1 = r11 << r1
            long r3 = r0.f11894b
            long r0 = r1 & r3
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 == 0) goto L2a
            return r13
        L2a:
            return r5
        L2b:
            long r8 = (long) r14
            int r8 = kotlin.jvm.internal.l.i(r3, r8)
            if (r8 < 0) goto L49
            r8 = 128(0x80, float:1.8E-43)
            long r8 = (long) r8
            int r8 = kotlin.jvm.internal.l.i(r3, r8)
            if (r8 >= 0) goto L49
            int r1 = (int) r3
            int r1 = r1 - r14
            long r1 = r11 << r1
            long r3 = r0.f11893a
            long r0 = r1 & r3
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 == 0) goto L48
            return r13
        L48:
            return r5
        L49:
            int r3 = kotlin.jvm.internal.l.i(r3, r6)
            if (r3 <= 0) goto L50
            return r5
        L50:
            long[] r0 = r0.f11896d
            if (r0 == 0) goto L5b
            int r0 = Gj.r.d(r0, r1)
            if (r0 < 0) goto L5b
            return r13
        L5b:
            return r5
    }

    public final M0.l g(M0.l r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            M0.l r2 = M0.l.f11892e
            if (r1 != r2) goto L9
            return r0
        L9:
            if (r0 != r2) goto Lc
            return r1
        Lc:
            long r2 = r1.f11895c
            long r10 = r0.f11895c
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            long r3 = r0.f11894b
            long r5 = r0.f11893a
            long[] r7 = r1.f11896d
            long r8 = r1.f11894b
            long r12 = r1.f11893a
            r14 = r5
            if (r2 != 0) goto L2d
            long[] r5 = r0.f11896d
            r2 = r3
            if (r7 != r5) goto L2e
            M0.l r4 = new M0.l
            long r6 = r14 | r12
            long r8 = r8 | r2
            r4.<init>(r5, r6, r8, r10)
            return r4
        L2d:
            r2 = r3
        L2e:
            r4 = 1
            r6 = 64
            r10 = 0
            r16 = 0
            long[] r11 = r0.f11896d
            if (r11 != 0) goto L7b
            if (r11 == 0) goto L48
            int r7 = r11.length
            r8 = r10
        L3d:
            if (r8 >= r7) goto L48
            r12 = r11[r8]
            M0.l r1 = r1.q(r12)
            int r8 = r8 + 1
            goto L3d
        L48:
            int r7 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            long r8 = r0.f11895c
            if (r7 == 0) goto L61
            r0 = r10
        L4f:
            if (r0 >= r6) goto L61
            long r11 = r4 << r0
            long r11 = r11 & r2
            int r7 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r7 == 0) goto L5e
            long r11 = (long) r0
            long r11 = r11 + r8
            M0.l r1 = r1.q(r11)
        L5e:
            int r0 = r0 + 1
            goto L4f
        L61:
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r0 == 0) goto L7a
        L65:
            if (r10 >= r6) goto L7a
            long r2 = r4 << r10
            long r2 = r2 & r14
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L77
            long r2 = (long) r10
            long r2 = r2 + r8
            long r11 = (long) r6
            long r2 = r2 + r11
            M0.l r0 = r1.q(r2)
            r1 = r0
        L77:
            int r10 = r10 + 1
            goto L65
        L7a:
            return r1
        L7b:
            if (r7 == 0) goto L8a
            int r2 = r7.length
            r3 = r10
        L7f:
            if (r3 >= r2) goto L8a
            r14 = r7[r3]
            M0.l r0 = r0.q(r14)
            int r3 = r3 + 1
            goto L7f
        L8a:
            int r2 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            long r14 = r1.f11895c
            if (r2 == 0) goto La3
            r1 = r10
        L91:
            if (r1 >= r6) goto La3
            long r2 = r4 << r1
            long r2 = r2 & r8
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto La0
            long r2 = (long) r1
            long r2 = r2 + r14
            M0.l r0 = r0.q(r2)
        La0:
            int r1 = r1 + 1
            goto L91
        La3:
            int r1 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbb
        La7:
            if (r10 >= r6) goto Lbb
            long r1 = r4 << r10
            long r1 = r1 & r12
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 == 0) goto Lb8
            long r1 = (long) r10
            long r1 = r1 + r14
            long r7 = (long) r6
            long r1 = r1 + r7
            M0.l r0 = r0.q(r1)
        Lb8:
            int r10 = r10 + 1
            goto La7
        Lbb:
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Long> iterator() {
            r2 = this;
            M0.l$a r0 = new M0.l$a
            r1 = 0
            r0.<init>(r2, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r0)
            return r2
    }

    public final M0.l q(long r34) {
            r33 = this;
            r0 = r33
            r1 = r34
            r3 = 1
            long r4 = r0.f11895c
            long r6 = r1 - r4
            r8 = 0
            long r9 = (long) r8
            int r11 = kotlin.jvm.internal.l.i(r6, r9)
            long r12 = r0.f11894b
            r16 = 1
            r14 = 64
            r18 = 0
            if (r11 < 0) goto L3a
            r11 = r8
            r20 = r9
            long r8 = (long) r14
            int r8 = kotlin.jvm.internal.l.i(r6, r8)
            if (r8 >= 0) goto L3d
            int r1 = (int) r6
            long r1 = r16 << r1
            long r3 = r12 & r1
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto L163
            M0.l r4 = new M0.l
            long r8 = r12 | r1
            long[] r5 = r0.f11896d
            long r6 = r0.f11893a
            long r10 = r0.f11895c
            r4.<init>(r5, r6, r8, r10)
            return r4
        L3a:
            r11 = r8
            r20 = r9
        L3d:
            long r8 = (long) r14
            int r10 = kotlin.jvm.internal.l.i(r6, r8)
            r15 = r11
            r22 = r12
            long r11 = r0.f11893a
            r13 = 128(0x80, float:1.8E-43)
            if (r10 < 0) goto L71
            r10 = r14
            r24 = r15
            long r14 = (long) r13
            int r14 = kotlin.jvm.internal.l.i(r6, r14)
            if (r14 >= 0) goto L74
            int r1 = (int) r6
            int r1 = r1 - r10
            long r1 = r16 << r1
            long r3 = r11 & r1
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto L163
            M0.l r13 = new M0.l
            long r15 = r11 | r1
            long[] r14 = r0.f11896d
            long r1 = r0.f11894b
            long r3 = r0.f11895c
            r17 = r1
            r19 = r3
            r13.<init>(r14, r15, r17, r19)
            return r13
        L71:
            r10 = r14
            r24 = r15
        L74:
            long r13 = (long) r13
            int r6 = kotlin.jvm.internal.l.i(r6, r13)
            long[] r7 = r0.f11896d
            if (r6 < 0) goto L124
            boolean r6 = r33.f(r34)
            if (r6 != 0) goto L163
            r25 = r11
            long r10 = (long) r3
            long r27 = r1 + r10
            long r27 = r27 / r8
            r12 = r3
            r29 = r4
            long r3 = r27 * r8
            r5 = r12
            r27 = r13
            r12 = r20
            int r0 = kotlin.jvm.internal.l.i(r3, r12)
            if (r0 >= 0) goto La2
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r3 = r3 - r27
            long r3 = r3 + r10
        La2:
            r12 = r22
            r27 = r25
            r10 = r29
            r14 = 0
        La9:
            int r15 = kotlin.jvm.internal.l.i(r10, r3)
            if (r15 >= 0) goto Lee
            int r15 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r15 == 0) goto Ldb
            if (r14 != 0) goto Lba
            M0.k r14 = new M0.k
            r14.<init>(r7)
        Lba:
            r15 = r24
        Lbc:
            r6 = 64
            if (r15 >= r6) goto Ldb
            long r20 = r16 << r15
            long r20 = r12 & r20
            int r20 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r20 == 0) goto Ld4
            r20 = r5
            long r5 = (long) r15
            long r5 = r5 + r10
            java.lang.Object r0 = r14.f11891a
            F.D r0 = (F.D) r0
            r0.a(r5)
            goto Ld6
        Ld4:
            r20 = r5
        Ld6:
            int r15 = r15 + 1
            r5 = r20
            goto Lbc
        Ldb:
            r20 = r5
            int r0 = (r27 > r18 ? 1 : (r27 == r18 ? 0 : -1))
            if (r0 != 0) goto Le6
            r31 = r3
            r29 = r18
            goto Lf4
        Le6:
            long r10 = r10 + r8
            r5 = r20
            r12 = r27
            r27 = r18
            goto La9
        Lee:
            r20 = r5
            r31 = r10
            r29 = r12
        Lf4:
            M0.l r25 = new M0.l
            if (r14 == 0) goto L118
            java.lang.Object r0 = r14.f11891a
            F.D r0 = (F.D) r0
            int r3 = r0.f3662b
            if (r3 != 0) goto L102
            r0 = 0
            goto L112
        L102:
            long[] r4 = new long[r3]
            long[] r0 = r0.f3661a
            r8 = r24
        L108:
            if (r8 >= r3) goto L111
            r5 = r0[r8]
            r4[r8] = r5
            int r8 = r8 + 1
            goto L108
        L111:
            r0 = r4
        L112:
            if (r0 != 0) goto L115
            goto L118
        L115:
            r26 = r0
            goto L11a
        L118:
            r26 = r7
        L11a:
            r25.<init>(r26, r27, r29, r31)
            r0 = r25
            M0.l r0 = r0.q(r1)
            return r0
        L124:
            r20 = r3
            if (r7 != 0) goto L13c
            M0.l r1 = new M0.l
            r3 = r34
            r5 = r20
            long[] r2 = new long[r5]
            r2[r24] = r3
            long r3 = r0.f11893a
            long r5 = r0.f11894b
            long r7 = r0.f11895c
            r1.<init>(r2, r3, r5, r7)
            return r1
        L13c:
            r3 = r1
            r5 = r20
            int r1 = Gj.r.d(r7, r3)
            if (r1 >= 0) goto L163
            int r1 = r1 + r5
            int r1 = -r1
            int r2 = r7.length
            int r6 = r2 + 1
            long[] r9 = new long[r6]
            r15 = r24
            p242la.C5335f0.j(r7, r9, r15, r15, r1)
            int r5 = r5 + r1
            p242la.C5335f0.j(r7, r9, r5, r1, r2)
            r9[r1] = r3
            M0.l r8 = new M0.l
            long r14 = r0.f11895c
            long r10 = r0.f11893a
            long r12 = r0.f11894b
            r8.<init>(r9, r10, r12, r14)
            return r8
        L163:
            return r0
    }

    public final java.lang.String toString() {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = " ["
            r0.append(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r9, r2)
            r1.<init>(r2)
            java.util.Iterator r9 = r9.iterator()
        L20:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r9.next()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.add(r2)
            goto L20
        L38:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r2 = ""
            r9.append(r2)
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L48:
            if (r4 >= r3) goto L7c
            java.lang.Object r6 = r1.get(r4)
            r7 = 1
            int r5 = r5 + r7
            if (r5 <= r7) goto L57
            java.lang.String r8 = ", "
            r9.append(r8)
        L57:
            if (r6 != 0) goto L5a
            goto L5c
        L5a:
            boolean r7 = r6 instanceof java.lang.CharSequence
        L5c:
            if (r7 == 0) goto L64
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r9.append(r6)
            goto L79
        L64:
            boolean r7 = r6 instanceof java.lang.Character
            if (r7 == 0) goto L72
            java.lang.Character r6 = (java.lang.Character) r6
            char r6 = r6.charValue()
            r9.append(r6)
            goto L79
        L72:
            java.lang.String r6 = r6.toString()
            r9.append(r6)
        L79:
            int r4 = r4 + 1
            goto L48
        L7c:
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r0.append(r9)
            r9 = 93
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            return r9
    }
}
