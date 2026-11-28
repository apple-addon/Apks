package H;

/* JADX INFO: renamed from: H.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1188t extends kotlin.jvm.internal.n implements p308oi.l<Integer, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r<Object> f5884b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1188t(r rVar, p308oi.l lVar) {
        super(1);
        this.f5883a = lVar;
        this.f5884b = rVar;
    }

    @Override // p308oi.l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        long j10 = iIntValue;
        long j11 = (j10 & 4294967295L) | (j10 << 32);
        r<Object> rVar = this.f5884b;
        return this.f5883a.invoke(Integer.valueOf((-((int) (r.g(rVar, j11, r.h(rVar)) >> 32))) - iIntValue));
    }
}
