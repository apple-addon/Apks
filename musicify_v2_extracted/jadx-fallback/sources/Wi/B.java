package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {
    static {
            return
    }

    public static java.lang.String[] a(java.lang.String... r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r7.length
            r0.<init>(r1)
            int r1 = r7.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L26
            r4 = r7[r3]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "<init>("
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = ")V"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.add(r4)
            int r3 = r3 + 1
            goto L9
        L26:
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.Object[] r7 = r0.toArray(r7)
            java.lang.String[] r7 = (java.lang.String[]) r7
            return r7
    }

    public static java.util.LinkedHashSet b(java.lang.String r6, java.lang.String... r7) {
            java.lang.String r0 = "internalName"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "signatures"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r7.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L2f
            r3 = r7[r2]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r6)
            r5 = 46
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.add(r3)
            int r2 = r2 + 1
            goto L11
        L2f:
            return r0
    }

    public static java.util.LinkedHashSet c(java.lang.String r1, java.lang.String... r2) {
            java.lang.String r0 = "signatures"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "java/lang/"
            java.lang.String r1 = r0.concat(r1)
            int r0 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.util.LinkedHashSet r1 = b(r1, r2)
            return r1
    }

    public static java.util.LinkedHashSet d(java.lang.String r1, java.lang.String... r2) {
            java.lang.String r0 = "java/util/"
            java.lang.String r1 = r0.concat(r1)
            int r0 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.util.LinkedHashSet r1 = b(r1, r2)
            return r1
    }
}
