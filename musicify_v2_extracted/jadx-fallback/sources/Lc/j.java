package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f11681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f11682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f11683f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f11684g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f11685h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.j.c f11686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.e<Lc.j.b, android.graphics.Bitmap> f11687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f11688c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11689a = null;

        static {
                android.graphics.Bitmap$Config[] r0 = android.graphics.Bitmap.Config.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Lc.j.a.f11689a = r0
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Lc.j.a.f11689a     // Catch: java.lang.NoSuchFieldError -> L1d
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = Lc.j.a.f11689a     // Catch: java.lang.NoSuchFieldError -> L28
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_4444     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = Lc.j.a.f11689a     // Catch: java.lang.NoSuchFieldError -> L33
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Lc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.j.c f11690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.graphics.Bitmap.Config f11692c;

        public b(Lc.j.c r1) {
                r0 = this;
                r0.<init>()
                r0.f11690a = r1
                return
        }

        @Override // Lc.i
        public final void a() {
                r1 = this;
                Lc.j$c r0 = r1.f11690a
                r0.A(r1)
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof Lc.j.b
                r1 = 0
                if (r0 == 0) goto L19
                Lc.j$b r4 = (Lc.j.b) r4
                int r0 = r3.f11691b
                int r2 = r4.f11691b
                if (r0 != r2) goto L19
                android.graphics.Bitmap$Config r3 = r3.f11692c
                android.graphics.Bitmap$Config r4 = r4.f11692c
                boolean r3 = p103ed.l.b(r3, r4)
                if (r3 == 0) goto L19
                r3 = 1
                return r3
            L19:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f11691b
                int r0 = r0 * 31
                android.graphics.Bitmap$Config r1 = r1.f11692c
                if (r1 == 0) goto Ld
                int r1 = r1.hashCode()
                goto Le
            Ld:
                r1 = 0
            Le:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                int r0 = r1.f11691b
                android.graphics.Bitmap$Config r1 = r1.f11692c
                java.lang.String r1 = Lc.j.c(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends I.Q0 {
        public final Lc.i C() {
                r1 = this;
                Lc.j$b r0 = new Lc.j$b
                r0.<init>(r1)
                return r0
        }
    }

    static {
            r0 = 2
            android.graphics.Bitmap$Config[] r0 = new android.graphics.Bitmap.Config[r0]
            r1 = 0
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            r0[r1] = r2
            r1 = 0
            r2 = 1
            r0[r2] = r1
            r1 = 3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            android.graphics.Bitmap$Config[] r0 = (android.graphics.Bitmap.Config[]) r0
            int r1 = r0.length
            int r1 = r1 - r2
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGBA_F16
            r0[r1] = r2
            Lc.j.f11681d = r0
            Lc.j.f11682e = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            android.graphics.Bitmap$Config[] r0 = new android.graphics.Bitmap.Config[]{r0}
            Lc.j.f11683f = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_4444
            android.graphics.Bitmap$Config[] r0 = new android.graphics.Bitmap.Config[]{r0}
            Lc.j.f11684g = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ALPHA_8
            android.graphics.Bitmap$Config[] r0 = new android.graphics.Bitmap.Config[]{r0}
            Lc.j.f11685h = r0
            return
    }

    public j() {
            r2 = this;
            r2.<init>()
            Lc.j$c r0 = new Lc.j$c
            r1 = 1
            r0.<init>(r1)
            r2.f11686a = r0
            Lc.e r0 = new Lc.e
            r0.<init>()
            r2.f11687b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f11688c = r0
            return
    }

    public static java.lang.String c(int r2, android.graphics.Bitmap.Config r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "]("
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final void a(java.lang.Integer r4, android.graphics.Bitmap r5) {
            r3 = this;
            android.graphics.Bitmap$Config r0 = r5.getConfig()
            java.util.NavigableMap r0 = r3.d(r0)
            java.lang.Object r1 = r0.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L28
            int r3 = r1.intValue()
            r5 = 1
            if (r3 != r5) goto L1b
            r0.remove(r4)
            return
        L1b:
            int r3 = r1.intValue()
            int r3 = r3 - r5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.put(r4, r3)
            return
        L28:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Tried to decrement empty size, size: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ", removed: "
            r1.append(r4)
            int r4 = p103ed.l.c(r5)
            android.graphics.Bitmap$Config r5 = r5.getConfig()
            java.lang.String r4 = c(r4, r5)
            r1.append(r4)
            java.lang.String r4 = ", this: "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final android.graphics.Bitmap b(int r11, int r12, android.graphics.Bitmap.Config r13) {
            r10 = this;
            int r0 = r11 * r12
            int r1 = p103ed.l.d(r13)
            int r1 = r1 * r0
            Lc.j$c r0 = r10.f11686a
            java.lang.Object r2 = r0.f6668a
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            java.lang.Object r2 = r2.poll()
            Lc.i r2 = (Lc.i) r2
            if (r2 != 0) goto L19
            Lc.i r2 = r0.C()
        L19:
            Lc.j$b r2 = (Lc.j.b) r2
            r2.f11691b = r1
            r2.f11692c = r13
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGBA_F16
            boolean r3 = r3.equals(r13)
            if (r3 == 0) goto L2a
            android.graphics.Bitmap$Config[] r3 = Lc.j.f11682e
            goto L4e
        L2a:
            int[] r3 = Lc.j.a.f11689a
            int r4 = r13.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L4c
            r4 = 2
            if (r3 == r4) goto L49
            r4 = 3
            if (r3 == r4) goto L46
            r4 = 4
            if (r3 == r4) goto L43
            android.graphics.Bitmap$Config[] r3 = new android.graphics.Bitmap.Config[]{r13}
            goto L4e
        L43:
            android.graphics.Bitmap$Config[] r3 = Lc.j.f11685h
            goto L4e
        L46:
            android.graphics.Bitmap$Config[] r3 = Lc.j.f11684g
            goto L4e
        L49:
            android.graphics.Bitmap$Config[] r3 = Lc.j.f11683f
            goto L4e
        L4c:
            android.graphics.Bitmap$Config[] r3 = Lc.j.f11681d
        L4e:
            int r4 = r3.length
            r5 = 0
        L50:
            if (r5 >= r4) goto L9e
            r6 = r3[r5]
            java.util.NavigableMap r7 = r10.d(r6)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            java.lang.Object r7 = r7.ceilingKey(r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L9b
            int r8 = r7.intValue()
            int r9 = r1 * 8
            if (r8 > r9) goto L9b
            int r3 = r7.intValue()
            if (r3 != r1) goto L7d
            if (r6 != 0) goto L77
            if (r13 == 0) goto L9e
            goto L7d
        L77:
            boolean r1 = r6.equals(r13)
            if (r1 != 0) goto L9e
        L7d:
            r0.A(r2)
            int r1 = r7.intValue()
            java.lang.Object r2 = r0.f6668a
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            java.lang.Object r2 = r2.poll()
            Lc.i r2 = (Lc.i) r2
            if (r2 != 0) goto L94
            Lc.i r2 = r0.C()
        L94:
            Lc.j$b r2 = (Lc.j.b) r2
            r2.f11691b = r1
            r2.f11692c = r6
            goto L9e
        L9b:
            int r5 = r5 + 1
            goto L50
        L9e:
            Lc.e<Lc.j$b, android.graphics.Bitmap> r0 = r10.f11687b
            java.lang.Object r0 = r0.a(r2)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto Lb4
            int r1 = r2.f11691b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.a(r1, r0)
            r0.reconfigure(r11, r12, r13)
        Lb4:
            return r0
    }

    public final java.util.NavigableMap<java.lang.Integer, java.lang.Integer> d(android.graphics.Bitmap.Config r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f11688c
            java.lang.Object r0 = r1.get(r2)
            java.util.NavigableMap r0 = (java.util.NavigableMap) r0
            if (r0 != 0) goto L12
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.put(r2, r0)
        L12:
            return r0
    }

    public final void e(android.graphics.Bitmap r5) {
            r4 = this;
            int r0 = p103ed.l.c(r5)
            android.graphics.Bitmap$Config r1 = r5.getConfig()
            Lc.j$c r2 = r4.f11686a
            java.lang.Object r3 = r2.f6668a
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            java.lang.Object r3 = r3.poll()
            Lc.i r3 = (Lc.i) r3
            if (r3 != 0) goto L1a
            Lc.i r3 = r2.C()
        L1a:
            Lc.j$b r3 = (Lc.j.b) r3
            r3.f11691b = r0
            r3.f11692c = r1
            Lc.e<Lc.j$b, android.graphics.Bitmap> r0 = r4.f11687b
            r0.b(r3, r5)
            android.graphics.Bitmap$Config r5 = r5.getConfig()
            java.util.NavigableMap r4 = r4.d(r5)
            int r5 = r3.f11691b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r4.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r0 = r3.f11691b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 1
            if (r5 != 0) goto L43
            goto L48
        L43:
            int r5 = r5.intValue()
            int r1 = r1 + r5
        L48:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.put(r0, r5)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "SizeConfigStrategy{groupedMap="
            java.lang.StringBuilder r0 = G3.f.c(r0)
            Lc.e<Lc.j$b, android.graphics.Bitmap> r1 = r4.f11687b
            r0.append(r1)
            java.lang.String r1 = ", sortedSizes=("
            r0.append(r1)
            java.util.HashMap r4 = r4.f11688c
            java.util.Set r1 = r4.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            r0.append(r3)
            r3 = 91
            r0.append(r3)
            java.lang.Object r2 = r2.getValue()
            r0.append(r2)
            java.lang.String r2 = "], "
            r0.append(r2)
            goto L1a
        L3f:
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L54
            int r4 = r0.length()
            int r4 = r4 + (-2)
            int r1 = r0.length()
            java.lang.String r2 = ""
            r0.replace(r4, r1, r2)
        L54:
            java.lang.String r4 = ")}"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
