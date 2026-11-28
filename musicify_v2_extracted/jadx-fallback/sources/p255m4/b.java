package p255m4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f65090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f65092f;

    public b(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, int r7) {
            r1 = this;
            r1.<init>()
            r0 = -1
            if (r7 == r0) goto Lb
            if (r7 <= 0) goto L9
            goto Lb
        L9:
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            F3.m.n(r0)
            r1.f65087a = r2
            r1.f65088b = r3
            r1.f65089c = r4
            r1.f65090d = r5
            r1.f65091e = r6
            r1.f65092f = r7
            return
    }

    public static p255m4.b b(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13) {
            java.lang.String r0 = "Invalid metadata interval: "
            java.lang.String r1 = "Invalid bitrate: "
            java.lang.String r2 = "icy-br"
            java.lang.Object r2 = r13.get(r2)
            java.util.List r2 = (java.util.List) r2
            r3 = 1
            r4 = 0
            r5 = -1
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            int r6 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L34
            int r6 = r6 * 1000
            if (r6 <= 0) goto L21
            r1 = r3
            goto L32
        L21:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L35
            r7.<init>(r1)     // Catch: java.lang.NumberFormatException -> L35
            r7.append(r2)     // Catch: java.lang.NumberFormatException -> L35
            java.lang.String r1 = r7.toString()     // Catch: java.lang.NumberFormatException -> L35
            C3.C1005x.g(r1)     // Catch: java.lang.NumberFormatException -> L35
            r1 = r4
            r6 = r5
        L32:
            r7 = r6
            goto L3e
        L34:
            r6 = r5
        L35:
            java.lang.String r1 = "Invalid bitrate header: "
            C3.C0993k.g(r1, r2)
            r1 = r4
            goto L32
        L3c:
            r1 = r4
            r7 = r5
        L3e:
            java.lang.String r2 = "icy-genre"
            java.lang.Object r2 = r13.get(r2)
            java.util.List r2 = (java.util.List) r2
            r6 = 0
            if (r2 == 0) goto L52
            java.lang.Object r1 = r2.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            r8 = r1
            r1 = r3
            goto L53
        L52:
            r8 = r6
        L53:
            java.lang.String r2 = "icy-name"
            java.lang.Object r2 = r13.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L66
            java.lang.Object r1 = r2.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            r9 = r1
            r1 = r3
            goto L67
        L66:
            r9 = r6
        L67:
            java.lang.String r2 = "icy-url"
            java.lang.Object r2 = r13.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L7a
            java.lang.Object r1 = r2.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            r10 = r1
            r1 = r3
            goto L7b
        L7a:
            r10 = r6
        L7b:
            java.lang.String r2 = "icy-pub"
            java.lang.Object r2 = r13.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L94
            java.lang.Object r1 = r2.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "1"
            boolean r1 = r1.equals(r2)
            r11 = r1
            r1 = r3
            goto L95
        L94:
            r11 = r4
        L95:
            java.lang.String r2 = "icy-metaint"
            java.lang.Object r13 = r13.get(r2)
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto Lbe
            java.lang.Object r13 = r13.get(r4)
            java.lang.String r13 = (java.lang.String) r13
            int r2 = java.lang.Integer.parseInt(r13)     // Catch: java.lang.NumberFormatException -> Lc1
            if (r2 <= 0) goto Lad
            r5 = r2
            goto Lbd
        Lad:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lc0
            r3.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lc0
            r3.append(r13)     // Catch: java.lang.NumberFormatException -> Lc0
            java.lang.String r3 = r3.toString()     // Catch: java.lang.NumberFormatException -> Lc0
            C3.C1005x.g(r3)     // Catch: java.lang.NumberFormatException -> Lc0
            r3 = r1
        Lbd:
            r1 = r3
        Lbe:
            r12 = r5
            goto Lc5
        Lc0:
            r5 = r2
        Lc1:
            C3.C0993k.g(r0, r13)
            goto Lbe
        Lc5:
            if (r1 == 0) goto Lcc
            m4.b r6 = new m4.b
            r6.<init>(r7, r8, r9, r10, r11, r12)
        Lcc:
            return r6
    }

    @Override // z3.z.a
    public final void a(z3.y.a r2) {
            r1 = this;
            java.lang.String r0 = r1.f65089c
            if (r0 == 0) goto L6
            r2.f87199G = r0
        L6:
            java.lang.String r1 = r1.f65088b
            if (r1 == 0) goto Lc
            r2.f87197E = r1
        Lc:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L43
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<m4.b> r3 = p255m4.b.class
            if (r3 == r2) goto L10
            goto L43
        L10:
            m4.b r5 = (p255m4.b) r5
            int r2 = r4.f65087a
            int r3 = r5.f65087a
            if (r2 != r3) goto L43
            java.lang.String r2 = r4.f65088b
            java.lang.String r3 = r5.f65088b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L43
            java.lang.String r2 = r4.f65089c
            java.lang.String r3 = r5.f65089c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L43
            java.lang.String r2 = r4.f65090d
            java.lang.String r3 = r5.f65090d
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L43
            boolean r2 = r4.f65091e
            boolean r3 = r5.f65091e
            if (r2 != r3) goto L43
            int r4 = r4.f65092f
            int r5 = r5.f65092f
            if (r4 != r5) goto L43
            return r0
        L43:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.f65087a
            int r0 = r0 + r1
            int r0 = r0 * 31
            r1 = 0
            java.lang.String r2 = r3.f65088b
            if (r2 == 0) goto L11
            int r2 = r2.hashCode()
            goto L12
        L11:
            r2 = r1
        L12:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.f65089c
            if (r2 == 0) goto L1e
            int r2 = r2.hashCode()
            goto L1f
        L1e:
            r2 = r1
        L1f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.f65090d
            if (r2 == 0) goto L2a
            int r1 = r2.hashCode()
        L2a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f65091e
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r3 = r3.f65092f
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IcyHeaders: name=\""
            r0.<init>(r1)
            java.lang.String r1 = r2.f65089c
            r0.append(r1)
            java.lang.String r1 = "\", genre=\""
            r0.append(r1)
            java.lang.String r1 = r2.f65088b
            r0.append(r1)
            java.lang.String r1 = "\", bitrate="
            r0.append(r1)
            int r1 = r2.f65087a
            r0.append(r1)
            java.lang.String r1 = ", metadataInterval="
            r0.append(r1)
            int r2 = r2.f65092f
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
