package p507z1;

/* JADX INFO: renamed from: z1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7015c implements java.lang.CharSequence {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f86345e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<? extends p507z1.C7015c.a>> f86346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f86347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f86348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f86349d;

    /* JADX INFO: renamed from: z1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: z1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.lang.Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.StringBuilder f86350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f86351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f86352c;

        /* JADX INFO: renamed from: z1.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final T f86353a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f86354b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f86355c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f86356d;

            public a(T r1, int r2, int r3, java.lang.String r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f86353a = r1
                    r0.f86354b = r2
                    r0.f86355c = r3
                    r0.f86356d = r4
                    return
            }

            public /* synthetic */ a(p507z1.C7015c.a r2, int r3, int r4, int r5) {
                    r1 = this;
                    r0 = r5 & 4
                    if (r0 == 0) goto L6
                    r4 = -2147483648(0xffffffff80000000, float:-0.0)
                L6:
                    r5 = r5 & 8
                    if (r5 == 0) goto Ld
                    java.lang.String r5 = ""
                    goto Lf
                Ld:
                    java.lang.String r5 = "androidx.compose.foundation.text.inlineContent"
                Lf:
                    r1.<init>(r2, r3, r4, r5)
                    return
            }

            public final p507z1.C7015c.d<T> a(int r4) {
                    r3 = this;
                    int r0 = r3.f86355c
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    if (r0 != r1) goto L7
                    goto L8
                L7:
                    r4 = r0
                L8:
                    if (r4 == r1) goto Lc
                    r0 = 1
                    goto Ld
                Lc:
                    r0 = 0
                Ld:
                    if (r0 != 0) goto L14
                    java.lang.String r0 = "Item.end should be set first"
                    F1.a.c(r0)
                L14:
                    z1.c$d r0 = new z1.c$d
                    int r1 = r3.f86354b
                    java.lang.String r2 = r3.f86356d
                    T r3 = r3.f86353a
                    r0.<init>(r3, r1, r4, r2)
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof p507z1.C7015c.b.a
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    z1.c$b$a r5 = (p507z1.C7015c.b.a) r5
                    T r1 = r5.f86353a
                    T r3 = r4.f86353a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    int r1 = r4.f86354b
                    int r3 = r5.f86354b
                    if (r1 == r3) goto L1e
                    return r2
                L1e:
                    int r1 = r4.f86355c
                    int r3 = r5.f86355c
                    if (r1 == r3) goto L25
                    return r2
                L25:
                    java.lang.String r4 = r4.f86356d
                    java.lang.String r5 = r5.f86356d
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L30
                    return r2
                L30:
                    return r0
            }

            public final int hashCode() {
                    r3 = this;
                    T r0 = r3.f86353a
                    if (r0 != 0) goto L6
                    r0 = 0
                    goto La
                L6:
                    int r0 = r0.hashCode()
                La:
                    r1 = 31
                    int r0 = r0 * r1
                    int r2 = r3.f86354b
                    int r0 = I.W.a(r2, r0, r1)
                    int r2 = r3.f86355c
                    int r0 = I.W.a(r2, r0, r1)
                    java.lang.String r3 = r3.f86356d
                    int r3 = r3.hashCode()
                    int r3 = r3 + r0
                    return r3
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "MutableRange(item="
                    r0.<init>(r1)
                    T r1 = r2.f86353a
                    r0.append(r1)
                    java.lang.String r1 = ", start="
                    r0.append(r1)
                    int r1 = r2.f86354b
                    r0.append(r1)
                    java.lang.String r1 = ", end="
                    r0.append(r1)
                    int r1 = r2.f86355c
                    r0.append(r1)
                    java.lang.String r1 = ", tag="
                    r0.append(r1)
                    java.lang.String r2 = r2.f86356d
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        public /* synthetic */ b() {
                r1 = this;
                r0 = 16
                r1.<init>(r0)
                return
        }

        public b(int r2) {
                r1 = this;
                r1.<init>()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r2)
                r1.f86350a = r0
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.f86351b = r2
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.f86352c = r2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                return
        }

        public b(p507z1.C7015c r1) {
                r0 = this;
                r0.<init>()
                r0.d(r1)
                return
        }

        public final void a(p507z1.L r3, int r4, int r5) {
                r2 = this;
                java.util.ArrayList r2 = r2.f86352c
                z1.c$b$a r0 = new z1.c$b$a
                r1 = 8
                r0.<init>(r3, r4, r5, r1)
                r2.add(r0)
                return
        }

        @Override // java.lang.Appendable
        public final java.lang.Appendable append(char r2) {
                r1 = this;
                java.lang.StringBuilder r0 = r1.f86350a
                r0.append(r2)
                return r1
        }

        @Override // java.lang.Appendable
        public final /* bridge */ /* synthetic */ java.lang.Appendable append(java.lang.CharSequence r1) {
                r0 = this;
                r0.b(r1)
                return r0
        }

        @Override // java.lang.Appendable
        public final java.lang.Appendable append(java.lang.CharSequence r8, int r9, int r10) {
                r7 = this;
                boolean r0 = r8 instanceof p507z1.C7015c
                java.lang.StringBuilder r1 = r7.f86350a
                if (r0 == 0) goto L40
                z1.c r8 = (p507z1.C7015c) r8
                int r0 = r1.length()
                java.lang.String r2 = r8.f86347b
                r1.append(r2, r9, r10)
                r1 = 0
                java.util.List r8 = p507z1.C7017e.a(r8, r9, r10, r1)
                if (r8 == 0) goto L3f
                r9 = r8
                java.util.Collection r9 = (java.util.Collection) r9
                int r9 = r9.size()
                r10 = 0
            L20:
                if (r10 >= r9) goto L3f
                java.lang.Object r1 = r8.get(r10)
                z1.c$d r1 = (p507z1.C7015c.d) r1
                java.util.ArrayList r2 = r7.f86352c
                z1.c$b$a r3 = new z1.c$b$a
                T r4 = r1.f86357a
                int r5 = r1.f86358b
                int r5 = r5 + r0
                int r6 = r1.f86359c
                int r6 = r6 + r0
                java.lang.String r1 = r1.f86360d
                r3.<init>(r4, r5, r6, r1)
                r2.add(r3)
                int r10 = r10 + 1
                goto L20
            L3f:
                return r7
            L40:
                r1.append(r8, r9, r10)
                return r7
        }

        public final void b(java.lang.CharSequence r2) {
                r1 = this;
                boolean r0 = r2 instanceof p507z1.C7015c
                if (r0 == 0) goto La
                z1.c r2 = (p507z1.C7015c) r2
                r1.d(r2)
                return
            La:
                java.lang.StringBuilder r1 = r1.f86350a
                r1.append(r2)
                return
        }

        public final void c(java.lang.String r1) {
                r0 = this;
                java.lang.StringBuilder r0 = r0.f86350a
                r0.append(r1)
                return
        }

        public final void d(p507z1.C7015c r10) {
                r9 = this;
                java.lang.StringBuilder r0 = r9.f86350a
                int r1 = r0.length()
                java.lang.String r2 = r10.f86347b
                r0.append(r2)
                java.util.List<z1.c$d<? extends z1.c$a>> r10 = r10.f86346a
                if (r10 == 0) goto L36
                r0 = r10
                java.util.Collection r0 = (java.util.Collection) r0
                int r0 = r0.size()
                r2 = 0
            L17:
                if (r2 >= r0) goto L36
                java.lang.Object r3 = r10.get(r2)
                z1.c$d r3 = (p507z1.C7015c.d) r3
                java.util.ArrayList r4 = r9.f86352c
                z1.c$b$a r5 = new z1.c$b$a
                T r6 = r3.f86357a
                int r7 = r3.f86358b
                int r7 = r7 + r1
                int r8 = r3.f86359c
                int r8 = r8 + r1
                java.lang.String r3 = r3.f86360d
                r5.<init>(r6, r7, r8, r3)
                r4.add(r5)
                int r2 = r2 + 1
                goto L17
            L36:
                return
        }

        public final void e() {
                r2 = this;
                java.util.ArrayList r0 = r2.f86351b
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto Ld
                java.lang.String r1 = "Nothing to pop."
                F1.a.c(r1)
            Ld:
                int r1 = r0.size()
                int r1 = r1 + (-1)
                java.lang.Object r0 = r0.remove(r1)
                z1.c$b$a r0 = (p507z1.C7015c.b.a) r0
                java.lang.StringBuilder r2 = r2.f86350a
                int r2 = r2.length()
                r0.f86355c = r2
                return
        }

        public final void f(int r4) {
                r3 = this;
                java.util.ArrayList r0 = r3.f86351b
                int r1 = r0.size()
                if (r4 >= r1) goto L9
                goto L24
            L9:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r4)
                java.lang.String r2 = " should be less than "
                r1.append(r2)
                int r2 = r0.size()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                F1.a.c(r1)
            L24:
                int r1 = r0.size()
                int r1 = r1 + (-1)
                if (r1 < r4) goto L30
                r3.e()
                goto L24
            L30:
                return
        }

        public final int g(p507z1.AbstractC7027o r5) {
                r4 = this;
                z1.c$b$a r0 = new z1.c$b$a
                java.lang.StringBuilder r1 = r4.f86350a
                int r1 = r1.length()
                r2 = 12
                r3 = 0
                r0.<init>(r5, r1, r3, r2)
                java.util.ArrayList r5 = r4.f86351b
                r5.add(r0)
                java.util.ArrayList r4 = r4.f86352c
                r4.add(r0)
                int r4 = r5.size()
                int r4 = r4 + (-1)
                return r4
        }

        public final int h(p507z1.L r5) {
                r4 = this;
                z1.c$b$a r0 = new z1.c$b$a
                java.lang.StringBuilder r1 = r4.f86350a
                int r1 = r1.length()
                r2 = 12
                r3 = 0
                r0.<init>(r5, r1, r3, r2)
                java.util.ArrayList r5 = r4.f86351b
                r5.add(r0)
                java.util.ArrayList r4 = r4.f86352c
                r4.add(r0)
                int r4 = r5.size()
                int r4 = r4 + (-1)
                return r4
        }

        public final p507z1.C7015c i() {
                r7 = this;
                java.lang.StringBuilder r0 = r7.f86350a
                java.lang.String r1 = r0.toString()
                java.util.ArrayList r7 = r7.f86352c
                java.util.ArrayList r2 = new java.util.ArrayList
                int r3 = r7.size()
                r2.<init>(r3)
                int r3 = r7.size()
                r4 = 0
            L16:
                if (r4 >= r3) goto L2c
                java.lang.Object r5 = r7.get(r4)
                z1.c$b$a r5 = (p507z1.C7015c.b.a) r5
                int r6 = r0.length()
                z1.c$d r5 = r5.a(r6)
                r2.add(r5)
                int r4 = r4 + 1
                goto L16
            L2c:
                z1.c r7 = new z1.c
                r7.<init>(r1, r2)
                return r7
        }
    }

    /* JADX INFO: renamed from: z1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0913c {
    }

    /* JADX INFO: renamed from: z1.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f86357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f86359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f86360d;

        public d(int r2, int r3, java.lang.Object r4) {
                r1 = this;
                java.lang.String r0 = ""
                r1.<init>(r4, r2, r3, r0)
                return
        }

        public d(T r1, int r2, int r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f86357a = r1
                r0.f86358b = r2
                r0.f86359c = r3
                r0.f86360d = r4
                if (r2 > r3) goto Lf
                r0 = 1
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 != 0) goto L17
                java.lang.String r0 = "Reversed range is not supported"
                F1.a.a(r0)
            L17:
                return
        }

        public static p507z1.C7015c.d a(p507z1.C7015c.d r1, p507z1.C7015c.a r2, int r3, int r4, int r5) {
                r0 = r5 & 1
                if (r0 == 0) goto L6
                T r2 = r1.f86357a
            L6:
                r0 = r5 & 2
                if (r0 == 0) goto Lc
                int r3 = r1.f86358b
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                int r4 = r1.f86359c
            L12:
                java.lang.String r5 = r1.f86360d
                r1.getClass()
                z1.c$d r1 = new z1.c$d
                r1.<init>(r2, r3, r4, r5)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p507z1.C7015c.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                z1.c$d r5 = (p507z1.C7015c.d) r5
                T r1 = r5.f86357a
                T r3 = r4.f86357a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f86358b
                int r3 = r5.f86358b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                int r1 = r4.f86359c
                int r3 = r5.f86359c
                if (r1 == r3) goto L25
                return r2
            L25:
                java.lang.String r4 = r4.f86360d
                java.lang.String r5 = r5.f86360d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L30
                return r2
            L30:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                T r0 = r3.f86357a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f86358b
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r3.f86359c
                int r0 = I.W.a(r2, r0, r1)
                java.lang.String r3 = r3.f86360d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Range(item="
                r0.<init>(r1)
                T r1 = r2.f86357a
                r0.append(r1)
                java.lang.String r1 = ", start="
                r0.append(r1)
                int r1 = r2.f86358b
                r0.append(r1)
                java.lang.String r1 = ", end="
                r0.append(r1)
                int r1 = r2.f86359c
                r0.append(r1)
                java.lang.String r1 = ", tag="
                r0.append(r1)
                java.lang.String r2 = r2.f86360d
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: z1.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                z1.c$d r1 = (p507z1.C7015c.d) r1
                int r0 = r1.f86358b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                z1.c$d r2 = (p507z1.C7015c.d) r2
                int r1 = r2.f86358b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    static {
            L0.u r0 = p507z1.H.f86247a
            return
    }

    public C7015c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public /* synthetic */ C7015c(java.lang.String r2) {
            r1 = this;
            bi.x r0 = p042bi.x.f36258a
            r1.<init>(r2, r0)
            return
    }

    public C7015c(java.lang.String r2, java.util.List<? extends p507z1.C7015c.d<? extends p507z1.C7015c.a>> r3) {
            r1 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L9
            r3 = 0
        L9:
            java.util.List r3 = (java.util.List) r3
            r1.<init>(r3, r2)
            return
    }

    public C7015c(java.util.List<? extends p507z1.C7015c.d<? extends p507z1.C7015c.a>> r9, java.lang.String r10) {
            r8 = this;
            r0 = 1
            r8.<init>()
            r8.f86346a = r9
            r8.f86347b = r10
            r10 = 0
            if (r9 == 0) goto L3e
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r10
            r4 = r3
        L15:
            if (r2 >= r1) goto L40
            java.lang.Object r5 = r9.get(r2)
            z1.c$d r5 = (p507z1.C7015c.d) r5
            T r6 = r5.f86357a
            boolean r7 = r6 instanceof p507z1.L
            if (r7 == 0) goto L2e
            if (r3 != 0) goto L2a
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L2a:
            r3.add(r5)
            goto L3c
        L2e:
            boolean r6 = r6 instanceof p507z1.C7036y
            if (r6 == 0) goto L3c
            if (r4 != 0) goto L39
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L39:
            r4.add(r5)
        L3c:
            int r2 = r2 + r0
            goto L15
        L3e:
            r3 = r10
            r4 = r3
        L40:
            r8.f86348c = r3
            r8.f86349d = r4
            if (r4 == 0) goto L4f
            z1.c$e r8 = new z1.c$e
            r8.<init>()
            java.util.List r10 = p042bi.v.E0(r4, r8)
        L4f:
            r8 = r10
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto Lb2
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L5b
            goto Lb2
        L5b:
            java.lang.Object r8 = p042bi.v.b0(r10)
            z1.c$d r8 = (p507z1.C7015c.d) r8
            int r8 = r8.f86359c
            F.A r9 = F.C1102j.f3638a
            F.A r9 = new F.A
            r9.<init>(r0)
            r9.e(r8)
            int r8 = r10.size()
            r1 = r0
        L72:
            if (r1 >= r8) goto Lb2
            java.lang.Object r2 = r10.get(r1)
            z1.c$d r2 = (p507z1.C7015c.d) r2
        L7a:
            int r3 = r9.f3637b
            if (r3 == 0) goto Lab
            int r3 = r9.c()
            int r4 = r2.f86358b
            if (r4 < r3) goto L8d
            int r3 = r9.f3637b
            int r3 = r3 - r0
            r9.h(r3)
            goto L7a
        L8d:
            int r4 = r2.f86359c
            if (r4 > r3) goto L92
            goto Lab
        L92:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Paragraph overlap not allowed, end "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = " should be less than or equal to "
            r5.append(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            F1.a.a(r3)
        Lab:
            int r2 = r2.f86359c
            r9.e(r2)
            int r1 = r1 + r0
            goto L72
        Lb2:
            return
    }

    public final p507z1.C7015c a(p308oi.l<? super p507z1.C7015c.d<? extends p507z1.C7015c.a>, ? extends java.util.List<? extends p507z1.C7015c.d<? extends p507z1.C7015c.a>>> r15) {
            r14 = this;
            z1.c$b r0 = new z1.c$b
            r0.<init>(r14)
            java.util.ArrayList r14 = r0.f86352c
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r14.size()
            r1.<init>(r2)
            int r2 = r14.size()
            r3 = 0
            r4 = r3
        L16:
            if (r4 >= r2) goto L5c
            java.lang.Object r5 = r14.get(r4)
            z1.c$b$a r5 = (p507z1.C7015c.b.a) r5
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            z1.c$d r5 = r5.a(r6)
            java.lang.Object r5 = r15.invoke(r5)
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r5.size()
            r6.<init>(r7)
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = r3
        L3b:
            if (r8 >= r7) goto L56
            java.lang.Object r9 = r5.get(r8)
            z1.c$d r9 = (p507z1.C7015c.d) r9
            z1.c$b$a r10 = new z1.c$b$a
            T r11 = r9.f86357a
            int r12 = r9.f86358b
            int r13 = r9.f86359c
            java.lang.String r9 = r9.f86360d
            r10.<init>(r11, r12, r13, r9)
            r6.add(r10)
            int r8 = r8 + 1
            goto L3b
        L56:
            p042bi.s.D(r6, r1)
            int r4 = r4 + 1
            goto L16
        L5c:
            r14.clear()
            r14.addAll(r1)
            z1.c r14 = r0.i()
            return r14
    }

    public final java.util.List b(int r8) {
            r7 = this;
            java.util.List<z1.c$d<? extends z1.c$a>> r7 = r7.f86346a
            if (r7 == 0) goto L36
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r7.size()
            r0.<init>(r1)
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r1) goto L35
            java.lang.Object r4 = r7.get(r3)
            r5 = r4
            z1.c$d r5 = (p507z1.C7015c.d) r5
            T r6 = r5.f86357a
            boolean r6 = r6 instanceof p507z1.AbstractC7027o
            if (r6 == 0) goto L32
            int r6 = r5.f86358b
            int r5 = r5.f86359c
            boolean r5 = p507z1.C7017e.b(r2, r8, r6, r5)
            if (r5 == 0) goto L32
            r0.add(r4)
        L32:
            int r3 = r3 + 1
            goto L16
        L35:
            return r0
        L36:
            bi.x r7 = p042bi.x.f36258a
            return r7
    }

    public final p507z1.C7015c c(p308oi.l<? super p507z1.C7015c.d<? extends p507z1.C7015c.a>, ? extends p507z1.C7015c.d<? extends p507z1.C7015c.a>> r9) {
            r8 = this;
            z1.c$b r0 = new z1.c$b
            r0.<init>(r8)
            java.util.ArrayList r8 = r0.f86352c
            int r1 = r8.size()
            r2 = 0
        Lc:
            if (r2 >= r1) goto L33
            java.lang.Object r3 = r8.get(r2)
            z1.c$b$a r3 = (p507z1.C7015c.b.a) r3
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            z1.c$d r3 = r3.a(r4)
            java.lang.Object r3 = r9.invoke(r3)
            z1.c$d r3 = (p507z1.C7015c.d) r3
            z1.c$b$a r4 = new z1.c$b$a
            T r5 = r3.f86357a
            int r6 = r3.f86358b
            int r7 = r3.f86359c
            java.lang.String r3 = r3.f86360d
            r4.<init>(r5, r6, r7, r3)
            r8.set(r2, r4)
            int r2 = r2 + 1
            goto Lc
        L33:
            z1.c r8 = r0.i()
            return r8
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r1) {
            r0 = this;
            java.lang.String r0 = r0.f86347b
            char r0 = r0.charAt(r1)
            return r0
    }

    public final p507z1.C7015c d(int r11, int r12) {
            r10 = this;
            r0 = 1
            r1 = 0
            if (r11 > r12) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            r3 = 41
            java.lang.String r4 = "start ("
            if (r2 != 0) goto L27
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            r2.append(r11)
            java.lang.String r5 = ") should be less or equal to end ("
            r2.append(r5)
            r2.append(r12)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            F1.a.a(r2)
        L27:
            java.lang.String r2 = r10.f86347b
            if (r11 != 0) goto L32
            int r5 = r2.length()
            if (r12 != r5) goto L32
            return r10
        L32:
            java.lang.String r2 = r2.substring(r11, r12)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r5)
            z1.c r5 = p507z1.C7017e.f86361a
            if (r11 > r12) goto L40
            goto L5a
        L40:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r11)
            java.lang.String r4 = ") should be less than or equal to end ("
            r5.append(r4)
            r5.append(r12)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            F1.a.a(r3)
        L5a:
            java.util.List<z1.c$d<? extends z1.c$a>> r10 = r10.f86346a
            if (r10 != 0) goto L5f
            goto La1
        L5f:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r10.size()
            r3.<init>(r4)
            r4 = r10
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
        L6f:
            if (r1 >= r4) goto L9b
            java.lang.Object r5 = r10.get(r1)
            z1.c$d r5 = (p507z1.C7015c.d) r5
            int r6 = r5.f86358b
            int r7 = r5.f86359c
            boolean r6 = p507z1.C7017e.b(r11, r12, r6, r7)
            if (r6 == 0) goto L99
            z1.c$d r6 = new z1.c$d
            int r8 = r5.f86358b
            int r8 = java.lang.Math.max(r11, r8)
            int r8 = r8 - r11
            int r7 = java.lang.Math.min(r12, r7)
            int r7 = r7 - r11
            java.lang.String r9 = r5.f86360d
            T r5 = r5.f86357a
            r6.<init>(r5, r8, r7, r9)
            r3.add(r6)
        L99:
            int r1 = r1 + r0
            goto L6f
        L9b:
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto La2
        La1:
            r3 = 0
        La2:
            z1.c r10 = new z1.c
            r10.<init>(r3, r2)
            return r10
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p507z1.C7015c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.c r5 = (p507z1.C7015c) r5
            java.lang.String r1 = r5.f86347b
            java.lang.String r3 = r4.f86347b
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<z1.c$d<? extends z1.c$a>> r4 = r4.f86346a
            java.util.List<z1.c$d<? extends z1.c$a>> r5 = r5.f86346a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f86347b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.List<z1.c$d<? extends z1.c$a>> r1 = r1.f86346a
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r0 = this;
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            return r0
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ /* synthetic */ java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            z1.c r0 = r0.d(r1, r2)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f86347b
            return r0
    }
}
