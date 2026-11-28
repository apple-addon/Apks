package M3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M3.m.a f12218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, android.net.Uri> f12219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f12220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f12221d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f12222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f12223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f12224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p509z3.r f12225d;

        public a(p509z3.r r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                r1.<init>()
                z3.r$a r2 = r2.a()
                r0 = 0
                r2.f86947a = r0
                r2.f86957k = r0
                z3.r r0 = new z3.r
                r0.<init>(r2)
                r1.f12222a = r0
                z3.r$a r2 = r0.a()
                r0 = -1
                r2.f86954h = r0
                z3.r r0 = new z3.r
                r0.<init>(r2)
                r1.f12225d = r0
                r1.f12223b = r3
                r1.f12224c = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof M3.m.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                M3.m$a r5 = (M3.m.a) r5
                z3.r r1 = r5.f12225d
                z3.r r3 = r4.f12225d
                boolean r1 = java.util.Objects.equals(r3, r1)
                if (r1 == 0) goto L2b
                java.lang.String r1 = r4.f12223b
                java.lang.String r3 = r5.f12223b
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L2b
                java.lang.String r4 = r4.f12224c
                java.lang.String r5 = r5.f12224c
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L2b
                return r0
            L2b:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f12223b
                java.lang.String r1 = r2.f12224c
                z3.r r2 = r2.f12225d
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
                int r2 = java.util.Objects.hash(r2)
                return r2
        }
    }

    public m(M3.m.a r1, java.lang.String r2, android.net.Uri r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f12218a = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f12219b = r1
            r1.put(r2, r3)
            r0.f12221d = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f12220c = r1
            r0 = -1
            if (r4 == r0) goto L22
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.add(r0)
        L22:
            return
    }

    public static Uf.E<M3.m> a(java.util.List<M3.f.a> r9) {
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0 = 0
            r2 = r0
        L11:
            int r0 = r9.size()
            if (r2 >= r0) goto L36
            java.lang.Object r0 = r9.get(r2)
            M3.f$a r0 = (M3.f.a) r0
            android.net.Uri r1 = r0.f12111a
            if (r1 != 0) goto L22
            goto L33
        L22:
            M3.m$a r4 = new M3.m$a
            java.lang.String r1 = r0.f12113c
            z3.r r7 = r0.f12112b
            java.lang.String r8 = r0.f12114d
            r4.<init>(r7, r8, r1)
            android.net.Uri r0 = r0.f12111a     // Catch: p509z3.B -> L33
            r1 = 0
            d(r0, r1, r2, r3, r4, r5, r6)     // Catch: p509z3.B -> L33
        L33:
            int r2 = r2 + 1
            goto L11
        L36:
            Uf.E r9 = Uf.E.y(r3)
            return r9
    }

    public static Uf.E<M3.m> b(java.util.List<M3.f.c> r9) throws p509z3.B {
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0 = 0
            r2 = r0
        L11:
            int r0 = r9.size()
            if (r2 >= r0) goto L32
            java.lang.Object r0 = r9.get(r2)
            M3.f$c r0 = (M3.f.c) r0
            M3.m$a r4 = new M3.m$a
            z3.r r1 = r0.f12120b
            r7 = 0
            java.lang.String r8 = r0.f12127i
            r4.<init>(r1, r8, r7)
            r1 = r0
            android.net.Uri r0 = r1.f12119a
            java.lang.String r1 = r1.f12126h
            d(r0, r1, r2, r3, r4, r5, r6)
            int r2 = r2 + 1
            goto L11
        L32:
            Uf.E r9 = Uf.E.y(r3)
            return r9
    }

    public static void d(android.net.Uri r8, java.lang.String r9, int r10, java.util.ArrayList r11, M3.m.a r12, java.util.HashMap r13, java.util.HashMap r14) throws p509z3.B {
            java.lang.Object r0 = r13.get(r12)
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.String r1 = "."
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r14.put(r12, r0)
            if (r9 != 0) goto L1d
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r14.put(r12, r9)
            r9 = r1
        L1d:
            M3.m r14 = new M3.m
            r14.<init>(r12, r9, r8, r10)
            int r8 = r11.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r13.put(r12, r8)
            r11.add(r14)
            return
        L31:
            if (r9 != 0) goto L94
            java.lang.Object r9 = r14.get(r12)
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r9 = r9.intValue()
            int r9 = r9 + r3
            if (r9 > r3) goto L52
            if (r9 < 0) goto L46
            r2 = r3
        L46:
            java.lang.String r13 = "invalid count: %s"
            F3.m.k(r9, r13, r2)
            if (r9 != 0) goto L50
            java.lang.String r13 = ""
            goto L72
        L50:
            r13 = r1
            goto L72
        L52:
            long r4 = (long) r3
            long r6 = (long) r9
            long r4 = r4 * r6
            int r13 = (int) r4
            long r6 = (long) r13
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 != 0) goto L7b
            char[] r4 = new char[r13]
            r1.getChars(r2, r3, r4, r2)
        L60:
            int r1 = r13 - r3
            if (r3 >= r1) goto L6a
            java.lang.System.arraycopy(r4, r2, r4, r3, r3)
            int r3 = r3 << 1
            goto L60
        L6a:
            java.lang.System.arraycopy(r4, r2, r4, r3, r1)
            java.lang.String r13 = new java.lang.String
            r13.<init>(r4)
        L72:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r14.put(r12, r9)
            r9 = r13
            goto L94
        L7b:
            java.lang.ArrayIndexOutOfBoundsException r8 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r10 = 51
            r9.<init>(r10)
            java.lang.String r10 = "Required array size too large: "
            r9.append(r10)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L94:
            int r12 = r0.intValue()
            java.lang.Object r11 = r11.get(r12)
            M3.m r11 = (M3.m) r11
            java.util.HashMap<java.lang.String, android.net.Uri> r12 = r11.f12219b
            java.lang.Object r12 = r12.get(r9)
            android.net.Uri r12 = (android.net.Uri) r12
            if (r12 == 0) goto Lc7
            boolean r12 = r8.equals(r12)
            if (r12 == 0) goto Laf
            goto Lc7
        Laf:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Different playlist URLs are found for pathway ID "
            r8.<init>(r10)
            r8.append(r9)
            java.lang.String r9 = " within the HlsRedundantGroup"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            z3.B r8 = p509z3.B.b(r8)
            throw r8
        Lc7:
            java.util.HashMap<java.lang.String, android.net.Uri> r12 = r11.f12219b
            r12.put(r9, r8)
            r8 = -1
            if (r10 == r8) goto Ld8
            java.util.ArrayList r8 = r11.f12220c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r8.add(r9)
        Ld8:
            return
    }

    public final android.net.Uri c() {
            r1 = this;
            java.util.HashMap<java.lang.String, android.net.Uri> r0 = r1.f12219b
            java.lang.String r1 = r1.f12221d
            java.lang.Object r1 = r0.get(r1)
            android.net.Uri r1 = (android.net.Uri) r1
            r1.getClass()
            return r1
    }
}
