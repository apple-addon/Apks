package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Vi.X f24281a = null;

    static {
            Vi.X r0 = new Vi.X
            r0.<init>()
            Vi.X.f24281a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            uj.o0 r3 = (p426uj.o0) r3
            uj.Y r2 = r3.n0()
            Ei.h r2 = r2.d()
            if (r2 != 0) goto Lf
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        Lf:
            dj.f r3 = r2.getName()
            dj.c r0 = Di.c.f2906f
            dj.d r1 = r0.f56897a
            dj.f r1 = r1.f()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 == 0) goto L2d
            dj.c r2 = p232kj.d.c(r2)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L2d
            r2 = 1
            goto L2e
        L2d:
            r2 = 0
        L2e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
