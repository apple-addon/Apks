package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.E f74371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ej.h.d f74372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p348qj.EnumC6240c f74373c;

    public A(p348qj.E r1, ej.h.d r2, p348qj.EnumC6240c r3) {
            r0 = this;
            r0.<init>()
            r0.f74371a = r1
            r0.f74372b = r2
            r0.f74373c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            qj.E r0 = r3.f74371a
            qj.n r1 = r0.f74386a
            Ei.k r1 = r1.f74463c
            qj.H r1 = r0.a(r1)
            if (r1 == 0) goto L1b
            qj.n r0 = r0.f74386a
            qj.l r0 = r0.f74461a
            qj.d<Fi.b, ij.g<?>> r0 = r0.f74445e
            ej.h$d r2 = r3.f74372b
            qj.c r3 = r3.f74373c
            java.util.List r3 = r0.h(r1, r2, r3)
            goto L1c
        L1b:
            r3 = 0
        L1c:
            if (r3 != 0) goto L20
            bi.x r3 = p042bi.x.f36258a
        L20:
            return r3
    }
}
