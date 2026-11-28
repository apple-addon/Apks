package Z2;

/* JADX INFO: renamed from: Z2.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2761j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z2.C2761j0.a f27778d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final N2.c f27779e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static K2.InterfaceC1581i<O2.e> f27780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.util.Set<java.lang.String>> f27781g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f27782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.appwidget.AppWidgetManager f27783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f27784c;

    /* JADX INFO: renamed from: Z2.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f27785a = null;

        static {
                kotlin.jvm.internal.z r0 = new kotlin.jvm.internal.z
                java.lang.Class<Z2.j0$a> r1 = Z2.C2761j0.a.class
                java.lang.String r2 = "appManagerDataStore"
                java.lang.String r3 = "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
                r0.<init>(r2, r3, r1)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.o r0 = r1.h(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r2 = 0
                r1[r2] = r0
                Z2.C2761j0.a.f27785a = r1
                return
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final O2.e.a a(Z2.C2761j0.a r1, java.lang.String r2) {
                r1.getClass()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "provider:"
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                O2.e$a r1 = O2.h.d(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: Z2.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Map<android.content.ComponentName, java.lang.String> f27786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> f27787b;

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ b(int r1) {
                r0 = this;
                bi.y r1 = p042bi.y.f36259a
                r0.<init>(r1, r1)
                return
        }

        public b(java.util.Map<android.content.ComponentName, java.lang.String> r1, java.util.Map<java.lang.String, ? extends java.util.List<android.content.ComponentName>> r2) {
                r0 = this;
                r0.<init>()
                r0.f27786a = r1
                r0.f27787b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Z2.C2761j0.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Z2.j0$b r5 = (Z2.C2761j0.b) r5
                java.util.Map<android.content.ComponentName, java.lang.String> r1 = r5.f27786a
                java.util.Map<android.content.ComponentName, java.lang.String> r3 = r4.f27786a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> r4 = r4.f27787b
                java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> r5 = r5.f27787b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.util.Map<android.content.ComponentName, java.lang.String> r0 = r1.f27786a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> r1 = r1.f27787b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "State(receiverToProviderName="
                r0.<init>(r1)
                java.util.Map<android.content.ComponentName, java.lang.String> r1 = r2.f27786a
                r0.append(r1)
                java.lang.String r1 = ", providerNameToReceivers="
                r0.append(r1)
                java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> r2 = r2.f27787b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            Z2.j0$a r0 = new Z2.j0$a
            r0.<init>()
            Z2.C2761j0.f27778d = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GlanceAppWidgetManager-"
            r0.<init>(r1)
            java.lang.String r1 = android.app.Application.getProcessName()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 14
            r2 = 0
            N2.c r0 = Eg.b.e(r0, r2, r2, r1)
            Z2.C2761j0.f27779e = r0
            java.lang.String r0 = "list::Providers"
            O2.e$a r0 = O2.h.e(r0)
            Z2.C2761j0.f27781g = r0
            return
    }

    public C2761j0(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r1.f27782a = r2
            android.appwidget.AppWidgetManager r2 = android.appwidget.AppWidgetManager.getInstance(r2)
            r1.f27783b = r2
            Ba.J r2 = new Ba.J
            r0 = 4
            r2.<init>(r1, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.f27784c = r2
            return
    }

    public static int b(X2.r r1) {
            boolean r0 = r1 instanceof Z2.C2758i
            if (r0 == 0) goto L9
            Z2.i r1 = (Z2.C2758i) r1
            int r1 = r1.f27770a
            return r1
        L9:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "This method only accepts App Widget Glance Id"
            r1.<init>(r0)
            throw r1
    }

    public final java.lang.Object a(p150gi.i r6) {
            r5 = this;
            android.content.Context r0 = r5.f27782a
            java.lang.String r0 = r0.getPackageName()
            android.appwidget.AppWidgetManager r1 = r5.f27783b
            java.util.List r1 = r1.getInstalledProviders()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r1.next()
            r4 = r3
            android.appwidget.AppWidgetProviderInfo r4 = (android.appwidget.AppWidgetProviderInfo) r4
            android.content.ComponentName r4 = r4.provider
            java.lang.String r4 = r4.getPackageName()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 == 0) goto L17
            r2.add(r3)
            goto L17
        L34:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r1 = r2.iterator()
        L43:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L59
            java.lang.Object r2 = r1.next()
            android.appwidget.AppWidgetProviderInfo r2 = (android.appwidget.AppWidgetProviderInfo) r2
            android.content.ComponentName r2 = r2.provider
            java.lang.String r2 = r2.getClassName()
            r0.add(r2)
            goto L43
        L59:
            java.util.Set r0 = p042bi.v.R0(r0)
            ai.t r5 = r5.f27784c
            java.lang.Object r5 = r5.getValue()
            K2.i r5 = (K2.InterfaceC1581i) r5
            Z2.l0 r1 = new Z2.l0
            r2 = 0
            r1.<init>(r0, r2)
            java.lang.Object r5 = r5.a(r1, r6)
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            if (r5 != r6) goto L74
            return r5
        L74:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public final Z2.C2758i c(int r1) {
            r0 = this;
            android.appwidget.AppWidgetManager r0 = r0.f27783b
            android.appwidget.AppWidgetProviderInfo r0 = r0.getAppWidgetInfo(r1)
            if (r0 == 0) goto Le
            Z2.i r0 = new Z2.i
            r0.<init>(r1)
            return r0
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid AppWidget ID."
            r0.<init>(r1)
            throw r0
    }

    public final java.io.Serializable d(java.lang.Class r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof Z2.C2767m0
            if (r0 == 0) goto L13
            r0 = r8
            Z2.m0 r0 = (Z2.C2767m0) r0
            int r1 = r0.f27822d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27822d = r1
            goto L18
        L13:
            Z2.m0 r0 = new Z2.m0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f27820b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27822d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.Class r7 = r0.f27819a
            p020ai.r.b(r8)
            goto L3f
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r8)
            r0.f27819a = r7
            r0.f27822d = r3
            java.lang.Object r8 = r6.e(r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            Z2.j0$b r8 = (Z2.C2761j0.b) r8
            java.lang.String r7 = r7.getCanonicalName()
            if (r7 == 0) goto L8d
            java.util.Map<java.lang.String, java.util.List<android.content.ComponentName>> r8 = r8.f27787b
            java.lang.Object r7 = r8.get(r7)
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L54
            bi.x r6 = p042bi.x.f36258a
            return r6
        L54:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L5f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r7.next()
            android.content.ComponentName r0 = (android.content.ComponentName) r0
            android.appwidget.AppWidgetManager r1 = r6.f27783b
            int[] r0 = r1.getAppWidgetIds(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
        L79:
            if (r3 >= r2) goto L88
            r4 = r0[r3]
            Z2.i r5 = new Z2.i
            r5.<init>(r4)
            r1.add(r5)
            int r3 = r3 + 1
            goto L79
        L88:
            p042bi.s.D(r1, r8)
            goto L5f
        L8c:
            return r8
        L8d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "no canonical provider name"
            r6.<init>(r7)
            throw r6
    }

    public final java.lang.Object e(p150gi.c r13) {
            r12 = this;
            boolean r0 = r13 instanceof Z2.C2769n0
            if (r0 == 0) goto L13
            r0 = r13
            Z2.n0 r0 = (Z2.C2769n0) r0
            int r1 = r0.f27831d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27831d = r1
            goto L18
        L13:
            Z2.n0 r0 = new Z2.n0
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f27829b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27831d
            r3 = 0
            ai.t r4 = r12.f27784c
            Z2.j0$a r5 = Z2.C2761j0.f27778d
            O2.e$a<java.util.Set<java.lang.String>> r6 = Z2.C2761j0.f27781g
            r7 = 2
            r8 = 1
            r9 = 0
            if (r2 == 0) goto L43
            if (r2 == r8) goto L3d
            if (r2 != r7) goto L35
            Z2.j0 r12 = r0.f27828a
            p020ai.r.b(r13)
            goto Lf3
        L35:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3d:
            Z2.j0 r2 = r0.f27828a
            p020ai.r.b(r13)
            goto L5d
        L43:
            p020ai.r.b(r13)
            java.lang.Object r13 = r4.getValue()
            K2.i r13 = (K2.InterfaceC1581i) r13
            Qj.g r13 = r13.getData()
            r0.f27828a = r12
            r0.f27831d = r8
            java.lang.Object r13 = com.apple.android.music.library3.Q0.v(r13, r0)
            if (r13 != r1) goto L5c
            goto Lf1
        L5c:
            r2 = r12
        L5d:
            r8 = r13
            O2.e r8 = (O2.e) r8
            java.lang.Object r8 = r8.c(r6)
            if (r8 == 0) goto L67
            goto L68
        L67:
            r13 = r9
        L68:
            O2.e r13 = (O2.e) r13
            if (r13 != 0) goto Lf6
            r0.f27828a = r2
            r0.f27831d = r7
            android.appwidget.AppWidgetManager r13 = r12.f27783b
            java.util.List r13 = r13.getInstalledProviders()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r13 = r13.iterator()
        L81:
            boolean r8 = r13.hasNext()
            if (r8 == 0) goto La4
            java.lang.Object r8 = r13.next()
            r10 = r8
            android.appwidget.AppWidgetProviderInfo r10 = (android.appwidget.AppWidgetProviderInfo) r10
            android.content.ComponentName r10 = r10.provider
            java.lang.String r10 = r10.getPackageName()
            android.content.Context r11 = r12.f27782a
            java.lang.String r11 = r11.getPackageName()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L81
            r7.add(r8)
            goto L81
        La4:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r13 = r7.iterator()
        Lad:
            boolean r7 = r13.hasNext()
            if (r7 == 0) goto Le0
            java.lang.Object r7 = r13.next()
            android.appwidget.AppWidgetProviderInfo r7 = (android.appwidget.AppWidgetProviderInfo) r7
            r5.getClass()
            android.content.ComponentName r7 = r7.provider
            java.lang.String r7 = r7.getClassName()
            java.lang.Class r7 = java.lang.Class.forName(r7)
            java.lang.Class[] r8 = new java.lang.Class[r3]
            java.lang.reflect.Constructor r7 = r7.getDeclaredConstructor(r8)
            java.lang.Object[] r8 = new java.lang.Object[r3]
            java.lang.Object r7 = r7.newInstance(r8)
            boolean r8 = r7 instanceof androidx.glance.appwidget.a
            if (r8 == 0) goto Ld9
            androidx.glance.appwidget.a r7 = (androidx.glance.appwidget.a) r7
            goto Lda
        Ld9:
            r7 = r9
        Lda:
            if (r7 == 0) goto Lad
            r12.add(r7)
            goto Lad
        Le0:
            java.lang.Object r13 = r4.getValue()
            K2.i r13 = (K2.InterfaceC1581i) r13
            Z2.k0 r4 = new Z2.k0
            r4.<init>(r12, r9)
            java.lang.Object r13 = r13.a(r4, r0)
            if (r13 != r1) goto Lf2
        Lf1:
            return r1
        Lf2:
            r12 = r2
        Lf3:
            O2.e r13 = (O2.e) r13
            r2 = r12
        Lf6:
            android.content.Context r12 = r2.f27782a
            java.lang.String r12 = r12.getPackageName()
            java.lang.Object r0 = r13.c(r6)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 != 0) goto L10a
            Z2.j0$b r12 = new Z2.j0$b
            r12.<init>(r3)
            return r12
        L10a:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L115:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L13f
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            android.content.ComponentName r3 = new android.content.ComponentName
            r3.<init>(r12, r2)
            O2.e$a r2 = Z2.C2761j0.a.a(r5, r2)
            java.lang.Object r2 = r13.c(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L134
            r4 = r9
            goto L139
        L134:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
        L139:
            if (r4 == 0) goto L115
            r1.add(r4)
            goto L115
        L13f:
            java.util.Map r12 = p042bi.H.y(r1)
            Z2.j0$b r13 = new Z2.j0$b
            java.util.Set r0 = r12.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L154:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L180
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.get(r3)
            if (r4 != 0) goto L174
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.put(r3, r4)
        L174:
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r2 = r2.getKey()
            android.content.ComponentName r2 = (android.content.ComponentName) r2
            r4.add(r2)
            goto L154
        L180:
            r13.<init>(r12, r1)
            return r13
    }

    public final java.lang.Object f(androidx.glance.appwidget.a r3, Z2.AbstractC2753f0 r4, androidx.glance.appwidget.a.e r5) {
            r2 = this;
            Z2.j0$a r0 = Z2.C2761j0.f27778d
            r0.getClass()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            if (r3 == 0) goto L3b
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            if (r4 == 0) goto L33
            ai.t r2 = r2.f27784c
            java.lang.Object r2 = r2.getValue()
            K2.i r2 = (K2.InterfaceC1581i) r2
            Z2.o0 r0 = new Z2.o0
            r1 = 0
            r0.<init>(r3, r4, r1)
            java.lang.Object r2 = r2.a(r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L30
            return r2
        L30:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "no provider name"
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "no receiver name"
            r2.<init>(r3)
            throw r2
    }
}
