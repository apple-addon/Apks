package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements java.util.Comparator<Ei.InterfaceC1078k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p151gj.k f58875a = null;

    static {
            gj.k r0 = new gj.k
            r0.<init>()
            p151gj.k.f58875a = r0
            return
    }

    public static int a(Ei.InterfaceC1078k r1) {
            boolean r0 = p151gj.h.m(r1)
            if (r0 == 0) goto L9
            r1 = 8
            return r1
        L9:
            boolean r0 = r1 instanceof Ei.InterfaceC1077j
            if (r0 == 0) goto Lf
            r1 = 7
            return r1
        Lf:
            boolean r0 = r1 instanceof Ei.U
            if (r0 == 0) goto L1f
            Ei.U r1 = (Ei.U) r1
            Ei.X r1 = r1.O()
            if (r1 != 0) goto L1d
            r1 = 6
            return r1
        L1d:
            r1 = 5
            return r1
        L1f:
            boolean r0 = r1 instanceof Ei.InterfaceC1088v
            if (r0 == 0) goto L2f
            Ei.v r1 = (Ei.InterfaceC1088v) r1
            Ei.X r1 = r1.O()
            if (r1 != 0) goto L2d
            r1 = 4
            return r1
        L2d:
            r1 = 3
            return r1
        L2f:
            boolean r0 = r1 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L35
            r1 = 2
            return r1
        L35:
            boolean r1 = r1 instanceof Ei.f0
            if (r1 == 0) goto L3b
            r1 = 1
            return r1
        L3b:
            r1 = 0
            return r1
    }

    @Override // java.util.Comparator
    public final int compare(Ei.InterfaceC1078k r2, Ei.InterfaceC1078k r3) {
            r1 = this;
            Ei.k r2 = (Ei.InterfaceC1078k) r2
            Ei.k r3 = (Ei.InterfaceC1078k) r3
            int r1 = a(r3)
            int r0 = a(r2)
            int r1 = r1 - r0
            r0 = 0
            if (r1 == 0) goto L15
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L3e
        L15:
            boolean r1 = p151gj.h.m(r2)
            if (r1 == 0) goto L26
            boolean r1 = p151gj.h.m(r3)
            if (r1 == 0) goto L26
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto L3e
        L26:
            dj.f r1 = r2.getName()
            dj.f r2 = r3.getName()
            java.lang.String r1 = r1.f56905a
            java.lang.String r2 = r2.f56905a
            int r1 = r1.compareTo(r2)
            if (r1 == 0) goto L3d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L3e
        L3d:
            r1 = 0
        L3e:
            if (r1 == 0) goto L45
            int r1 = r1.intValue()
            return r1
        L45:
            return r0
    }
}
