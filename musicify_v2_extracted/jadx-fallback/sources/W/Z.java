package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V3.m f24448a = null;

    static {
            V3.m r0 = new V3.m
            r1 = 1
            r0.<init>(r1)
            W.Z.f24448a = r0
            return
    }

    public static final java.util.List a(int r4, int r5, java.util.ArrayList r6, java.util.List r7) {
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L9
            bi.x r4 = p042bi.x.f36258a
            return r4
        L9:
            java.util.Collection r7 = (java.util.Collection) r7
            java.util.ArrayList r7 = p042bi.v.O0(r7)
            int r0 = r6.size()
            r1 = 0
        L14:
            if (r1 >= r0) goto L2a
            java.lang.Object r2 = r6.get(r1)
            W.Y r2 = (W.Y) r2
            int r3 = r2.getIndex()
            if (r4 > r3) goto L27
            if (r3 > r5) goto L27
            r7.add(r2)
        L27:
            int r1 = r1 + 1
            goto L14
        L2a:
            V3.m r4 = W.Z.f24448a
            p042bi.s.P(r7, r4)
            return r7
    }
}
