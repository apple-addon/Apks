package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f4 implements java.util.concurrent.Callable<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.c4 f17836b;

    public f4(Re.c4 r1, Re.k4 r2) {
            r0 = this;
            r0.<init>()
            r0.f17835a = r2
            r0.f17836b = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.String call() throws java.lang.Exception {
            r4 = this;
            Re.k4 r0 = r4.f17835a
            java.lang.String r1 = r0.f17942a
            p283ne.C5538m.h(r1)
            Re.c4 r4 = r4.f17836b
            Re.y1 r1 = r4.M(r1)
            Re.y1$a r2 = Re.C2007y1.a.zzb
            boolean r1 = r1.i(r2)
            if (r1 == 0) goto L2d
            r1 = 100
            java.lang.String r3 = r0.f17938W
            Re.y1 r1 = Re.C2007y1.c(r1, r3)
            boolean r1 = r1.i(r2)
            if (r1 != 0) goto L24
            goto L2d
        L24:
            Re.P r4 = r4.e(r0)
            java.lang.String r4 = r4.g()
            return r4
        L2d:
            Re.m0 r4 = r4.j()
            java.lang.String r0 = "Analytics storage consent denied. Returning null app instance id"
            Re.o0 r4 = r4.f17987H
            r4.b(r0)
            r4 = 0
            return r4
    }
}
