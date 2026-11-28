package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements p173i1.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S1.r f59424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ki.n f59425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i1.F.b f59427d;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<i1.F.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ i1.F.a[] $VALUES = null;
        public static final i1.F.a Dispatching = null;
        public static final i1.F.a NotDispatching = null;
        public static final i1.F.a Unknown = null;

        static {
                i1.F$a r0 = new i1.F$a
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2)
                i1.F.a.Unknown = r0
                i1.F$a r1 = new i1.F$a
                java.lang.String r2 = "Dispatching"
                r3 = 1
                r1.<init>(r2, r3)
                i1.F.a.Dispatching = r1
                i1.F$a r2 = new i1.F$a
                java.lang.String r3 = "NotDispatching"
                r4 = 2
                r2.<init>(r3, r4)
                i1.F.a.NotDispatching = r2
                i1.F$a[] r0 = new i1.F.a[]{r0, r1, r2}
                i1.F.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                i1.F.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static i1.F.a valueOf(java.lang.String r1) {
                java.lang.Class<i1.F$a> r0 = i1.F.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                i1.F$a r1 = (i1.F.a) r1
                return r1
        }

        public static i1.F.a[] values() {
                i1.F$a[] r0 = i1.F.a.$VALUES
                java.lang.Object r0 = r0.clone()
                i1.F$a[] r0 = (i1.F.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends I.Q0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i1.F.a f59428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p173i1.C5058o f59429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p173i1.F f59430d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<android.view.MotionEvent, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ i1.F.b f59431a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p173i1.F f59432b;

            public a(i1.F.b r1, p173i1.F r2) {
                    r0 = this;
                    r0.f59431a = r1
                    r0.f59432b = r2
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(android.view.MotionEvent r5) {
                    r4 = this;
                    android.view.MotionEvent r5 = (android.view.MotionEvent) r5
                    int r0 = r5.getActionMasked()
                    r1 = 0
                    java.lang.String r2 = "onTouchEvent"
                    i1.F r3 = r4.f59432b
                    if (r0 != 0) goto L2b
                    S1.r r0 = r3.f59424a
                    if (r0 == 0) goto L27
                    java.lang.Object r5 = r0.invoke(r5)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 == 0) goto L20
                    i1.F$a r5 = i1.F.a.Dispatching
                    goto L22
                L20:
                    i1.F$a r5 = i1.F.a.NotDispatching
                L22:
                    i1.F$b r4 = r4.f59431a
                    r4.f59428b = r5
                    goto L32
                L27:
                    kotlin.jvm.internal.l.m(r2)
                    throw r1
                L2b:
                    S1.r r4 = r3.f59424a
                    if (r4 == 0) goto L35
                    r4.invoke(r5)
                L32:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                L35:
                    kotlin.jvm.internal.l.m(r2)
                    throw r1
            }
        }

        /* JADX INFO: renamed from: i1.F$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0703b extends kotlin.jvm.internal.n implements p308oi.l<android.view.MotionEvent, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p173i1.F f59433a;

            public C0703b(p173i1.F r1) {
                    r0 = this;
                    r0.f59433a = r1
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(android.view.MotionEvent r1) {
                    r0 = this;
                    android.view.MotionEvent r1 = (android.view.MotionEvent) r1
                    i1.F r0 = r0.f59433a
                    S1.r r0 = r0.f59424a
                    if (r0 == 0) goto Le
                    r0.invoke(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                Le:
                    java.lang.String r0 = "onTouchEvent"
                    kotlin.jvm.internal.l.m(r0)
                    r0 = 0
                    throw r0
            }
        }

        public b(p173i1.F r1) {
                r0 = this;
                r0.f59430d = r1
                r1 = 4
                r0.<init>(r1)
                i1.F$a r1 = i1.F.a.Unknown
                r0.f59428b = r1
                return
        }

        public final void C(p173i1.C5058o r8, boolean r9) {
                r7 = this;
                java.lang.Object r0 = r8.f59518a
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                int r2 = r1.size()
                r3 = 0
                r4 = r3
            Lb:
                if (r4 >= r2) goto L20
                java.lang.Object r5 = r0.get(r4)
                i1.x r5 = (p173i1.x) r5
                boolean r5 = r5.b()
                if (r5 == 0) goto L1d
                r7.F(r8)
                return
            L1d:
                int r4 = r4 + 1
                goto Lb
            L20:
                java.lang.Object r2 = r7.f6668a
                m1.A r2 = (p252m1.A) r2
                if (r2 == 0) goto L5b
                r4 = 0
                long r4 = r2.I(r4)
                i1.F$b$a r2 = new i1.F$b$a
                i1.F r6 = r7.f59430d
                r2.<init>(r7, r6)
                G.b.n(r8, r4, r2, r3)
                i1.F$a r7 = r7.f59428b
                i1.F$a r2 = i1.F.a.Dispatching
                if (r7 != r2) goto L5a
                if (r9 == 0) goto L50
                int r7 = r1.size()
            L42:
                if (r3 >= r7) goto L50
                java.lang.Object r9 = r0.get(r3)
                i1.x r9 = (p173i1.x) r9
                r9.a()
                int r3 = r3 + 1
                goto L42
            L50:
                i1.j r7 = r8.f59519b
                if (r7 == 0) goto L5a
                boolean r8 = r6.f59426c
                r8 = r8 ^ 1
                r7.f59499c = r8
            L5a:
                return
            L5b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "layoutCoordinates not set"
                r7.<init>(r8)
                throw r7
        }

        public final void F(p173i1.C5058o r5) {
                r4 = this;
                i1.F$a r0 = r4.f59428b
                i1.F$a r1 = i1.F.a.Dispatching
                if (r0 != r1) goto L26
                java.lang.Object r0 = r4.f6668a
                m1.A r0 = (p252m1.A) r0
                if (r0 == 0) goto L1e
                r1 = 0
                long r0 = r0.I(r1)
                i1.F$b$b r2 = new i1.F$b$b
                i1.F r3 = r4.f59430d
                r2.<init>(r3)
                r3 = 1
                G.b.n(r5, r0, r2, r3)
                goto L26
            L1e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "layoutCoordinates not set"
                r4.<init>(r5)
                throw r4
            L26:
                i1.F$a r5 = i1.F.a.NotDispatching
                r4.f59428b = r5
                return
        }
    }

    public F() {
            r1 = this;
            r1.<init>()
            i1.F$b r0 = new i1.F$b
            r0.<init>(r1)
            r1.f59427d = r0
            return
    }

    @Override // p173i1.C
    public final i1.F.b p1() {
            r0 = this;
            i1.F$b r0 = r0.f59427d
            return r0
    }
}
