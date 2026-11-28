package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.E<java.lang.String> f65721c;

    public m(java.lang.String r1, java.lang.String r2, Uf.l0 r3) {
            r0 = this;
            r0.<init>(r1)
            boolean r1 = r3.isEmpty()
            r1 = r1 ^ 1
            F3.m.n(r1)
            r0.f65720b = r2
            Uf.E r1 = Uf.E.y(r3)
            r0.f65721c = r1
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            return
    }

    public static java.util.ArrayList b(java.lang.String r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r7.length()     // Catch: java.lang.NumberFormatException -> L7c
            r2 = 5
            r3 = 10
            r4 = 7
            r5 = 0
            r6 = 4
            if (r1 < r3) goto L41
            java.lang.String r1 = r7.substring(r5, r6)     // Catch: java.lang.NumberFormatException -> L7c
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r1)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.String r1 = r7.substring(r2, r4)     // Catch: java.lang.NumberFormatException -> L7c
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r1)     // Catch: java.lang.NumberFormatException -> L7c
            r1 = 8
            java.lang.String r7 = r7.substring(r1, r3)     // Catch: java.lang.NumberFormatException -> L7c
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r7)     // Catch: java.lang.NumberFormatException -> L7c
            return r0
        L41:
            int r1 = r7.length()     // Catch: java.lang.NumberFormatException -> L7c
            if (r1 < r4) goto L66
            java.lang.String r1 = r7.substring(r5, r6)     // Catch: java.lang.NumberFormatException -> L7c
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r1)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.String r7 = r7.substring(r2, r4)     // Catch: java.lang.NumberFormatException -> L7c
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r7)     // Catch: java.lang.NumberFormatException -> L7c
            return r0
        L66:
            int r1 = r7.length()     // Catch: java.lang.NumberFormatException -> L7c
            if (r1 < r6) goto L7b
            java.lang.String r7 = r7.substring(r5, r6)     // Catch: java.lang.NumberFormatException -> L7c
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L7c
            r0.add(r7)     // Catch: java.lang.NumberFormatException -> L7c
        L7b:
            return r0
        L7c:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
    }

    @Override // z3.z.a
    public final void a(z3.y.a r9) {
            r8 = this;
            r0 = 4
            java.lang.String r1 = r8.f65708a
            r2 = 3
            r3 = 2
            r4 = 1
            Uf.E<java.lang.String> r8 = r8.f65721c
            r5 = 0
            r6 = -1
            int r7 = r1.hashCode()
            switch(r7) {
                case 82815: goto L131;
                case 82878: goto L125;
                case 82897: goto L119;
                case 83253: goto L10d;
                case 83254: goto L101;
                case 83255: goto Lf5;
                case 83341: goto Le9;
                case 83378: goto Ldd;
                case 83536: goto Lcf;
                case 83552: goto Lc1;
                case 2567331: goto Lb3;
                case 2569357: goto La5;
                case 2569358: goto L97;
                case 2569891: goto L89;
                case 2570401: goto L7c;
                case 2570410: goto L6f;
                case 2571565: goto L62;
                case 2575251: goto L55;
                case 2581512: goto L48;
                case 2581513: goto L3b;
                case 2581514: goto L2e;
                case 2583398: goto L21;
                case 2590194: goto L14;
                default: goto L11;
            }
        L11:
            r1 = r6
            goto L13c
        L14:
            java.lang.String r7 = "TYER"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L1d
            goto L11
        L1d:
            r1 = 22
            goto L13c
        L21:
            java.lang.String r7 = "TRCK"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L2a
            goto L11
        L2a:
            r1 = 21
            goto L13c
        L2e:
            java.lang.String r7 = "TPE3"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L37
            goto L11
        L37:
            r1 = 20
            goto L13c
        L3b:
            java.lang.String r7 = "TPE2"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L44
            goto L11
        L44:
            r1 = 19
            goto L13c
        L48:
            java.lang.String r7 = "TPE1"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L51
            goto L11
        L51:
            r1 = 18
            goto L13c
        L55:
            java.lang.String r7 = "TIT2"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L5e
            goto L11
        L5e:
            r1 = 17
            goto L13c
        L62:
            java.lang.String r7 = "TEXT"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L6b
            goto L11
        L6b:
            r1 = 16
            goto L13c
        L6f:
            java.lang.String r7 = "TDRL"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L78
            goto L11
        L78:
            r1 = 15
            goto L13c
        L7c:
            java.lang.String r7 = "TDRC"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L85
            goto L11
        L85:
            r1 = 14
            goto L13c
        L89:
            java.lang.String r7 = "TDAT"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L93
            goto L11
        L93:
            r1 = 13
            goto L13c
        L97:
            java.lang.String r7 = "TCON"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto La1
            goto L11
        La1:
            r1 = 12
            goto L13c
        La5:
            java.lang.String r7 = "TCOM"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Laf
            goto L11
        Laf:
            r1 = 11
            goto L13c
        Lb3:
            java.lang.String r7 = "TALB"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Lbd
            goto L11
        Lbd:
            r1 = 10
            goto L13c
        Lc1:
            java.lang.String r7 = "TYE"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Lcb
            goto L11
        Lcb:
            r1 = 9
            goto L13c
        Lcf:
            java.lang.String r7 = "TXT"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Ld9
            goto L11
        Ld9:
            r1 = 8
            goto L13c
        Ldd:
            java.lang.String r7 = "TT2"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Le7
            goto L11
        Le7:
            r1 = 7
            goto L13c
        Le9:
            java.lang.String r7 = "TRK"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Lf3
            goto L11
        Lf3:
            r1 = 6
            goto L13c
        Lf5:
            java.lang.String r7 = "TP3"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto Lff
            goto L11
        Lff:
            r1 = 5
            goto L13c
        L101:
            java.lang.String r7 = "TP2"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L10b
            goto L11
        L10b:
            r1 = r0
            goto L13c
        L10d:
            java.lang.String r7 = "TP1"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L117
            goto L11
        L117:
            r1 = r2
            goto L13c
        L119:
            java.lang.String r7 = "TDA"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L123
            goto L11
        L123:
            r1 = r3
            goto L13c
        L125:
            java.lang.String r7 = "TCM"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L12f
            goto L11
        L12f:
            r1 = r4
            goto L13c
        L131:
            java.lang.String r7 = "TAL"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L13b
            goto L11
        L13b:
            r1 = r5
        L13c:
            switch(r1) {
                case 0: goto L257;
                case 1: goto L24e;
                case 2: goto L22b;
                case 3: goto L222;
                case 4: goto L219;
                case 5: goto L210;
                case 6: goto L1e4;
                case 7: goto L1db;
                case 8: goto L1d2;
                case 9: goto L1c1;
                case 10: goto L257;
                case 11: goto L24e;
                case 12: goto L19f;
                case 13: goto L22b;
                case 14: goto L170;
                case 15: goto L141;
                case 16: goto L1d2;
                case 17: goto L1db;
                case 18: goto L222;
                case 19: goto L219;
                case 20: goto L210;
                case 21: goto L1e4;
                case 22: goto L1c1;
                default: goto L13f;
            }
        L13f:
            goto L24d
        L141:
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            java.util.ArrayList r8 = b(r8)
            int r0 = r8.size()
            if (r0 == r4) goto L167
            if (r0 == r3) goto L15f
            if (r0 == r2) goto L157
            goto L24d
        L157:
            java.lang.Object r0 = r8.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r9.f87225y = r0
        L15f:
            java.lang.Object r0 = r8.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r9.f87224x = r0
        L167:
            java.lang.Object r8 = r8.get(r5)
            java.lang.Integer r8 = (java.lang.Integer) r8
            r9.w = r8
            return
        L170:
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            java.util.ArrayList r8 = b(r8)
            int r0 = r8.size()
            if (r0 == r4) goto L196
            if (r0 == r3) goto L18e
            if (r0 == r2) goto L186
            goto L24d
        L186:
            java.lang.Object r0 = r8.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r9.f87223v = r0
        L18e:
            java.lang.Object r0 = r8.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r9.f87222u = r0
        L196:
            java.lang.Object r8 = r8.get(r5)
            java.lang.Integer r8 = (java.lang.Integer) r8
            r9.f87221t = r8
            return
        L19f:
            java.lang.Object r0 = r8.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = Yf.b.o1(r0)
            if (r0 != 0) goto L1b4
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87197E = r8
            return
        L1b4:
            int r8 = r0.intValue()
            java.lang.String r8 = p274n4.i.a(r8)
            if (r8 == 0) goto L24d
            r9.f87197E = r8
            return
        L1c1:
            java.lang.Object r8 = r8.get(r5)     // Catch: java.lang.Throwable -> L24d
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L24d
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L24d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L24d
            r9.f87221t = r8     // Catch: java.lang.Throwable -> L24d
            return
        L1d2:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87226z = r8
            return
        L1db:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87203a = r8
            return
        L1e4:
            java.lang.Object r8 = r8.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            int r0 = C3.d0.f1720a
            java.lang.String r0 = "/"
            java.lang.String[] r8 = r8.split(r0, r6)
            r0 = r8[r5]     // Catch: java.lang.Throwable -> L24d
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L24d
            int r1 = r8.length     // Catch: java.lang.Throwable -> L24d
            if (r1 <= r4) goto L206
            r8 = r8[r4]     // Catch: java.lang.Throwable -> L24d
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L24d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L24d
            goto L207
        L206:
            r8 = 0
        L207:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L24d
            r9.f87216o = r0     // Catch: java.lang.Throwable -> L24d
            r9.f87217p = r8     // Catch: java.lang.Throwable -> L24d
            return
        L210:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87194B = r8
            return
        L219:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87206d = r8
            return
        L222:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87204b = r8
            return
        L22b:
            java.lang.Object r8 = r8.get(r5)     // Catch: java.lang.Throwable -> L24d
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L24d
            java.lang.String r0 = r8.substring(r3, r0)     // Catch: java.lang.Throwable -> L24d
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L24d
            java.lang.String r8 = r8.substring(r5, r3)     // Catch: java.lang.Throwable -> L24d
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L24d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L24d
            r9.f87222u = r0     // Catch: java.lang.Throwable -> L24d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L24d
            r9.f87223v = r8     // Catch: java.lang.Throwable -> L24d
        L24d:
            return
        L24e:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87193A = r8
            return
        L257:
            java.lang.Object r8 = r8.get(r5)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.f87205c = r8
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.m> r3 = p274n4.m.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            n4.m r5 = (p274n4.m) r5
            java.lang.String r2 = r4.f65708a
            java.lang.String r3 = r5.f65708a
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.f65720b
            java.lang.String r3 = r5.f65720b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L31
            Uf.E<java.lang.String> r4 = r4.f65721c
            Uf.E<java.lang.String> r5 = r5.f65721c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f65708a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            java.lang.String r1 = r3.f65720b
            if (r1 == 0) goto L13
            int r1 = r1.hashCode()
            goto L14
        L13:
            r1 = 0
        L14:
            int r0 = r0 + r1
            int r0 = r0 * r2
            Uf.E<java.lang.String> r3 = r3.f65721c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    @Override // p274n4.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f65708a
            r0.append(r1)
            java.lang.String r1 = ": description="
            r0.append(r1)
            java.lang.String r1 = r2.f65720b
            r0.append(r1)
            java.lang.String r1 = ": values="
            r0.append(r1)
            Uf.E<java.lang.String> r2 = r2.f65721c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
