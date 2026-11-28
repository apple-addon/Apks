package p249lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f64547a;

    public b(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L8
            r0.<init>()
            r0.f64547a = r1
            return
        L8:
            r0 = 7
            a(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void a(int r9) {
            r0 = 5
            r1 = 3
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            switch(r9) {
                case 8: goto Lc;
                case 9: goto Lc;
                case 10: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Le:
            r3 = 2
            if (r9 == r1) goto L18
            if (r9 == r0) goto L18
            switch(r9) {
                case 8: goto L18;
                case 9: goto L18;
                case 10: goto L18;
                default: goto L16;
            }
        L16:
            r4 = r1
            goto L19
        L18:
            r4 = r3
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName"
            r6 = 0
            switch(r9) {
                case 1: goto L2e;
                case 2: goto L2e;
                case 3: goto L2b;
                case 4: goto L26;
                case 5: goto L2b;
                case 6: goto L26;
                case 7: goto L21;
                case 8: goto L2b;
                case 9: goto L2b;
                case 10: goto L2b;
                default: goto L21;
            }
        L21:
            java.lang.String r7 = "internalName"
            r4[r6] = r7
            goto L32
        L26:
            java.lang.String r7 = "fqName"
            r4[r6] = r7
            goto L32
        L2b:
            r4[r6] = r5
            goto L32
        L2e:
            java.lang.String r7 = "classId"
            r4[r6] = r7
        L32:
            java.lang.String r6 = "internalNameByClassId"
            java.lang.String r7 = "byFqNameWithoutInnerClasses"
            r8 = 1
            if (r9 == r1) goto L53
            if (r9 == r0) goto L50
            switch(r9) {
                case 8: goto L4b;
                case 9: goto L46;
                case 10: goto L41;
                default: goto L3e;
            }
        L3e:
            r4[r8] = r5
            goto L55
        L41:
            java.lang.String r5 = "getInternalName"
            r4[r8] = r5
            goto L55
        L46:
            java.lang.String r5 = "getPackageFqName"
            r4[r8] = r5
            goto L55
        L4b:
            java.lang.String r5 = "getFqNameForClassNameWithoutDollars"
            r4[r8] = r5
            goto L55
        L50:
            r4[r8] = r7
            goto L55
        L53:
            r4[r8] = r6
        L55:
            switch(r9) {
                case 1: goto L68;
                case 2: goto L65;
                case 3: goto L6c;
                case 4: goto L62;
                case 5: goto L6c;
                case 6: goto L62;
                case 7: goto L5d;
                case 8: goto L6c;
                case 9: goto L6c;
                case 10: goto L6c;
                default: goto L58;
            }
        L58:
            java.lang.String r5 = "byInternalName"
            r4[r3] = r5
            goto L6c
        L5d:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L6c
        L62:
            r4[r3] = r7
            goto L6c
        L65:
            r4[r3] = r6
            goto L6c
        L68:
            java.lang.String r5 = "byClassId"
            r4[r3] = r5
        L6c:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r9 == r1) goto L7d
            if (r9 == r0) goto L7d
            switch(r9) {
                case 8: goto L7d;
                case 9: goto L7d;
                case 10: goto L7d;
                default: goto L77;
            }
        L77:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L82
        L7d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L82:
            throw r9
    }

    public static p249lj.b b(p087dj.c r3) {
            if (r3 == 0) goto L14
            lj.b r0 = new lj.b
            dj.d r3 = r3.f56897a
            java.lang.String r3 = r3.f56900a
            r1 = 46
            r2 = 47
            java.lang.String r3 = r3.replace(r1, r2)
            r0.<init>(r3)
            return r0
        L14:
            r3 = 4
            a(r3)
            r3 = 0
            throw r3
    }

    public static p249lj.b c(java.lang.String r1) {
            if (r1 == 0) goto L8
            lj.b r0 = new lj.b
            r0.<init>(r1)
            return r0
        L8:
            r1 = 0
            a(r1)
            r1 = 0
            throw r1
    }

    public static java.lang.String e(p087dj.b r4) {
            dj.c r0 = r4.f56894b
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            r1 = 46
            r2 = 36
            java.lang.String r0 = r0.replace(r1, r2)
            dj.c r4 = r4.f56893a
            dj.d r2 = r4.f56897a
            boolean r2 = r2.c()
            if (r2 == 0) goto L19
            goto L37
        L19:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            r3 = 47
            java.lang.String r4 = r4.replace(r1, r3)
            r2.append(r4)
            java.lang.String r4 = "/"
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
        L37:
            if (r0 == 0) goto L3a
            return r0
        L3a:
            r4 = 3
            a(r4)
            r4 = 0
            throw r4
    }

    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f64547a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 10
            a(r0)
            r0 = 0
            throw r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<lj.b> r1 = p249lj.b.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            lj.b r3 = (p249lj.b) r3
            java.lang.String r3 = r3.f64547a
            java.lang.String r2 = r2.f64547a
            boolean r2 = r2.equals(r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f64547a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f64547a
            return r0
    }
}
