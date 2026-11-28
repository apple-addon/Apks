package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F0 extends kotlin.jvm.internal.n implements p308oi.l<O1.l, O1.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5608a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F0(p308oi.l<? super Integer, Integer> lVar) {
        super(1);
        this.f5608a = lVar;
    }

    @Override // p308oi.l
    public final O1.j invoke(O1.l lVar) {
        return new O1.j((((long) this.f5608a.invoke(Integer.valueOf((int) (lVar.f14406a >> 32))).intValue()) << 32) | (((long) 0) & 4294967295L));
    }
}
