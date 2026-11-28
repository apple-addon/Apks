package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34319b;

    public /* synthetic */ N(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f34318a = r2
            r0.f34319b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f34318a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            m1.A r2 = (p252m1.A) r2
            z0.t0 r1 = r1.f34319b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            o0.o$a r2 = (o0.o.a) r2
            boolean r0 = r2.f66418c
            if (r0 == 0) goto L18
            z1.c r2 = r2.f66417b
            goto L1a
        L18:
            z1.c r2 = r2.f66416a
        L1a:
            z0.t0 r1 = r1.f34319b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
