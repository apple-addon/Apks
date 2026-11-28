package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p326pg.a<?> f68583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashSet f68584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.HashSet f68585c;

        public a(p326pg.a<?> r2) {
                r1 = this;
                r1.<init>()
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f68584b = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f68585c = r0
                r1.f68583a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p326pg.u<?> f68586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f68587b;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public b(p326pg.u r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f68586a = r1
                r0.f68587b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof pg.j.b
                r1 = 0
                if (r0 == 0) goto L19
                pg.j$b r4 = (pg.j.b) r4
                pg.u<?> r0 = r4.f68586a
                pg.u<?> r2 = r3.f68586a
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L19
                boolean r4 = r4.f68587b
                boolean r3 = r3.f68587b
                if (r4 != r3) goto L19
                r3 = 1
                return r3
            L19:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                pg.u<?> r0 = r2.f68586a
                int r0 = r0.hashCode()
                r1 = 1000003(0xf4243, float:1.401303E-39)
                r0 = r0 ^ r1
                int r0 = r0 * r1
                boolean r2 = r2.f68587b
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                int r2 = r2.hashCode()
                r2 = r2 ^ r0
                return r2
        }
    }

    public static void a(java.util.ArrayList r11) {
            java.util.HashMap r0 = new java.util.HashMap
            int r1 = r11.size()
            r0.<init>(r1)
            java.util.Iterator r1 = r11.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L7a
            java.lang.Object r2 = r1.next()
            pg.a r2 = (p326pg.a) r2
            pg.j$a r5 = new pg.j$a
            r5.<init>(r2)
            java.util.Set<pg.u<? super T>> r6 = r2.f68556b
            java.util.Iterator r6 = r6.iterator()
        L26:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Ld
            java.lang.Object r7 = r6.next()
            pg.u r7 = (p326pg.u) r7
            pg.j$b r8 = new pg.j$b
            int r9 = r2.f68559e
            if (r9 != 0) goto L3a
            r9 = r4
            goto L3b
        L3a:
            r9 = r3
        L3b:
            r10 = r9 ^ 1
            r8.<init>(r7, r10)
            boolean r10 = r0.containsKey(r8)
            if (r10 != 0) goto L4e
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            r0.put(r8, r10)
        L4e:
            java.lang.Object r8 = r0.get(r8)
            java.util.Set r8 = (java.util.Set) r8
            boolean r10 = r8.isEmpty()
            if (r10 != 0) goto L76
            if (r9 != 0) goto L5d
            goto L76
        L5d:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Multiple components provide "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        L76:
            r8.add(r5)
            goto L26
        L7a:
            java.util.Collection r1 = r0.values()
            java.util.Iterator r1 = r1.iterator()
        L82:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le9
            java.lang.Object r2 = r1.next()
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r2 = r2.iterator()
        L92:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L82
            java.lang.Object r5 = r2.next()
            pg.j$a r5 = (pg.j.a) r5
            pg.a<?> r6 = r5.f68583a
            java.util.Set<pg.k> r6 = r6.f68557c
            java.util.Iterator r6 = r6.iterator()
        La6:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L92
            java.lang.Object r7 = r6.next()
            pg.k r7 = (p326pg.k) r7
            int r8 = r7.f68590c
            if (r8 != 0) goto La6
            pg.j$b r8 = new pg.j$b
            int r9 = r7.f68589b
            r10 = 2
            if (r9 != r10) goto Lbf
            r9 = r4
            goto Lc0
        Lbf:
            r9 = r3
        Lc0:
            pg.u<?> r7 = r7.f68588a
            r8.<init>(r7, r9)
            java.lang.Object r7 = r0.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 != 0) goto Lce
            goto La6
        Lce:
            java.util.Iterator r7 = r7.iterator()
        Ld2:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto La6
            java.lang.Object r8 = r7.next()
            pg.j$a r8 = (pg.j.a) r8
            java.util.HashSet r9 = r5.f68584b
            r9.add(r8)
            java.util.HashSet r8 = r8.f68585c
            r8.add(r5)
            goto Ld2
        Le9:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf6:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L106
            java.lang.Object r2 = r0.next()
            java.util.Set r2 = (java.util.Set) r2
            r1.addAll(r2)
            goto Lf6
        L106:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r2 = r1.iterator()
        L10f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L127
            java.lang.Object r4 = r2.next()
            pg.j$a r4 = (pg.j.a) r4
            java.util.HashSet r5 = r4.f68585c
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L10f
            r0.add(r4)
            goto L10f
        L127:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L15f
            java.util.Iterator r2 = r0.iterator()
            java.lang.Object r2 = r2.next()
            pg.j$a r2 = (pg.j.a) r2
            r0.remove(r2)
            int r3 = r3 + 1
            java.util.HashSet r4 = r2.f68584b
            java.util.Iterator r4 = r4.iterator()
        L142:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L127
            java.lang.Object r5 = r4.next()
            pg.j$a r5 = (pg.j.a) r5
            java.util.HashSet r6 = r5.f68585c
            r6.remove(r2)
            java.util.HashSet r6 = r5.f68585c
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L142
            r0.add(r5)
            goto L142
        L15f:
            int r11 = r11.size()
            if (r3 != r11) goto L166
            return
        L166:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r0 = r1.iterator()
        L16f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L191
            java.lang.Object r1 = r0.next()
            pg.j$a r1 = (pg.j.a) r1
            java.util.HashSet r2 = r1.f68585c
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L16f
            java.util.HashSet r2 = r1.f68584b
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L16f
            pg.a<?> r1 = r1.f68583a
            r11.add(r1)
            goto L16f
        L191:
            pg.l r0 = new pg.l
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Dependency cycle detected: "
            r1.<init>(r2)
            java.lang.Object[] r11 = r11.toArray()
            java.lang.String r11 = java.util.Arrays.toString(r11)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.<init>(r11)
            throw r0
    }
}
