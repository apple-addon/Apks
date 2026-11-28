package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 extends kotlin.jvm.internal.n implements p308oi.l<O1.l, O1.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5599a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public D0(p308oi.l<? super Integer, Integer> lVar) {
        super(1);
        this.f5599a = lVar;
    }

    @Override // p308oi.l
    public final O1.l invoke(O1.l lVar) {
        long j10 = lVar.f14406a;
        return new O1.l((((long) this.f5599a.invoke(Integer.valueOf((int) (j10 >> 32))).intValue()) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L));
    }
}
