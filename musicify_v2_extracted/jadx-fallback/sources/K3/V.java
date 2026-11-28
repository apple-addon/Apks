package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.l0 f10304a = null;

    static {
            r0 = 12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Uf.l0 r0 = Uf.E.E(r0)
            K3.V.f10304a = r0
            return
    }

    public static Uf.E<java.lang.Integer> a(android.media.AudioDeviceInfo r5) {
            java.util.List r5 = K3.U.c(r5)
            java.util.TreeSet r0 = new java.util.TreeSet
            K3.e r1 = new K3.e
            r1.<init>()
            java.util.Comparator r1 = java.util.Comparator.comparing(r1)
            java.util.Comparator r1 = r1.reversed()
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r5.next()
            android.media.AudioProfile r1 = J3.C1337f0.a(r1)
            int r2 = C3.C.a(r1)
            r3 = 1
            if (r2 != r3) goto L30
            goto L1a
        L30:
            int r2 = C3.D.a(r1)
            boolean r2 = C3.d0.I(r2)
            if (r2 == 0) goto L1a
            int[] r1 = J3.C1339g0.c(r1)
            int r2 = r1.length
            r3 = 0
        L40:
            if (r3 >= r2) goto L1a
            r4 = r1[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
            int r3 = r3 + 1
            goto L40
        L4e:
            Uf.E r5 = Uf.E.y(r0)
            return r5
    }
}
