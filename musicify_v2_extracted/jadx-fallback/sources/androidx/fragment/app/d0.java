package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.ViewGroup f31052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f31053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f31054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31056e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.fragment.app.d0.b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.fragment.app.O f31057h;

        public a(androidx.fragment.app.d0.b.EnumC0356b r3, androidx.fragment.app.d0.b.a r4, androidx.fragment.app.O r5, p352r2.d r6) {
                r2 = this;
                java.lang.String r0 = "finalState"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "lifecycleImpact"
                kotlin.jvm.internal.l.g(r4, r0)
                androidx.fragment.app.o r0 = r5.f30964c
                java.lang.String r1 = "fragmentStateManager.fragment"
                kotlin.jvm.internal.l.f(r0, r1)
                r2.<init>(r3, r4, r0, r6)
                r2.f31057h = r5
                return
        }

        @Override // androidx.fragment.app.d0.b
        public final void b() {
                r0 = this;
                super.b()
                androidx.fragment.app.O r0 = r0.f31057h
                r0.i()
                return
        }

        @Override // androidx.fragment.app.d0.b
        public final void d() {
                r5 = this;
                androidx.fragment.app.d0$b$a r0 = r5.f31059b
                androidx.fragment.app.d0$b$a r1 = androidx.fragment.app.d0.b.a.ADDING
                r2 = 2
                java.lang.String r3 = "fragmentStateManager.fragment"
                androidx.fragment.app.O r4 = r5.f31057h
                if (r0 != r1) goto L59
                androidx.fragment.app.o r0 = r4.f30964c
                kotlin.jvm.internal.l.f(r0, r3)
                android.view.View r1 = r0.mView
                android.view.View r1 = r1.findFocus()
                if (r1 == 0) goto L27
                r0.setFocusedView(r1)
                boolean r2 = androidx.fragment.app.G.M(r2)
                if (r2 == 0) goto L27
                r1.toString()
                r0.toString()
            L27:
                androidx.fragment.app.o r5 = r5.f31060c
                android.view.View r5 = r5.requireView()
                java.lang.String r1 = "this.fragment.requireView()"
                kotlin.jvm.internal.l.f(r5, r1)
                android.view.ViewParent r1 = r5.getParent()
                r2 = 0
                if (r1 != 0) goto L3f
                r4.a()
                r5.setAlpha(r2)
            L3f:
                float r1 = r5.getAlpha()
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 != 0) goto L51
                int r1 = r5.getVisibility()
                if (r1 != 0) goto L51
                r1 = 4
                r5.setVisibility(r1)
            L51:
                float r0 = r0.getPostOnViewCreatedAlpha()
                r5.setAlpha(r0)
                return
            L59:
                androidx.fragment.app.d0$b$a r5 = androidx.fragment.app.d0.b.a.REMOVING
                if (r0 != r5) goto L81
                androidx.fragment.app.o r5 = r4.f30964c
                kotlin.jvm.internal.l.f(r5, r3)
                android.view.View r0 = r5.requireView()
                java.lang.String r1 = "fragment.requireView()"
                kotlin.jvm.internal.l.f(r0, r1)
                boolean r1 = androidx.fragment.app.G.M(r2)
                if (r1 == 0) goto L7e
                android.view.View r1 = r0.findFocus()
                java.util.Objects.toString(r1)
                r0.toString()
                r5.toString()
            L7e:
                r0.clearFocus()
            L81:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.fragment.app.d0.b.EnumC0356b f31058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.fragment.app.d0.b.a f31059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.fragment.app.ComponentCallbacksC2867o f31060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList f31061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.LinkedHashSet f31062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f31063f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f31064g;

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<androidx.fragment.app.d0.b.a> {
            private static final /* synthetic */ androidx.fragment.app.d0.b.a[] $VALUES = null;
            public static final androidx.fragment.app.d0.b.a ADDING = null;
            public static final androidx.fragment.app.d0.b.a NONE = null;
            public static final androidx.fragment.app.d0.b.a REMOVING = null;

            static {
                    androidx.fragment.app.d0$b$a r0 = new androidx.fragment.app.d0$b$a
                    java.lang.String r1 = "NONE"
                    r2 = 0
                    r0.<init>(r1, r2)
                    androidx.fragment.app.d0.b.a.NONE = r0
                    androidx.fragment.app.d0$b$a r1 = new androidx.fragment.app.d0$b$a
                    java.lang.String r2 = "ADDING"
                    r3 = 1
                    r1.<init>(r2, r3)
                    androidx.fragment.app.d0.b.a.ADDING = r1
                    androidx.fragment.app.d0$b$a r2 = new androidx.fragment.app.d0$b$a
                    java.lang.String r3 = "REMOVING"
                    r4 = 2
                    r2.<init>(r3, r4)
                    androidx.fragment.app.d0.b.a.REMOVING = r2
                    androidx.fragment.app.d0$b$a[] r0 = new androidx.fragment.app.d0.b.a[]{r0, r1, r2}
                    androidx.fragment.app.d0.b.a.$VALUES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static androidx.fragment.app.d0.b.a valueOf(java.lang.String r1) {
                    java.lang.Class<androidx.fragment.app.d0$b$a> r0 = androidx.fragment.app.d0.b.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    androidx.fragment.app.d0$b$a r1 = (androidx.fragment.app.d0.b.a) r1
                    return r1
            }

            public static androidx.fragment.app.d0.b.a[] values() {
                    androidx.fragment.app.d0$b$a[] r0 = androidx.fragment.app.d0.b.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    androidx.fragment.app.d0$b$a[] r0 = (androidx.fragment.app.d0.b.a[]) r0
                    return r0
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum EnumC0356b extends java.lang.Enum<androidx.fragment.app.d0.b.EnumC0356b> {
            private static final /* synthetic */ androidx.fragment.app.d0.b.EnumC0356b[] $VALUES = null;
            public static final androidx.fragment.app.d0.b.EnumC0356b.a Companion = null;
            public static final androidx.fragment.app.d0.b.EnumC0356b GONE = null;
            public static final androidx.fragment.app.d0.b.EnumC0356b INVISIBLE = null;
            public static final androidx.fragment.app.d0.b.EnumC0356b REMOVED = null;
            public static final androidx.fragment.app.d0.b.EnumC0356b VISIBLE = null;

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a {
                public static androidx.fragment.app.d0.b.EnumC0356b a(android.view.View r2) {
                        java.lang.String r0 = "<this>"
                        kotlin.jvm.internal.l.g(r2, r0)
                        float r0 = r2.getAlpha()
                        r1 = 0
                        int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                        if (r0 != 0) goto L17
                        int r0 = r2.getVisibility()
                        if (r0 != 0) goto L17
                        androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.INVISIBLE
                        return r2
                    L17:
                        int r2 = r2.getVisibility()
                        androidx.fragment.app.d0$b$b r2 = b(r2)
                        return r2
                }

                public static androidx.fragment.app.d0.b.EnumC0356b b(int r2) {
                        if (r2 == 0) goto L1b
                        r0 = 4
                        if (r2 == r0) goto L18
                        r0 = 8
                        if (r2 != r0) goto Lc
                        androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.GONE
                        return r2
                    Lc:
                        java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                        java.lang.String r1 = "Unknown visibility "
                        java.lang.String r2 = F9.c.a(r2, r1)
                        r0.<init>(r2)
                        throw r0
                    L18:
                        androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.INVISIBLE
                        return r2
                    L1b:
                        androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
                        return r2
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0357b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f31065a = null;

                static {
                        androidx.fragment.app.d0$b$b[] r0 = androidx.fragment.app.d0.b.EnumC0356b.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.GONE     // Catch: java.lang.NoSuchFieldError -> L22
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                        r2 = 3
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                    L22:
                        androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.INVISIBLE     // Catch: java.lang.NoSuchFieldError -> L2b
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                        r2 = 4
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                    L2b:
                        androidx.fragment.app.d0.b.EnumC0356b.C0357b.f31065a = r0
                        return
                }
            }

            static {
                    androidx.fragment.app.d0$b$b r0 = new androidx.fragment.app.d0$b$b
                    java.lang.String r1 = "REMOVED"
                    r2 = 0
                    r0.<init>(r1, r2)
                    androidx.fragment.app.d0.b.EnumC0356b.REMOVED = r0
                    androidx.fragment.app.d0$b$b r1 = new androidx.fragment.app.d0$b$b
                    java.lang.String r2 = "VISIBLE"
                    r3 = 1
                    r1.<init>(r2, r3)
                    androidx.fragment.app.d0.b.EnumC0356b.VISIBLE = r1
                    androidx.fragment.app.d0$b$b r2 = new androidx.fragment.app.d0$b$b
                    java.lang.String r3 = "GONE"
                    r4 = 2
                    r2.<init>(r3, r4)
                    androidx.fragment.app.d0.b.EnumC0356b.GONE = r2
                    androidx.fragment.app.d0$b$b r3 = new androidx.fragment.app.d0$b$b
                    java.lang.String r4 = "INVISIBLE"
                    r5 = 3
                    r3.<init>(r4, r5)
                    androidx.fragment.app.d0.b.EnumC0356b.INVISIBLE = r3
                    androidx.fragment.app.d0$b$b[] r0 = new androidx.fragment.app.d0.b.EnumC0356b[]{r0, r1, r2, r3}
                    androidx.fragment.app.d0.b.EnumC0356b.$VALUES = r0
                    androidx.fragment.app.d0$b$b$a r0 = new androidx.fragment.app.d0$b$b$a
                    r0.<init>()
                    androidx.fragment.app.d0.b.EnumC0356b.Companion = r0
                    return
            }

            public EnumC0356b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static androidx.fragment.app.d0.b.EnumC0356b valueOf(java.lang.String r1) {
                    java.lang.Class<androidx.fragment.app.d0$b$b> r0 = androidx.fragment.app.d0.b.EnumC0356b.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    androidx.fragment.app.d0$b$b r1 = (androidx.fragment.app.d0.b.EnumC0356b) r1
                    return r1
            }

            public static androidx.fragment.app.d0.b.EnumC0356b[] values() {
                    androidx.fragment.app.d0$b$b[] r0 = androidx.fragment.app.d0.b.EnumC0356b.$VALUES
                    java.lang.Object r0 = r0.clone()
                    androidx.fragment.app.d0$b$b[] r0 = (androidx.fragment.app.d0.b.EnumC0356b[]) r0
                    return r0
            }

            public final void a(android.view.View r3) {
                    r2 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.l.g(r3, r0)
                    int[] r0 = androidx.fragment.app.d0.b.EnumC0356b.C0357b.f31065a
                    int r2 = r2.ordinal()
                    r2 = r0[r2]
                    r0 = 1
                    r1 = 2
                    if (r2 == r0) goto L44
                    if (r2 == r1) goto L36
                    r0 = 3
                    if (r2 == r0) goto L27
                    r0 = 4
                    if (r2 == r0) goto L1a
                    goto L61
                L1a:
                    boolean r2 = androidx.fragment.app.G.M(r1)
                    if (r2 == 0) goto L23
                    r3.toString()
                L23:
                    r3.setVisibility(r0)
                    return
                L27:
                    boolean r2 = androidx.fragment.app.G.M(r1)
                    if (r2 == 0) goto L30
                    r3.toString()
                L30:
                    r2 = 8
                    r3.setVisibility(r2)
                    return
                L36:
                    boolean r2 = androidx.fragment.app.G.M(r1)
                    if (r2 == 0) goto L3f
                    r3.toString()
                L3f:
                    r2 = 0
                    r3.setVisibility(r2)
                    return
                L44:
                    android.view.ViewParent r2 = r3.getParent()
                    boolean r0 = r2 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L4f
                    android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                    goto L50
                L4f:
                    r2 = 0
                L50:
                    if (r2 == 0) goto L61
                    boolean r0 = androidx.fragment.app.G.M(r1)
                    if (r0 == 0) goto L5e
                    r3.toString()
                    r2.toString()
                L5e:
                    r2.removeView(r3)
                L61:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31066a = null;

            static {
                    androidx.fragment.app.d0$b$a[] r0 = androidx.fragment.app.d0.b.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.fragment.app.d0$b$a r1 = androidx.fragment.app.d0.b.a.ADDING     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    androidx.fragment.app.d0$b$a r1 = androidx.fragment.app.d0.b.a.REMOVING     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.fragment.app.d0$b$a r1 = androidx.fragment.app.d0.b.a.NONE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.fragment.app.d0.b.c.f31066a = r0
                    return
            }
        }

        public b(androidx.fragment.app.d0.b.EnumC0356b r2, androidx.fragment.app.d0.b.a r3, androidx.fragment.app.ComponentCallbacksC2867o r4, p352r2.d r5) {
                r1 = this;
                java.lang.String r0 = "finalState"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "lifecycleImpact"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "fragment"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f31058a = r2
                r1.f31059b = r3
                r1.f31060c = r4
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.f31061d = r2
                java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
                r2.<init>()
                r1.f31062e = r2
                J4.Y r2 = new J4.Y
                r3 = 4
                r2.<init>(r1, r3)
                r5.a(r2)
                return
        }

        public final void a() {
                r4 = this;
                boolean r0 = r4.f31063f
                if (r0 == 0) goto L5
                goto L58
            L5:
                r0 = 1
                r4.f31063f = r0
                java.util.LinkedHashSet r1 = r4.f31062e
                boolean r2 = r1.isEmpty()
                if (r2 == 0) goto L14
                r4.b()
                return
            L14:
                java.util.Set r4 = p042bi.v.Q0(r1)
                java.util.Iterator r4 = r4.iterator()
            L1c:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L58
                java.lang.Object r1 = r4.next()
                r2.d r1 = (p352r2.d) r1
                monitor-enter(r1)
                boolean r2 = r1.f74664a     // Catch: java.lang.Throwable -> L2f
                if (r2 == 0) goto L31
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
                goto L1c
            L2f:
                r4 = move-exception
                goto L56
            L31:
                r1.f74664a = r0     // Catch: java.lang.Throwable -> L2f
                r1.f74666c = r0     // Catch: java.lang.Throwable -> L2f
                r2.d$a r2 = r1.f74665b     // Catch: java.lang.Throwable -> L2f
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
                r3 = 0
                if (r2 == 0) goto L4b
                r2.onCancel()     // Catch: java.lang.Throwable -> L3f
                goto L4b
            L3f:
                r4 = move-exception
                monitor-enter(r1)
                r1.f74666c = r3     // Catch: java.lang.Throwable -> L48
                r1.notifyAll()     // Catch: java.lang.Throwable -> L48
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
                throw r4
            L48:
                r4 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
                throw r4
            L4b:
                monitor-enter(r1)
                r1.f74666c = r3     // Catch: java.lang.Throwable -> L53
                r1.notifyAll()     // Catch: java.lang.Throwable -> L53
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
                goto L1c
            L53:
                r4 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
                throw r4
            L56:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
                throw r4
            L58:
                return
        }

        public void b() {
                r1 = this;
                boolean r0 = r1.f31064g
                if (r0 == 0) goto L5
                goto L28
            L5:
                r0 = 2
                boolean r0 = androidx.fragment.app.G.M(r0)
                if (r0 == 0) goto Lf
                r1.toString()
            Lf:
                r0 = 1
                r1.f31064g = r0
                java.util.ArrayList r1 = r1.f31061d
                java.util.Iterator r1 = r1.iterator()
            L18:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L28
                java.lang.Object r0 = r1.next()
                java.lang.Runnable r0 = (java.lang.Runnable) r0
                r0.run()
                goto L18
            L28:
                return
        }

        public final void c(androidx.fragment.app.d0.b.EnumC0356b r4, androidx.fragment.app.d0.b.a r5) {
                r3 = this;
                java.lang.String r0 = "finalState"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "lifecycleImpact"
                kotlin.jvm.internal.l.g(r5, r0)
                int[] r0 = androidx.fragment.app.d0.b.c.f31066a
                int r5 = r5.ordinal()
                r5 = r0[r5]
                r0 = 1
                androidx.fragment.app.o r1 = r3.f31060c
                r2 = 2
                if (r5 == r0) goto L54
                if (r5 == r2) goto L38
                r0 = 3
                if (r5 == r0) goto L1e
                goto L70
            L1e:
                androidx.fragment.app.d0$b$b r5 = r3.f31058a
                androidx.fragment.app.d0$b$b r0 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED
                if (r5 == r0) goto L70
                boolean r5 = androidx.fragment.app.G.M(r2)
                if (r5 == 0) goto L35
                java.util.Objects.toString(r1)
                androidx.fragment.app.d0$b$b r5 = r3.f31058a
                java.util.Objects.toString(r5)
                r4.toString()
            L35:
                r3.f31058a = r4
                return
            L38:
                boolean r4 = androidx.fragment.app.G.M(r2)
                if (r4 == 0) goto L4b
                java.util.Objects.toString(r1)
                androidx.fragment.app.d0$b$b r4 = r3.f31058a
                java.util.Objects.toString(r4)
                androidx.fragment.app.d0$b$a r4 = r3.f31059b
                java.util.Objects.toString(r4)
            L4b:
                androidx.fragment.app.d0$b$b r4 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED
                r3.f31058a = r4
                androidx.fragment.app.d0$b$a r4 = androidx.fragment.app.d0.b.a.REMOVING
                r3.f31059b = r4
                return
            L54:
                androidx.fragment.app.d0$b$b r4 = r3.f31058a
                androidx.fragment.app.d0$b$b r5 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED
                if (r4 != r5) goto L70
                boolean r4 = androidx.fragment.app.G.M(r2)
                if (r4 == 0) goto L68
                java.util.Objects.toString(r1)
                androidx.fragment.app.d0$b$a r4 = r3.f31059b
                java.util.Objects.toString(r4)
            L68:
                androidx.fragment.app.d0$b$b r4 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
                r3.f31058a = r4
                androidx.fragment.app.d0$b$a r4 = androidx.fragment.app.d0.b.a.ADDING
                r3.f31059b = r4
            L70:
                return
        }

        public void d() {
                r0 = this;
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                int r0 = java.lang.System.identityHashCode(r3)
                java.lang.String r0 = java.lang.Integer.toHexString(r0)
                java.lang.String r1 = "Operation {"
                java.lang.String r2 = "} {finalState = "
                java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
                androidx.fragment.app.d0$b$b r1 = r3.f31058a
                r0.append(r1)
                java.lang.String r1 = " lifecycleImpact = "
                r0.append(r1)
                androidx.fragment.app.d0$b$a r1 = r3.f31059b
                r0.append(r1)
                java.lang.String r1 = " fragment = "
                r0.append(r1)
                androidx.fragment.app.o r3 = r3.f31060c
                r0.append(r3)
                r3 = 125(0x7d, float:1.75E-43)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31067a = null;

        static {
                androidx.fragment.app.d0$b$a[] r0 = androidx.fragment.app.d0.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.fragment.app.d0$b$a r1 = androidx.fragment.app.d0.b.a.NONE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.fragment.app.d0.c.f31067a = r0
                return
        }
    }

    public d0(android.view.ViewGroup r2) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f31052a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f31053b = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f31054c = r2
            return
    }

    public static final androidx.fragment.app.d0 f(android.view.ViewGroup r2, androidx.fragment.app.G r3) {
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fragmentManager"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.fragment.app.e0 r3 = r3.L()
            java.lang.String r0 = "fragmentManager.specialEffectsControllerFactory"
            kotlin.jvm.internal.l.f(r3, r0)
            r3 = 2131364396(0x7f0a0a2c, float:1.8348628E38)
            java.lang.Object r0 = r2.getTag(r3)
            boolean r1 = r0 instanceof androidx.fragment.app.d0
            if (r1 == 0) goto L21
            androidx.fragment.app.d0 r0 = (androidx.fragment.app.d0) r0
            return r0
        L21:
            androidx.fragment.app.i r0 = new androidx.fragment.app.i
            r0.<init>(r2)
            r2.setTag(r3, r0)
            return r0
    }

    public final void a(androidx.fragment.app.d0.b.EnumC0356b r5, androidx.fragment.app.d0.b.a r6, androidx.fragment.app.O r7) {
            r4 = this;
            java.util.ArrayList r0 = r4.f31053b
            monitor-enter(r0)
            r2.d r1 = new r2.d     // Catch: java.lang.Throwable -> L1a
            r1.<init>()     // Catch: java.lang.Throwable -> L1a
            androidx.fragment.app.o r2 = r7.f30964c     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "fragmentStateManager.fragment"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L1a
            androidx.fragment.app.d0$b r2 = r4.d(r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L1c
            r2.c(r5, r6)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            return
        L1a:
            r4 = move-exception
            goto L3f
        L1c:
            androidx.fragment.app.d0$a r2 = new androidx.fragment.app.d0$a     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r5, r6, r7, r1)     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayList r5 = r4.f31053b     // Catch: java.lang.Throwable -> L1a
            r5.add(r2)     // Catch: java.lang.Throwable -> L1a
            androidx.fragment.app.c0 r5 = new androidx.fragment.app.c0     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r4, r2)     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayList r6 = r2.f31061d     // Catch: java.lang.Throwable -> L1a
            r6.add(r5)     // Catch: java.lang.Throwable -> L1a
            C3.X r5 = new C3.X     // Catch: java.lang.Throwable -> L1a
            r6 = 2
            r5.<init>(r4, r6, r2)     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayList r4 = r2.f31061d     // Catch: java.lang.Throwable -> L1a
            r4.add(r5)     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            return
        L3f:
            monitor-exit(r0)
            throw r4
    }

    public abstract void b(java.util.ArrayList r1, boolean r2);

    public final void c() {
            r6 = this;
            boolean r0 = r6.f31056e
            if (r0 == 0) goto L5
            return
        L5:
            android.view.ViewGroup r0 = r6.f31052a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r0 = r0.isAttachedToWindow()
            r1 = 0
            if (r0 != 0) goto L16
            r6.e()
            r6.f31055d = r1
            return
        L16:
            java.util.ArrayList r0 = r6.f31053b
            monitor-enter(r0)
            java.util.ArrayList r2 = r6.f31053b     // Catch: java.lang.Throwable -> L47
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L8a
            java.util.ArrayList r2 = r6.f31054c     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r2 = p042bi.v.O0(r2)     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r3 = r6.f31054c     // Catch: java.lang.Throwable -> L47
            r3.clear()     // Catch: java.lang.Throwable -> L47
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L47
        L30:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L47
            r4 = 2
            if (r3 == 0) goto L56
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L47
            androidx.fragment.app.d0$b r3 = (androidx.fragment.app.d0.b) r3     // Catch: java.lang.Throwable -> L47
            boolean r4 = androidx.fragment.app.G.M(r4)     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L49
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L47
            goto L49
        L47:
            r6 = move-exception
            goto L8e
        L49:
            r3.a()     // Catch: java.lang.Throwable -> L47
            boolean r4 = r3.f31064g     // Catch: java.lang.Throwable -> L47
            if (r4 != 0) goto L30
            java.util.ArrayList r4 = r6.f31054c     // Catch: java.lang.Throwable -> L47
            r4.add(r3)     // Catch: java.lang.Throwable -> L47
            goto L30
        L56:
            r6.h()     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r2 = r6.f31053b     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r2 = p042bi.v.O0(r2)     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r3 = r6.f31053b     // Catch: java.lang.Throwable -> L47
            r3.clear()     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r3 = r6.f31054c     // Catch: java.lang.Throwable -> L47
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L47
            androidx.fragment.app.G.M(r4)     // Catch: java.lang.Throwable -> L47
            java.util.Iterator r3 = r2.iterator()     // Catch: java.lang.Throwable -> L47
        L70:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L80
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L47
            androidx.fragment.app.d0$b r5 = (androidx.fragment.app.d0.b) r5     // Catch: java.lang.Throwable -> L47
            r5.d()     // Catch: java.lang.Throwable -> L47
            goto L70
        L80:
            boolean r3 = r6.f31055d     // Catch: java.lang.Throwable -> L47
            r6.b(r2, r3)     // Catch: java.lang.Throwable -> L47
            r6.f31055d = r1     // Catch: java.lang.Throwable -> L47
            androidx.fragment.app.G.M(r4)     // Catch: java.lang.Throwable -> L47
        L8a:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)
            return
        L8e:
            monitor-exit(r0)
            throw r6
    }

    public final androidx.fragment.app.d0.b d(androidx.fragment.app.ComponentCallbacksC2867o r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f31053b
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r3.next()
            r1 = r0
            androidx.fragment.app.d0$b r1 = (androidx.fragment.app.d0.b) r1
            androidx.fragment.app.o r2 = r1.f31060c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L6
            boolean r1 = r1.f31063f
            if (r1 != 0) goto L6
            goto L21
        L20:
            r0 = 0
        L21:
            androidx.fragment.app.d0$b r0 = (androidx.fragment.app.d0.b) r0
            return r0
    }

    public final void e() {
            r6 = this;
            r0 = 2
            androidx.fragment.app.G.M(r0)
            android.view.ViewGroup r1 = r6.f31052a
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            boolean r1 = r1.isAttachedToWindow()
            java.util.ArrayList r2 = r6.f31053b
            monitor-enter(r2)
            r6.h()     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r3 = r6.f31053b     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L28
        L18:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L28
            androidx.fragment.app.d0$b r4 = (androidx.fragment.app.d0.b) r4     // Catch: java.lang.Throwable -> L28
            r4.d()     // Catch: java.lang.Throwable -> L28
            goto L18
        L28:
            r6 = move-exception
            goto L84
        L2a:
            java.util.ArrayList r3 = r6.f31054c     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r3 = p042bi.v.O0(r3)     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L28
        L34:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L55
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L28
            androidx.fragment.app.d0$b r4 = (androidx.fragment.app.d0.b) r4     // Catch: java.lang.Throwable -> L28
            boolean r5 = androidx.fragment.app.G.M(r0)     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L51
            if (r1 == 0) goto L49
            goto L4e
        L49:
            android.view.ViewGroup r5 = r6.f31052a     // Catch: java.lang.Throwable -> L28
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L28
        L4e:
            java.util.Objects.toString(r4)     // Catch: java.lang.Throwable -> L28
        L51:
            r4.a()     // Catch: java.lang.Throwable -> L28
            goto L34
        L55:
            java.util.ArrayList r3 = r6.f31053b     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r3 = p042bi.v.O0(r3)     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L28
        L5f:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L80
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L28
            androidx.fragment.app.d0$b r4 = (androidx.fragment.app.d0.b) r4     // Catch: java.lang.Throwable -> L28
            boolean r5 = androidx.fragment.app.G.M(r0)     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L7c
            if (r1 == 0) goto L74
            goto L79
        L74:
            android.view.ViewGroup r5 = r6.f31052a     // Catch: java.lang.Throwable -> L28
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L28
        L79:
            java.util.Objects.toString(r4)     // Catch: java.lang.Throwable -> L28
        L7c:
            r4.a()     // Catch: java.lang.Throwable -> L28
            goto L5f
        L80:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)
            return
        L84:
            monitor-exit(r2)
            throw r6
    }

    public final void g() {
            r8 = this;
            java.util.ArrayList r0 = r8.f31053b
            monitor-enter(r0)
            r8.h()     // Catch: java.lang.Throwable -> L39
            java.util.ArrayList r1 = r8.f31053b     // Catch: java.lang.Throwable -> L39
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L39
            java.util.ListIterator r1 = r1.listIterator(r2)     // Catch: java.lang.Throwable -> L39
        L10:
            boolean r2 = r1.hasPrevious()     // Catch: java.lang.Throwable -> L39
            r3 = 0
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r1.previous()     // Catch: java.lang.Throwable -> L39
            r4 = r2
            androidx.fragment.app.d0$b r4 = (androidx.fragment.app.d0.b) r4     // Catch: java.lang.Throwable -> L39
            androidx.fragment.app.d0$b$b$a r5 = androidx.fragment.app.d0.b.EnumC0356b.Companion     // Catch: java.lang.Throwable -> L39
            androidx.fragment.app.o r6 = r4.f31060c     // Catch: java.lang.Throwable -> L39
            android.view.View r6 = r6.mView     // Catch: java.lang.Throwable -> L39
            java.lang.String r7 = "operation.fragment.mView"
            kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Throwable -> L39
            r5.getClass()     // Catch: java.lang.Throwable -> L39
            androidx.fragment.app.d0$b$b r5 = androidx.fragment.app.d0.b.EnumC0356b.a.a(r6)     // Catch: java.lang.Throwable -> L39
            androidx.fragment.app.d0$b$b r4 = r4.f31058a     // Catch: java.lang.Throwable -> L39
            androidx.fragment.app.d0$b$b r6 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE     // Catch: java.lang.Throwable -> L39
            if (r4 != r6) goto L10
            if (r5 == r6) goto L10
            goto L3c
        L39:
            r8 = move-exception
            goto L50
        L3b:
            r2 = r3
        L3c:
            androidx.fragment.app.d0$b r2 = (androidx.fragment.app.d0.b) r2     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L42
            androidx.fragment.app.o r3 = r2.f31060c     // Catch: java.lang.Throwable -> L39
        L42:
            if (r3 == 0) goto L49
            boolean r1 = r3.isPostponed()     // Catch: java.lang.Throwable -> L39
            goto L4a
        L49:
            r1 = 0
        L4a:
            r8.f31056e = r1     // Catch: java.lang.Throwable -> L39
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L39
            monitor-exit(r0)
            return
        L50:
            monitor-exit(r0)
            throw r8
    }

    public final void h() {
            r3 = this;
            java.util.ArrayList r3 = r3.f31053b
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r3.next()
            androidx.fragment.app.d0$b r0 = (androidx.fragment.app.d0.b) r0
            androidx.fragment.app.d0$b$a r1 = r0.f31059b
            androidx.fragment.app.d0$b$a r2 = androidx.fragment.app.d0.b.a.ADDING
            if (r1 != r2) goto L6
            androidx.fragment.app.o r1 = r0.f31060c
            android.view.View r1 = r1.requireView()
            java.lang.String r2 = "fragment.requireView()"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.fragment.app.d0$b$b$a r2 = androidx.fragment.app.d0.b.EnumC0356b.Companion
            int r1 = r1.getVisibility()
            r2.getClass()
            androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.a.b(r1)
            androidx.fragment.app.d0$b$a r2 = androidx.fragment.app.d0.b.a.NONE
            r0.c(r1, r2)
            goto L6
        L36:
            return
    }
}
