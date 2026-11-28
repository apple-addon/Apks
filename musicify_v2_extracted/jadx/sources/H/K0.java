package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 extends kotlin.jvm.internal.n implements p308oi.l<O1.l, O1.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K0(p308oi.l<? super Integer, Integer> lVar) {
        super(1);
        this.f5637a = lVar;
    }

    @Override // p308oi.l
    public final O1.j invoke(O1.l lVar) {
        return new O1.j((((long) this.f5637a.invoke(Integer.valueOf((int) (lVar.f14406a & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32));
    }
}
