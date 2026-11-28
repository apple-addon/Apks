package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.p<O1.l, O1.l, I.E<O1.l>> f5743b;

    /* JADX WARN: Multi-variable type inference failed */
    public b1(boolean z10, p308oi.p<? super O1.l, ? super O1.l, ? extends I.E<O1.l>> pVar) {
        this.f5742a = z10;
        this.f5743b = pVar;
    }

    @Override // H.a1
    public final boolean a() {
        return this.f5742a;
    }

    @Override // H.a1
    public final I.E<O1.l> b(long j10, long j11) {
        return this.f5743b.invoke(new O1.l(j10), new O1.l(j11));
    }
}
