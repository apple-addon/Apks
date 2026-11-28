package H;

/* JADX INFO: renamed from: H.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1190u extends kotlin.jvm.internal.n implements p308oi.l<Integer, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r<Object> f5888b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1190u(r rVar, p308oi.l lVar) {
        super(1);
        this.f5887a = lVar;
        this.f5888b = rVar;
    }

    @Override // p308oi.l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        r<Object> rVar = this.f5888b;
        long j10 = iIntValue;
        return this.f5887a.invoke(Integer.valueOf(((int) (r.h(rVar) & 4294967295L)) - ((int) (r.g(rVar, (j10 & 4294967295L) | (j10 << 32), r.h(rVar)) & 4294967295L))));
    }
}
