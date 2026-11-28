package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Z2.AbstractC2753f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p341qc.c f74166c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f74167d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z2.k1.a f74168e = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74169a = null;

        static {
                mc.O$c[] r0 = mc.O.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                mc.O$c r1 = mc.O.c.DEFAULT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                mc.O$c r1 = mc.O.c.SEEKABLE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                mc.O$c r1 = mc.O.c.LIVE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                qc.c.a.f74169a = r0
                return
        }
    }

    static {
            qc.c r0 = new qc.c
            r0.<init>()
            p341qc.c.f74166c = r0
            java.lang.Class<qc.c> r0 = p341qc.c.class
            java.lang.String r0 = r0.getSimpleName()
            p341qc.c.f74167d = r0
            Z2.k1$a r0 = Z2.k1.a.f27794a
            p341qc.c.f74168e = r0
            return
    }

    public c() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public static void h(long r6) {
            r0 = 4
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L94
            r0 = 2
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L94
            r0 = 512(0x200, double:2.53E-321)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            goto L94
        L14:
            r0 = 32
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 != 0) goto L55
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            z3.w r6 = p263mc.O.f65278q
            mc.O$c r6 = p263mc.O.h(r6)
            int[] r7 = qc.c.a.f74169a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            if (r6 == r3) goto L49
            if (r6 == r2) goto L3d
            if (r6 != r1) goto L37
            goto L93
        L37:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L3d:
            K.f1 r6 = new K.f1
            r7 = 5
            r6.<init>(r7)
            java.lang.String r7 = "handleSeekForward"
            p263mc.O.q(r7, r6)
            return
        L49:
            com.apple.android.music.collection.mediaapi.fragment.h0 r6 = new com.apple.android.music.collection.mediaapi.fragment.h0
            r7 = 3
            r6.<init>(r7)
            java.lang.String r7 = "handleSkipNext"
            p263mc.O.q(r7, r6)
            return
        L55:
            r4 = 16
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 != 0) goto L93
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            z3.w r6 = p263mc.O.f65278q
            mc.O$c r6 = p263mc.O.h(r6)
            int[] r7 = qc.c.a.f74169a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            if (r6 == r3) goto L87
            if (r6 == r2) goto L7b
            if (r6 != r1) goto L75
            goto L93
        L75:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L7b:
            K.Z0 r6 = new K.Z0
            r7 = 5
            r6.<init>(r7)
            java.lang.String r7 = "handleSeekBackward"
            p263mc.O.q(r7, r6)
            return
        L87:
            Ba.q r6 = new Ba.q
            r7 = 8
            r6.<init>(r7)
            java.lang.String r7 = "handleSkipPrevious"
            p263mc.O.q(r7, r6)
        L93:
            return
        L94:
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            p263mc.O.j()
            return
    }

    @Override // Z2.AbstractC2753f0
    public final Z2.k1 c() {
            r0 = this;
            Z2.k1$a r0 = p341qc.c.f74168e
            return r0
    }

    @Override // Z2.AbstractC2753f0
    public final void d(android.content.Context r4, X2.r r5, int r6, java.lang.Throwable r7) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "glanceId"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r7, r0)
            mc.O r0 = p263mc.O.f65263a
            java.lang.String r1 = p341qc.c.f74167d
            java.lang.String r2 = "TAG"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.getClass()
            p263mc.O.i(r1, r7)
            super.d(r4, r5, r6, r7)
            return
    }

    @Override // Z2.AbstractC2753f0
    public final p129fi.a e(android.content.Context r3, X2.r r4, p150gi.c r5) {
            r2 = this;
            boolean r3 = r5 instanceof p341qc.d
            if (r3 == 0) goto L13
            r3 = r5
            qc.d r3 = (p341qc.d) r3
            int r4 = r3.f74172c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f74172c = r4
            goto L18
        L13:
            qc.d r3 = new qc.d
            r3.<init>(r2, r5)
        L18:
            java.lang.Object r2 = r3.f74170a
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f74172c
            r0 = 1
            if (r5 == 0) goto L2f
            if (r5 == r0) goto L2b
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L2b:
            p020ai.r.b(r2)
            goto L3d
        L2f:
            p020ai.r.b(r2)
            H0.h r2 = p341qc.b.f74164a
            r3.f74172c = r0
            fi.a r2 = Z2.C2759i0.a(r2, r3)
            if (r2 != r4) goto L3d
            return r4
        L3d:
            ai.h r2 = new ai.h
            r2.<init>()
            throw r2
    }
}
