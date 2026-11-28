package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Z {
    public static final <T> Qj.t0<T> a(Qj.InterfaceC1832g<? extends T> r7, int r8) {
            Pj.h$a r0 = Pj.h.f15541p
            r0.getClass()
            int r0 = Pj.h.a.f15543b
            if (r8 >= r0) goto La
            goto Lb
        La:
            r0 = r8
        Lb:
            int r0 = r0 - r8
            boolean r1 = r7 instanceof Rj.g
            if (r1 == 0) goto L3b
            r1 = r7
            Rj.g r1 = (Rj.g) r1
            Qj.g r2 = r1.i()
            if (r2 == 0) goto L3b
            Qj.t0 r7 = new Qj.t0
            r3 = -3
            Pj.a r4 = r1.f18476c
            int r5 = r1.f18475b
            if (r5 == r3) goto L29
            r3 = -2
            if (r5 == r3) goto L29
            if (r5 == 0) goto L29
            r0 = r5
            goto L35
        L29:
            Pj.a r3 = Pj.a.SUSPEND
            r6 = 0
            if (r4 != r3) goto L32
            if (r5 != 0) goto L35
        L30:
            r0 = r6
            goto L35
        L32:
            if (r8 != 0) goto L30
            r0 = 1
        L35:
            ei.e r8 = r1.f18474a
            r7.<init>(r0, r4, r2, r8)
            return r7
        L3b:
            Qj.t0 r8 = new Qj.t0
            Pj.a r1 = Pj.a.SUSPEND
            ei.f r2 = p108ei.f.f57341a
            r8.<init>(r0, r1, r7, r2)
            return r8
    }
}
