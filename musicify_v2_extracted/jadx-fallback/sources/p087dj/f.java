package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements java.lang.Comparable<p087dj.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f56906b;

    public f(java.lang.String r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            r0.<init>()
            r0.f56905a = r1
            r0.f56906b = r2
            return
        La:
            r0 = 0
            a(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void a(int r9) {
            r0 = 4
            r1 = 3
            r2 = 1
            r3 = 2
            if (r9 == r2) goto Lf
            if (r9 == r3) goto Lf
            if (r9 == r1) goto Lf
            if (r9 == r0) goto Lf
            java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L11
        Lf:
            java.lang.String r4 = "@NotNull method %s.%s must not return null"
        L11:
            if (r9 == r2) goto L1b
            if (r9 == r3) goto L1b
            if (r9 == r1) goto L1b
            if (r9 == r0) goto L1b
            r5 = r1
            goto L1c
        L1b:
            r5 = r3
        L1c:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/name/Name"
            r7 = 0
            if (r9 == r2) goto L2e
            if (r9 == r3) goto L2e
            if (r9 == r1) goto L2e
            if (r9 == r0) goto L2e
            java.lang.String r8 = "name"
            r5[r7] = r8
            goto L30
        L2e:
            r5[r7] = r6
        L30:
            if (r9 == r2) goto L45
            if (r9 == r3) goto L40
            if (r9 == r1) goto L3b
            if (r9 == r0) goto L3b
            r5[r2] = r6
            goto L49
        L3b:
            java.lang.String r6 = "asStringStripSpecialMarkers"
            r5[r2] = r6
            goto L49
        L40:
            java.lang.String r6 = "getIdentifier"
            r5[r2] = r6
            goto L49
        L45:
            java.lang.String r6 = "asString"
            r5[r2] = r6
        L49:
            switch(r9) {
                case 1: goto L69;
                case 2: goto L69;
                case 3: goto L69;
                case 4: goto L69;
                case 5: goto L65;
                case 6: goto L60;
                case 7: goto L5b;
                case 8: goto L56;
                case 9: goto L51;
                default: goto L4c;
            }
        L4c:
            java.lang.String r6 = "<init>"
            r5[r3] = r6
            goto L69
        L51:
            java.lang.String r6 = "guessByFirstCharacter"
            r5[r3] = r6
            goto L69
        L56:
            java.lang.String r6 = "special"
            r5[r3] = r6
            goto L69
        L5b:
            java.lang.String r6 = "identifierIfValid"
            r5[r3] = r6
            goto L69
        L60:
            java.lang.String r6 = "isValidIdentifier"
            r5[r3] = r6
            goto L69
        L65:
            java.lang.String r6 = "identifier"
            r5[r3] = r6
        L69:
            java.lang.String r4 = java.lang.String.format(r4, r5)
            if (r9 == r2) goto L7b
            if (r9 == r3) goto L7b
            if (r9 == r1) goto L7b
            if (r9 == r0) goto L7b
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r4)
            goto L80
        L7b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r4)
        L80:
            throw r9
    }

    public static p087dj.f n(java.lang.String r1) {
            if (r1 == 0) goto L14
            java.lang.String r0 = "<"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto Lf
            dj.f r1 = q(r1)
            return r1
        Lf:
            dj.f r1 = o(r1)
            return r1
        L14:
            r1 = 9
            a(r1)
            r1 = 0
            throw r1
    }

    public static p087dj.f o(java.lang.String r2) {
            if (r2 == 0) goto L9
            dj.f r0 = new dj.f
            r1 = 0
            r0.<init>(r2, r1)
            return r0
        L9:
            r2 = 5
            a(r2)
            r2 = 0
            throw r2
    }

    public static boolean p(java.lang.String r4) {
            if (r4 == 0) goto L31
            boolean r0 = r4.isEmpty()
            r1 = 0
            if (r0 != 0) goto L30
            java.lang.String r0 = "<"
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto L12
            goto L30
        L12:
            r0 = r1
        L13:
            int r2 = r4.length()
            if (r0 >= r2) goto L2e
            char r2 = r4.charAt(r0)
            r3 = 46
            if (r2 == r3) goto L2d
            r3 = 47
            if (r2 == r3) goto L2d
            r3 = 92
            if (r2 != r3) goto L2a
            goto L2d
        L2a:
            int r0 = r0 + 1
            goto L13
        L2d:
            return r1
        L2e:
            r4 = 1
            return r4
        L30:
            return r1
        L31:
            r4 = 6
            a(r4)
            r4 = 0
            throw r4
    }

    public static p087dj.f q(java.lang.String r2) {
            if (r2 == 0) goto L1d
            java.lang.String r0 = "<"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L11
            dj.f r0 = new dj.f
            r1 = 1
            r0.<init>(r2, r1)
            return r0
        L11:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "special name must start with '<': "
            java.lang.String r2 = r1.concat(r2)
            r0.<init>(r2)
            throw r0
        L1d:
            r2 = 8
            a(r2)
            r2 = 0
            throw r2
    }

    @Override // java.lang.Comparable
    public final int compareTo(p087dj.f r1) {
            r0 = this;
            dj.f r1 = (p087dj.f) r1
            java.lang.String r0 = r0.f56905a
            java.lang.String r1 = r1.f56905a
            int r0 = r0.compareTo(r1)
            return r0
    }

    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f56905a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 1
            a(r0)
            r0 = 0
            throw r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof p087dj.f
            if (r0 != 0) goto L8
            goto L1b
        L8:
            dj.f r3 = (p087dj.f) r3
            boolean r0 = r3.f56906b
            boolean r1 = r2.f56906b
            if (r1 == r0) goto L11
            goto L1b
        L11:
            java.lang.String r2 = r2.f56905a
            java.lang.String r3 = r3.f56905a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final java.lang.String g() {
            r3 = this;
            boolean r0 = r3.f56906b
            if (r0 != 0) goto L11
            java.lang.String r3 = r3.e()
            if (r3 == 0) goto Lb
            return r3
        Lb:
            r3 = 2
            a(r3)
            r3 = 0
            throw r3
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "not identifier: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f56905a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f56906b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f56905a
            return r0
    }
}
