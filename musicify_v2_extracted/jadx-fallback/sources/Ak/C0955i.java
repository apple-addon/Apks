package Ak;

/* JADX INFO: renamed from: Ak.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0955i implements Ak.InterfaceC0951e<java.lang.Object, Ak.InterfaceC0950d<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.reflect.Type f653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.Executor f654b;

    public C0955i(java.lang.reflect.Type r1, java.util.concurrent.Executor r2) {
            r0 = this;
            r0.<init>()
            r0.f653a = r1
            r0.f654b = r2
            return
    }

    @Override // Ak.InterfaceC0951e
    public final java.lang.reflect.Type a() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f653a
            return r0
    }

    @Override // Ak.InterfaceC0951e
    public final java.lang.Object b(Ak.v r2) {
            r1 = this;
            java.util.concurrent.Executor r1 = r1.f654b
            if (r1 != 0) goto L5
            return r2
        L5:
            Ak.l$a r0 = new Ak.l$a
            r0.<init>(r1, r2)
            return r0
    }
}
