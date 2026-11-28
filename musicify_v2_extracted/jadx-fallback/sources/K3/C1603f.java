package K3;

/* JADX INFO: renamed from: K3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1603f {
    public static Uf.E<java.lang.Integer> a(java.util.List<android.media.AudioDescriptor> r5) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L6b
            if (r5 != 0) goto L9
            goto L6b
        L9:
            java.util.TreeSet r0 = new java.util.TreeSet
            K3.e r1 = new K3.e
            r1.<init>()
            java.util.Comparator r1 = java.util.Comparator.comparing(r1)
            java.util.Comparator r1 = r1.reversed()
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L1f:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r5.next()
            android.media.AudioDescriptor r1 = A1.i.b(r1)
            int r2 = A1.j.a(r1)
            r3 = 1
            if (r2 != r3) goto L1f
            byte[] r1 = A1.k.f(r1)
            int r2 = r1.length
            r4 = 3
            if (r2 == r4) goto L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid SAD length: "
            r2.<init>(r3)
            int r1 = r1.length
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            C3.C1005x.g(r1)
            goto L1f
        L4f:
            r2 = 0
            r1 = r1[r2]
            r2 = r1 & 7
            int r2 = r2 + r3
            int r1 = r1 >> r4
            r1 = r1 & 15
            if (r1 != r3) goto L1f
            int r1 = C3.d0.r(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L1f
        L66:
            Uf.E r5 = Uf.E.y(r0)
            return r5
        L6b:
            Uf.E$b r5 = Uf.E.f22670b
            Uf.l0 r5 = Uf.l0.f22820e
            return r5
    }
}
