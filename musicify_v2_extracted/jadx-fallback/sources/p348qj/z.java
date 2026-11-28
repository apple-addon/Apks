package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.E f74494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f74495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Yi.m f74496c;

    public z(p348qj.E r1, boolean r2, Yi.m r3) {
            r0 = this;
            r0.<init>()
            r0.f74494a = r1
            r0.f74495b = r2
            r0.f74496c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            qj.E r0 = r3.f74494a
            qj.n r1 = r0.f74386a
            Ei.k r1 = r1.f74463c
            qj.H r1 = r0.a(r1)
            if (r1 == 0) goto L32
            boolean r2 = r3.f74495b
            Yi.m r3 = r3.f74496c
            qj.n r0 = r0.f74386a
            if (r2 == 0) goto L23
            qj.l r0 = r0.f74461a
            qj.d<Fi.b, ij.g<?>> r0 = r0.f74445e
            java.util.List r3 = r0.c(r1, r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            goto L33
        L23:
            qj.l r0 = r0.f74461a
            qj.d<Fi.b, ij.g<?>> r0 = r0.f74445e
            java.util.List r3 = r0.b(r1, r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            goto L33
        L32:
            r3 = 0
        L33:
            if (r3 != 0) goto L37
            bi.x r3 = p042bi.x.f36258a
        L37:
            return r3
    }
}
