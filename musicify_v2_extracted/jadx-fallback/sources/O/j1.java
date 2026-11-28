package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements O.B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14069a;

    public j1(O.m1 r1) {
            r0 = this;
            r0.<init>()
            r0.f14069a = r1
            return
    }

    @Override // O.B0
    public final long a(long r3) {
            r2 = this;
            O.m1 r2 = r2.f14069a
            O.O0 r0 = r2.f14100k
            r1 = 1
            long r2 = r2.c(r0, r3, r1)
            return r2
    }

    @Override // O.B0
    public final long b(int r3, long r4) {
            r2 = this;
            O.m1 r2 = r2.f14069a
            r2.f14099j = r3
            K.X0 r0 = r2.f14091b
            if (r0 == 0) goto L21
            O.e1 r1 = r2.f14090a
            boolean r1 = r1.d()
            if (r1 != 0) goto L18
            O.e1 r1 = r2.f14090a
            boolean r1 = r1.c()
            if (r1 == 0) goto L21
        L18:
            int r3 = r2.f14099j
            O.g1 r2 = r2.f14101m
            long r2 = r0.h(r4, r3, r2)
            return r2
        L21:
            O.O0 r0 = r2.f14100k
            long r2 = r2.c(r0, r4, r3)
            return r2
    }
}
