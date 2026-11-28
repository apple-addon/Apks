package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2952z extends kotlin.jvm.internal.n implements p308oi.a<C.b<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.G<Object> f32883a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2952z(T4.G<Object> g10) {
        super(0);
        this.f32883a = g10;
    }

    @Override // p308oi.a
    public final C.b<Object> invoke() {
        C c10 = (C) p042bi.v.d0(this.f32883a.f20850b.f32710a.f32778a.b());
        if (c10 == null || !(c10 instanceof C.b)) {
            return null;
        }
        C.b<Object> bVar = (C.b) c10;
        if (bVar.f32459a == T4.D.REFRESH) {
            return bVar;
        }
        return null;
    }
}
