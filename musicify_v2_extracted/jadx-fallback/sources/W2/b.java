package W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W2.b.C0258b f24733a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<W2.b.a> {
        private static final /* synthetic */ W2.b.a[] $VALUES = null;
        public static final W2.b.a DETECT_FRAGMENT_REUSE = null;
        public static final W2.b.a DETECT_FRAGMENT_TAG_USAGE = null;
        public static final W2.b.a DETECT_RETAIN_INSTANCE_USAGE = null;
        public static final W2.b.a DETECT_SET_USER_VISIBLE_HINT = null;
        public static final W2.b.a DETECT_TARGET_FRAGMENT_USAGE = null;
        public static final W2.b.a DETECT_WRONG_FRAGMENT_CONTAINER = null;
        public static final W2.b.a DETECT_WRONG_NESTED_HIERARCHY = null;
        public static final W2.b.a PENALTY_DEATH = null;
        public static final W2.b.a PENALTY_LOG = null;

        static {
                W2.b$a r0 = new W2.b$a
                java.lang.String r1 = "PENALTY_LOG"
                r2 = 0
                r0.<init>(r1, r2)
                W2.b.a.PENALTY_LOG = r0
                W2.b$a r1 = new W2.b$a
                java.lang.String r2 = "PENALTY_DEATH"
                r3 = 1
                r1.<init>(r2, r3)
                W2.b.a.PENALTY_DEATH = r1
                W2.b$a r2 = new W2.b$a
                java.lang.String r3 = "DETECT_FRAGMENT_REUSE"
                r4 = 2
                r2.<init>(r3, r4)
                W2.b.a.DETECT_FRAGMENT_REUSE = r2
                W2.b$a r3 = new W2.b$a
                java.lang.String r4 = "DETECT_FRAGMENT_TAG_USAGE"
                r5 = 3
                r3.<init>(r4, r5)
                W2.b.a.DETECT_FRAGMENT_TAG_USAGE = r3
                W2.b$a r4 = new W2.b$a
                java.lang.String r5 = "DETECT_WRONG_NESTED_HIERARCHY"
                r6 = 4
                r4.<init>(r5, r6)
                W2.b.a.DETECT_WRONG_NESTED_HIERARCHY = r4
                W2.b$a r5 = new W2.b$a
                java.lang.String r6 = "DETECT_RETAIN_INSTANCE_USAGE"
                r7 = 5
                r5.<init>(r6, r7)
                W2.b.a.DETECT_RETAIN_INSTANCE_USAGE = r5
                W2.b$a r6 = new W2.b$a
                java.lang.String r7 = "DETECT_SET_USER_VISIBLE_HINT"
                r8 = 6
                r6.<init>(r7, r8)
                W2.b.a.DETECT_SET_USER_VISIBLE_HINT = r6
                W2.b$a r7 = new W2.b$a
                java.lang.String r8 = "DETECT_TARGET_FRAGMENT_USAGE"
                r9 = 7
                r7.<init>(r8, r9)
                W2.b.a.DETECT_TARGET_FRAGMENT_USAGE = r7
                W2.b$a r8 = new W2.b$a
                java.lang.String r9 = "DETECT_WRONG_FRAGMENT_CONTAINER"
                r10 = 8
                r8.<init>(r9, r10)
                W2.b.a.DETECT_WRONG_FRAGMENT_CONTAINER = r8
                W2.b$a[] r0 = new W2.b.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                W2.b.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static W2.b.a valueOf(java.lang.String r1) {
                java.lang.Class<W2.b$a> r0 = W2.b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                W2.b$a r1 = (W2.b.a) r1
                return r1
        }

        public static W2.b.a[] values() {
                W2.b$a[] r0 = W2.b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                W2.b$a[] r0 = (W2.b.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: W2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0258b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final W2.b.C0258b f24734a = null;

        static {
                W2.b$b r0 = new W2.b$b
                r0.<init>()
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                W2.b.C0258b.f24734a = r0
                return
        }
    }

    static {
            W2.b$b r0 = W2.b.C0258b.f24734a
            W2.b.f24733a = r0
            return
    }

    public static W2.b.C0258b a(androidx.fragment.app.ComponentCallbacksC2867o r2) {
        L0:
            if (r2 == 0) goto L16
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L11
            androidx.fragment.app.G r0 = r2.getParentFragmentManager()
            java.lang.String r1 = "declaringFragment.parentFragmentManager"
            kotlin.jvm.internal.l.f(r0, r1)
        L11:
            androidx.fragment.app.o r2 = r2.getParentFragment()
            goto L0
        L16:
            W2.b$b r2 = W2.b.f24733a
            return r2
    }

    public static void b(W2.k r1) {
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto Lc
            androidx.fragment.app.o r1 = r1.f24735a
            r1.getClass()
        Lc:
            return
    }

    public static final void c(androidx.fragment.app.ComponentCallbacksC2867o r3, java.lang.String r4) {
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "previousFragmentId"
            kotlin.jvm.internal.l.g(r4, r0)
            W2.a r0 = new W2.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to reuse fragment "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = " with previous ID "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r3, r4)
            b(r0)
            W2.b$b r3 = a(r3)
            r3.getClass()
            return
    }
}
