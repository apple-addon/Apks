package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends androidx.lifecycle.AbstractC2922u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p370s.a<androidx.lifecycle.B, androidx.lifecycle.D.a> f31430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u.b f31431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.ref.WeakReference<androidx.lifecycle.C> f31432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList<androidx.lifecycle.AbstractC2922u.b> f31436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Qj.y0 f31437j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.AbstractC2922u.b f31438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.lifecycle.A f31439b;

        public final void a(androidx.lifecycle.C r4, androidx.lifecycle.AbstractC2922u.a r5) {
                r3 = this;
                androidx.lifecycle.u$b r0 = r5.a()
                androidx.lifecycle.u$b r1 = r3.f31438a
                java.lang.String r2 = "state1"
                kotlin.jvm.internal.l.g(r1, r2)
                if (r0 == 0) goto L14
                int r2 = r0.compareTo(r1)
                if (r2 >= 0) goto L14
                r1 = r0
            L14:
                r3.f31438a = r1
                androidx.lifecycle.A r1 = r3.f31439b
                r1.i(r4, r5)
                r3.f31438a = r0
                return
        }
    }

    public D(androidx.lifecycle.C r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r1.<init>(r2, r0)
            return
    }

    public D(androidx.lifecycle.C r2, boolean r3) {
            r1 = this;
            r1.<init>()
            r1.f31429b = r3
            s.a r3 = new s.a
            r3.<init>()
            r1.f31430c = r3
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            r1.f31431d = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f31436i = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f31432e = r0
            Qj.y0 r2 = Qj.z0.a(r3)
            r1.f31437j = r2
            return
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void a(androidx.lifecycle.B r11) {
            r10 = this;
            java.util.ArrayList<androidx.lifecycle.u$b> r0 = r10.f31436i
            r1 = 1
            java.lang.String r2 = "observer"
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = "addObserver"
            r10.f(r2)
            androidx.lifecycle.u$b r2 = r10.f31431d
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r2 != r3) goto L14
            goto L16
        L14:
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
        L16:
            androidx.lifecycle.D$a r2 = new androidx.lifecycle.D$a
            java.lang.String r4 = "initialState"
            kotlin.jvm.internal.l.g(r3, r4)
            r2.<init>()
            java.util.HashMap r4 = androidx.lifecycle.G.f31441a
            boolean r4 = r11 instanceof androidx.lifecycle.A
            boolean r5 = r11 instanceof androidx.lifecycle.InterfaceC2910h
            r6 = 0
            if (r4 == 0) goto L37
            if (r5 == 0) goto L37
            androidx.lifecycle.i r4 = new androidx.lifecycle.i
            r5 = r11
            androidx.lifecycle.h r5 = (androidx.lifecycle.InterfaceC2910h) r5
            r7 = r11
            androidx.lifecycle.A r7 = (androidx.lifecycle.A) r7
            r4.<init>(r5, r7)
            goto L98
        L37:
            if (r5 == 0) goto L43
            androidx.lifecycle.i r4 = new androidx.lifecycle.i
            r5 = r11
            androidx.lifecycle.h r5 = (androidx.lifecycle.InterfaceC2910h) r5
            r7 = 0
            r4.<init>(r5, r7)
            goto L98
        L43:
            if (r4 == 0) goto L49
            r4 = r11
            androidx.lifecycle.A r4 = (androidx.lifecycle.A) r4
            goto L98
        L49:
            java.lang.Class r4 = r11.getClass()
            int r5 = androidx.lifecycle.G.b(r4)
            r7 = 2
            if (r5 != r7) goto L93
            java.util.HashMap r5 = androidx.lifecycle.G.f31442b
            java.lang.Object r4 = r5.get(r4)
            kotlin.jvm.internal.l.d(r4)
            java.util.List r4 = (java.util.List) r4
            int r5 = r4.size()
            if (r5 != r1) goto L76
            java.lang.Object r4 = r4.get(r6)
            java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4
            androidx.lifecycle.p r4 = androidx.lifecycle.G.a(r4, r11)
            androidx.lifecycle.Z r5 = new androidx.lifecycle.Z
            r5.<init>(r4)
            r4 = r5
            goto L98
        L76:
            int r5 = r4.size()
            androidx.lifecycle.p[] r7 = new androidx.lifecycle.InterfaceC2918p[r5]
            r8 = r6
        L7d:
            if (r8 >= r5) goto L8d
            java.lang.Object r9 = r4.get(r8)
            java.lang.reflect.Constructor r9 = (java.lang.reflect.Constructor) r9
            androidx.lifecycle.p r9 = androidx.lifecycle.G.a(r9, r11)
            r7[r8] = r9
            int r8 = r8 + r1
            goto L7d
        L8d:
            androidx.lifecycle.e r4 = new androidx.lifecycle.e
            r4.<init>(r7)
            goto L98
        L93:
            androidx.lifecycle.O r4 = new androidx.lifecycle.O
            r4.<init>(r11)
        L98:
            r2.f31439b = r4
            r2.f31438a = r3
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r3 = r10.f31430c
            java.lang.Object r3 = r3.e(r11, r2)
            androidx.lifecycle.D$a r3 = (androidx.lifecycle.D.a) r3
            if (r3 == 0) goto La7
            goto Lb1
        La7:
            java.lang.ref.WeakReference<androidx.lifecycle.C> r3 = r10.f31432e
            java.lang.Object r3 = r3.get()
            androidx.lifecycle.C r3 = (androidx.lifecycle.C) r3
            if (r3 != 0) goto Lb2
        Lb1:
            return
        Lb2:
            int r4 = r10.f31433f
            if (r4 != 0) goto Lba
            boolean r4 = r10.f31434g
            if (r4 == 0) goto Lbb
        Lba:
            r6 = r1
        Lbb:
            androidx.lifecycle.u$b r4 = r10.e(r11)
            int r5 = r10.f31433f
            int r5 = r5 + r1
            r10.f31433f = r5
        Lc4:
            androidx.lifecycle.u$b r5 = r2.f31438a
            int r4 = r5.compareTo(r4)
            if (r4 >= 0) goto L10e
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r4 = r10.f31430c
            java.util.HashMap<K, s.b$c<K, V>> r4 = r4.f75152e
            boolean r4 = r4.containsKey(r11)
            if (r4 == 0) goto L10e
            androidx.lifecycle.u$b r4 = r2.f31438a
            r0.add(r4)
            androidx.lifecycle.u$a$a r4 = androidx.lifecycle.AbstractC2922u.a.Companion
            androidx.lifecycle.u$b r5 = r2.f31438a
            r4.getClass()
            androidx.lifecycle.u$a r4 = androidx.lifecycle.AbstractC2922u.a.C0367a.b(r5)
            if (r4 == 0) goto Lf8
            r2.a(r3, r4)
            int r4 = r0.size()
            int r4 = r4 - r1
            r0.remove(r4)
            androidx.lifecycle.u$b r4 = r10.e(r11)
            goto Lc4
        Lf8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "no event up from "
            r11.<init>(r0)
            androidx.lifecycle.u$b r0 = r2.f31438a
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L10e:
            if (r6 != 0) goto L113
            r10.j()
        L113:
            int r11 = r10.f31433f
            int r11 = r11 + (-1)
            r10.f31433f = r11
            return
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final androidx.lifecycle.AbstractC2922u.b b() {
            r0 = this;
            androidx.lifecycle.u$b r0 = r0.f31431d
            return r0
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final Qj.l0 c() {
            r0 = this;
            Qj.y0 r0 = r0.f31437j
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void d(androidx.lifecycle.B r2) {
            r1 = this;
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "removeObserver"
            r1.f(r0)
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r1 = r1.f31430c
            r1.f(r2)
            return
    }

    public final androidx.lifecycle.AbstractC2922u.b e(androidx.lifecycle.B r4) {
            r3 = this;
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r0 = r3.f31430c
            java.util.HashMap<K, s.b$c<K, V>> r0 = r0.f75152e
            boolean r1 = r0.containsKey(r4)
            r2 = 0
            if (r1 == 0) goto L14
            java.lang.Object r4 = r0.get(r4)
            s.b$c r4 = (s.b.c) r4
            s.b$c<K, V> r4 = r4.f75160d
            goto L15
        L14:
            r4 = r2
        L15:
            if (r4 == 0) goto L1e
            V r4 = r4.f75158b
            androidx.lifecycle.D$a r4 = (androidx.lifecycle.D.a) r4
            androidx.lifecycle.u$b r4 = r4.f31438a
            goto L1f
        L1e:
            r4 = r2
        L1f:
            java.util.ArrayList<androidx.lifecycle.u$b> r0 = r3.f31436i
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2f
            r1 = 1
            java.lang.Object r0 = J3.C1330c.b(r1, r0)
            r2 = r0
            androidx.lifecycle.u$b r2 = (androidx.lifecycle.AbstractC2922u.b) r2
        L2f:
            androidx.lifecycle.u$b r3 = r3.f31431d
            java.lang.String r0 = "state1"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L3f
            int r0 = r4.compareTo(r3)
            if (r0 >= 0) goto L3f
            goto L40
        L3f:
            r4 = r3
        L40:
            if (r2 == 0) goto L49
            int r3 = r2.compareTo(r4)
            if (r3 >= 0) goto L49
            return r2
        L49:
            return r4
    }

    public final void f(java.lang.String r2) {
            r1 = this;
            boolean r1 = r1.f31429b
            if (r1 == 0) goto L23
            r.c r1 = p349r.c.h1()
            r.d r1 = r1.f74652b
            boolean r1 = r1.h1()
            if (r1 == 0) goto L11
            goto L23
        L11:
            java.lang.String r1 = "Method "
            java.lang.String r0 = " must be called on the main thread"
            java.lang.String r1 = F9.j.c(r1, r2, r0)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L23:
            return
    }

    public final void g(androidx.lifecycle.AbstractC2922u.a r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "handleLifecycleEvent"
            r1.f(r0)
            androidx.lifecycle.u$b r2 = r2.a()
            r1.h(r2)
            return
    }

    public final void h(androidx.lifecycle.AbstractC2922u.b r5) {
            r4 = this;
            androidx.lifecycle.u$b r0 = r4.f31431d
            if (r0 != r5) goto L6
            goto L9b
        L6:
            java.lang.ref.WeakReference<androidx.lifecycle.C> r0 = r4.f31432e
            java.lang.Object r0 = r0.get()
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            androidx.lifecycle.u$b r1 = r4.f31431d
            java.lang.String r2 = "current"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "next"
            kotlin.jvm.internal.l.g(r5, r2)
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r1 != r2) goto L4d
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r5 == r2) goto L23
            goto L4d
        L23:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "State must be at least '"
            r1.<init>(r2)
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r1.append(r2)
            java.lang.String r2 = "' to be moved to '"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "' in component "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L4d:
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 != r2) goto L7c
            if (r1 != r5) goto L54
            goto L7c
        L54:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "State is '"
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = "' and cannot be moved to `"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "` in component "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L7c:
            r4.f31431d = r5
            boolean r5 = r4.f31434g
            r0 = 1
            if (r5 != 0) goto L9c
            int r5 = r4.f31433f
            if (r5 == 0) goto L88
            goto L9c
        L88:
            r4.f31434g = r0
            r4.j()
            r5 = 0
            r4.f31434g = r5
            androidx.lifecycle.u$b r5 = r4.f31431d
            if (r5 != r2) goto L9b
            s.a r5 = new s.a
            r5.<init>()
            r4.f31430c = r5
        L9b:
            return
        L9c:
            r4.f31435h = r0
            return
    }

    public final void i(androidx.lifecycle.AbstractC2922u.b r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "setCurrentState"
            r1.f(r0)
            r1.h(r2)
            return
    }

    public final void j() {
            r7 = this;
            java.lang.ref.WeakReference<androidx.lifecycle.C> r0 = r7.f31432e
            java.lang.Object r0 = r0.get()
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            if (r0 == 0) goto L16b
        La:
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r1 = r7.f31430c
            int r2 = r1.f75156d
            r3 = 0
            if (r2 != 0) goto L12
            goto L30
        L12:
            s.b$c<K, V> r1 = r1.f75153a
            kotlin.jvm.internal.l.d(r1)
            V r1 = r1.f75158b
            androidx.lifecycle.D$a r1 = (androidx.lifecycle.D.a) r1
            androidx.lifecycle.u$b r1 = r1.f31438a
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r2 = r7.f31430c
            s.b$c<K, V> r2 = r2.f75154b
            kotlin.jvm.internal.l.d(r2)
            V r2 = r2.f75158b
            androidx.lifecycle.D$a r2 = (androidx.lifecycle.D.a) r2
            androidx.lifecycle.u$b r2 = r2.f31438a
            if (r1 != r2) goto L3a
            androidx.lifecycle.u$b r1 = r7.f31431d
            if (r1 != r2) goto L3a
        L30:
            r7.f31435h = r3
            androidx.lifecycle.u$b r0 = r7.f31431d
            Qj.y0 r7 = r7.f31437j
            r7.setValue(r0)
            return
        L3a:
            r7.f31435h = r3
            androidx.lifecycle.u$b r1 = r7.f31431d
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r2 = r7.f31430c
            s.b$c<K, V> r2 = r2.f75153a
            kotlin.jvm.internal.l.d(r2)
            V r2 = r2.f75158b
            androidx.lifecycle.D$a r2 = (androidx.lifecycle.D.a) r2
            androidx.lifecycle.u$b r2 = r2.f31438a
            int r1 = r1.compareTo(r2)
            if (r1 >= 0) goto Ld5
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r1 = r7.f31430c
            s.b$b r2 = new s.b$b
            s.b$c<K, V> r3 = r1.f75154b
            s.b$c<K, V> r4 = r1.f75153a
            r2.<init>(r3, r4)
            java.util.WeakHashMap<s.b$f<K, V>, java.lang.Boolean> r1 = r1.f75155c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r2, r3)
        L63:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto Ld5
            boolean r1 = r7.f31435h
            if (r1 != 0) goto Ld5
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r3 = r1.getKey()
            androidx.lifecycle.B r3 = (androidx.lifecycle.B) r3
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.D$a r1 = (androidx.lifecycle.D.a) r1
        L82:
            androidx.lifecycle.u$b r4 = r1.f31438a
            androidx.lifecycle.u$b r5 = r7.f31431d
            int r4 = r4.compareTo(r5)
            if (r4 <= 0) goto L63
            boolean r4 = r7.f31435h
            if (r4 != 0) goto L63
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r4 = r7.f31430c
            java.util.HashMap<K, s.b$c<K, V>> r4 = r4.f75152e
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L63
            androidx.lifecycle.u$a$a r4 = androidx.lifecycle.AbstractC2922u.a.Companion
            androidx.lifecycle.u$b r5 = r1.f31438a
            r4.getClass()
            androidx.lifecycle.u$a r4 = androidx.lifecycle.AbstractC2922u.a.C0367a.a(r5)
            if (r4 == 0) goto Lbf
            androidx.lifecycle.u$b r5 = r4.a()
            java.util.ArrayList<androidx.lifecycle.u$b> r6 = r7.f31436i
            r6.add(r5)
            r1.a(r0, r4)
            java.util.ArrayList<androidx.lifecycle.u$b> r4 = r7.f31436i
            int r5 = r4.size()
            int r5 = r5 + (-1)
            r4.remove(r5)
            goto L82
        Lbf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "no event down from "
            r0.<init>(r2)
            androidx.lifecycle.u$b r1 = r1.f31438a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        Ld5:
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r1 = r7.f31430c
            s.b$c<K, V> r1 = r1.f75154b
            boolean r2 = r7.f31435h
            if (r2 != 0) goto La
            if (r1 == 0) goto La
            androidx.lifecycle.u$b r2 = r7.f31431d
            V r1 = r1.f75158b
            androidx.lifecycle.D$a r1 = (androidx.lifecycle.D.a) r1
            androidx.lifecycle.u$b r1 = r1.f31438a
            int r1 = r2.compareTo(r1)
            if (r1 <= 0) goto La
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r1 = r7.f31430c
            r1.getClass()
            s.b$d r2 = new s.b$d
            r2.<init>(r1)
            java.util.WeakHashMap<s.b$f<K, V>, java.lang.Boolean> r1 = r1.f75155c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r2, r3)
        Lfe:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto La
            boolean r1 = r7.f31435h
            if (r1 != 0) goto La
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            androidx.lifecycle.B r3 = (androidx.lifecycle.B) r3
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.D$a r1 = (androidx.lifecycle.D.a) r1
        L11a:
            androidx.lifecycle.u$b r4 = r1.f31438a
            androidx.lifecycle.u$b r5 = r7.f31431d
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto Lfe
            boolean r4 = r7.f31435h
            if (r4 != 0) goto Lfe
            s.a<androidx.lifecycle.B, androidx.lifecycle.D$a> r4 = r7.f31430c
            java.util.HashMap<K, s.b$c<K, V>> r4 = r4.f75152e
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto Lfe
            androidx.lifecycle.u$b r4 = r1.f31438a
            java.util.ArrayList<androidx.lifecycle.u$b> r5 = r7.f31436i
            r5.add(r4)
            androidx.lifecycle.u$a$a r4 = androidx.lifecycle.AbstractC2922u.a.Companion
            androidx.lifecycle.u$b r5 = r1.f31438a
            r4.getClass()
            androidx.lifecycle.u$a r4 = androidx.lifecycle.AbstractC2922u.a.C0367a.b(r5)
            if (r4 == 0) goto L155
            r1.a(r0, r4)
            java.util.ArrayList<androidx.lifecycle.u$b> r4 = r7.f31436i
            int r5 = r4.size()
            int r5 = r5 + (-1)
            r4.remove(r5)
            goto L11a
        L155:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "no event up from "
            r0.<init>(r2)
            androidx.lifecycle.u$b r1 = r1.f31438a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L16b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."
            r7.<init>(r0)
            throw r7
    }
}
