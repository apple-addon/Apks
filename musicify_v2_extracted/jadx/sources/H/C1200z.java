package H;

import p506z0.D1;

/* JADX INFO: renamed from: H.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1200z extends kotlin.jvm.internal.n implements p308oi.l<Integer, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r<Object> f5909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Integer> f5910b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1200z(r<Object> rVar, p308oi.l<? super Integer, Integer> lVar) {
        super(1);
        this.f5909a = rVar;
        this.f5910b = lVar;
    }

    @Override // p308oi.l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        r<Object> rVar = this.f5909a;
        D1<O1.l> d1D = rVar.f5858e.d(rVar.f5854a.f6561d.getValue());
        long j10 = d1D != null ? d1D.getValue().f14406a : 0L;
        long j11 = iIntValue;
        return this.f5910b.invoke(Integer.valueOf((-((int) (rVar.f5855b.a((j11 << 32) | (j11 & 4294967295L), j10, O1.n.Ltr) & 4294967295L))) + ((int) (j10 & 4294967295L))));
    }
}
