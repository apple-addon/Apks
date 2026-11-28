package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements H.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.p<O1.l, O1.l, I.E<O1.l>> f5743b;

    public b1(boolean r1, p308oi.p<? super O1.l, ? super O1.l, ? extends I.E<O1.l>> r2) {
            r0 = this;
            r0.<init>()
            r0.f5742a = r1
            r0.f5743b = r2
            return
    }

    @Override // H.a1
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f5742a
            return r0
    }

    @Override // H.a1
    public final I.E<O1.l> b(long r2, long r4) {
            r1 = this;
            O1.l r0 = new O1.l
            r0.<init>(r2)
            O1.l r2 = new O1.l
            r2.<init>(r4)
            oi.p<O1.l, O1.l, I.E<O1.l>> r1 = r1.f5743b
            java.lang.Object r1 = r1.invoke(r0, r2)
            I.E r1 = (I.E) r1
            return r1
    }
}
