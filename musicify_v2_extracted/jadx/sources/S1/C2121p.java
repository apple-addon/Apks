package S1;

/* JADX INFO: renamed from: S1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2121p extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f19071b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2121p(L l, S s10) {
        super(1);
        this.f19070a = l;
        this.f19071b = s10;
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S s10) {
        L l = this.f19070a;
        l.setPositionProvider(this.f19071b);
        l.o();
        return new C2120o(0);
    }
}
