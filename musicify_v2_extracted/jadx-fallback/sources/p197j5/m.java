package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final boolean a(java.lang.String r8, java.lang.String r9) {
            java.lang.String r0 = "current"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r8.equals(r9)
            r1 = 1
            if (r0 == 0) goto Ld
            return r1
        Ld:
            int r0 = r8.length()
            r2 = 0
            if (r0 != 0) goto L15
            goto L61
        L15:
            r0 = r2
            r3 = r0
            r4 = r3
        L18:
            int r5 = r8.length()
            if (r0 >= r5) goto L44
            char r5 = r8.charAt(r0)
            int r6 = r4 + 1
            r7 = 40
            if (r4 != 0) goto L2b
            if (r5 == r7) goto L2b
            goto L61
        L2b:
            if (r5 == r7) goto L3e
            r7 = 41
            if (r5 == r7) goto L32
            goto L40
        L32:
            int r3 = r3 + (-1)
            if (r3 != 0) goto L40
            int r5 = r8.length()
            int r5 = r5 - r1
            if (r4 == r5) goto L40
            goto L61
        L3e:
            int r3 = r3 + 1
        L40:
            int r0 = r0 + 1
            r4 = r6
            goto L18
        L44:
            if (r3 != 0) goto L61
            int r0 = r8.length()
            int r0 = r0 - r1
            java.lang.String r8 = r8.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.CharSequence r8 = Gj.A.k0(r8)
            java.lang.String r8 = r8.toString()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            return r8
        L61:
            return r2
    }

    public static final java.lang.String b(java.util.Collection<?> r7) {
            java.lang.String r0 = "collection"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = r7
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r4 = "\n"
            r5 = 0
            java.lang.String r2 = ",\n"
            java.lang.String r3 = "\n"
            r6 = 56
            java.lang.String r7 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "    "
            java.lang.String r7 = Gj.s.j(r7, r1)
            r0.append(r7)
            java.lang.String r7 = "},"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        L33:
            java.lang.String r7 = " }"
            return r7
    }
}
