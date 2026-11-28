package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.O f6681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.O.a f6682b;

    public U(I.O r1, I.O.a r2) {
            r0 = this;
            r0.<init>()
            r0.f6681a = r1
            r0.f6682b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            I.O r0 = r1.f6681a
            B0.c<I.O$a<?, ?>> r0 = r0.f6638a
            I.O$a r1 = r1.f6682b
            r0.s(r1)
            return
    }
}
