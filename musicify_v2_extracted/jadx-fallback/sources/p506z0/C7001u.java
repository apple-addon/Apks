package p506z0;

/* JADX INFO: renamed from: z0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7001u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.C6997s f86184a = null;

    static {
            z0.s r0 = new z0.s
            r0.<init>()
            p506z0.C7001u.f86184a = r0
            return
    }

    public static final void a(java.util.ArrayList r1, int r2, int r3) {
            int r2 = c(r2, r1)
            if (r2 >= 0) goto L9
            int r2 = r2 + 1
            int r2 = -r2
        L9:
            int r0 = r1.size()
            if (r2 >= r0) goto L20
            java.lang.Object r0 = r1.get(r2)
            z0.b0 r0 = (p506z0.C6957b0) r0
            int r0 = r0.f86000b
            if (r0 >= r3) goto L20
            java.lang.Object r0 = r1.remove(r2)
            z0.b0 r0 = (p506z0.C6957b0) r0
            goto L9
        L20:
            return
    }

    public static final void b(p506z0.k1 r3, java.util.ArrayList r4, int r5) {
            boolean r0 = r3.l(r5)
            if (r0 == 0) goto Le
            java.lang.Object r3 = r3.n(r5)
            r4.add(r3)
            return
        Le:
            int r0 = r5 + 1
            int[] r1 = r3.f86050b
            int r2 = r5 * 5
            int r2 = r2 + 3
            r2 = r1[r2]
            int r2 = r2 + r5
        L19:
            if (r0 >= r2) goto L26
            b(r3, r4, r0)
            int r5 = r0 * 5
            int r5 = r5 + 3
            r5 = r1[r5]
            int r0 = r0 + r5
            goto L19
        L26:
            return
    }

    public static final int c(int r4, java.util.ArrayList r5) {
            int r0 = r5.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L24
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r5.get(r2)
            z0.b0 r3 = (p506z0.C6957b0) r3
            int r3 = r3.f86000b
            int r3 = kotlin.jvm.internal.l.h(r3, r4)
            if (r3 >= 0) goto L1e
            int r1 = r2 + 1
            goto L7
        L1e:
            if (r3 <= 0) goto L23
            int r0 = r2 + (-1)
            goto L7
        L23:
            return r2
        L24:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static final java.lang.Object d(java.lang.Object r3, O1.f r4, O1.f r5) {
            boolean r0 = r3 instanceof p506z0.C6963d0
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r3
            z0.d0 r0 = (p506z0.C6963d0) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L28
            java.lang.Comparable r1 = r0.f86005a
            boolean r2 = r1.equals(r4)
            java.lang.Object r0 = r0.f86006b
            if (r2 == 0) goto L1d
            boolean r2 = kotlin.jvm.internal.l.c(r0, r5)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r3 = d(r1, r4, r5)
            if (r3 != 0) goto L27
            java.lang.Object r3 = d(r0, r4, r5)
        L27:
            return r3
        L28:
            return r1
    }

    public static final void e(p506z0.o1 r2, int r3, java.lang.Object r4) {
            int r3 = r2.h(r3)
            java.lang.Object[] r2 = r2.f86089c
            r0 = r2[r3]
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r2[r3] = r1
            if (r4 != r0) goto Lf
            return
        Lf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Slot table is out of sync (expected "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = ", got "
            r2.append(r3)
            r2.append(r0)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            p506z0.C7003v.a(r2)
            return
    }
}
