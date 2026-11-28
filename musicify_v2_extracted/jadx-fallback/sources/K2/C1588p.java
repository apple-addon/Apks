package K2;

/* JADX INFO: renamed from: K2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
public final class C1588p extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K2.C1585m f10081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f10082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10085e;

    public C1588p(K2.C1585m r1, p150gi.c r2) {
            r0 = this;
            r0.f10084d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f10083c = r2
            int r2 = r1.f10085e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f10085e = r2
            K2.m<java.lang.Object> r2 = r1.f10084d
            java.lang.Object r1 = K2.C1585m.b(r2, r1)
            return r1
    }
}
