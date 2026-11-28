package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f68555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<p326pg.u<? super T>> f68556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<p326pg.k> f68557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p326pg.d<T> f68560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.Set<java.lang.Class<?>> f68561g;

    /* JADX INFO: renamed from: pg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0805a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f68562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashSet f68563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.HashSet f68564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f68565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f68566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p326pg.d<T> f68567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.util.HashSet f68568g;

        public C0805a(java.lang.Class r4, java.lang.Class[] r5) {
                r3 = this;
                r3.<init>()
                r0 = 0
                r3.f68562a = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r3.f68563b = r0
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                r3.f68564c = r1
                r1 = 0
                r3.f68565d = r1
                r3.f68566e = r1
                java.util.HashSet r2 = new java.util.HashSet
                r2.<init>()
                r3.f68568g = r2
                pg.u r4 = p326pg.u.a(r4)
                r0.add(r4)
                int r4 = r5.length
            L28:
                if (r1 >= r4) goto L3d
                r0 = r5[r1]
                java.lang.String r2 = "Null interface"
                p423ue.a.d(r0, r2)
                java.util.HashSet r2 = r3.f68563b
                pg.u r0 = p326pg.u.a(r0)
                r2.add(r0)
                int r1 = r1 + 1
                goto L28
            L3d:
                return
        }

        public C0805a(p326pg.u r4, p326pg.u[] r5) {
                r3 = this;
                r3.<init>()
                r0 = 0
                r3.f68562a = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r3.f68563b = r0
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                r3.f68564c = r1
                r1 = 0
                r3.f68565d = r1
                r3.f68566e = r1
                java.util.HashSet r2 = new java.util.HashSet
                r2.<init>()
                r3.f68568g = r2
                r0.add(r4)
                int r4 = r5.length
            L24:
                if (r1 >= r4) goto L30
                r0 = r5[r1]
                java.lang.String r2 = "Null interface"
                p423ue.a.d(r0, r2)
                int r1 = r1 + 1
                goto L24
            L30:
                java.util.HashSet r3 = r3.f68563b
                java.util.Collections.addAll(r3, r5)
                return
        }

        public final void a(p326pg.k r3) {
                r2 = this;
                java.util.HashSet r0 = r2.f68563b
                pg.u<?> r1 = r3.f68588a
                boolean r0 = r0.contains(r1)
                if (r0 != 0) goto L10
                java.util.HashSet r2 = r2.f68564c
                r2.add(r3)
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Components are not allowed to depend on interfaces they themselves provide."
                r2.<init>(r3)
                throw r2
        }

        public final p326pg.a<T> b() {
                r9 = this;
                pg.d<T> r0 = r9.f68567f
                if (r0 == 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                if (r0 == 0) goto L27
                pg.a r1 = new pg.a
                java.lang.String r2 = r9.f68562a
                java.util.HashSet r3 = new java.util.HashSet
                java.util.HashSet r0 = r9.f68563b
                r3.<init>(r0)
                java.util.HashSet r4 = new java.util.HashSet
                java.util.HashSet r0 = r9.f68564c
                r4.<init>(r0)
                int r5 = r9.f68565d
                int r6 = r9.f68566e
                pg.d<T> r7 = r9.f68567f
                java.util.HashSet r8 = r9.f68568g
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r1
            L27:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Missing required property: factory."
                r9.<init>(r0)
                throw r9
        }

        public final void c(int r2) {
                r1 = this;
                int r0 = r1.f68565d
                if (r0 != 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                if (r0 == 0) goto Lc
                r1.f68565d = r2
                return
            Lc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Instantiation type has already been set."
                r1.<init>(r2)
                throw r1
        }
    }

    public a(java.lang.String r1, java.util.Set<p326pg.u<? super T>> r2, java.util.Set<p326pg.k> r3, int r4, int r5, p326pg.d<T> r6, java.util.Set<java.lang.Class<?>> r7) {
            r0 = this;
            r0.<init>()
            r0.f68555a = r1
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r2)
            r0.f68556b = r1
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r3)
            r0.f68557c = r1
            r0.f68558d = r4
            r0.f68559e = r5
            r0.f68560f = r6
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r7)
            r0.f68561g = r1
            return
    }

    public static <T> p326pg.a.C0805a<T> a(java.lang.Class<T> r2) {
            pg.a$a r0 = new pg.a$a
            r1 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]
            r0.<init>(r2, r1)
            return r0
    }

    public static <T> p326pg.a.C0805a<T> b(p326pg.u<T> r2) {
            pg.a$a r0 = new pg.a$a
            r1 = 0
            pg.u[] r1 = new p326pg.u[r1]
            r0.<init>(r2, r1)
            return r0
    }

    @java.lang.SafeVarargs
    public static <T> p326pg.a<T> c(T r10, java.lang.Class<T> r11, java.lang.Class<? super T>... r12) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            pg.u r11 = p326pg.u.a(r11)
            r0.add(r11)
            int r11 = r12.length
            r6 = 0
            r2 = r6
        L19:
            if (r2 >= r11) goto L2c
            r3 = r12[r2]
            java.lang.String r4 = "Null interface"
            p423ue.a.d(r3, r4)
            pg.u r3 = p326pg.u.a(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto L19
        L2c:
            J4.Y r8 = new J4.Y
            r11 = 9
            r8.<init>(r10, r11)
            pg.a r2 = new pg.a
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>(r0)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>(r1)
            r3 = 0
            r7 = r6
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Component<"
            r0.<init>(r1)
            java.util.Set<pg.u<? super T>> r1 = r2.f68556b
            java.lang.Object[] r1 = r1.toArray()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ">{"
            r0.append(r1)
            int r1 = r2.f68558d
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            int r1 = r2.f68559e
            r0.append(r1)
            java.lang.String r1 = ", deps="
            r0.append(r1)
            java.util.Set<pg.k> r2 = r2.f68557c
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
