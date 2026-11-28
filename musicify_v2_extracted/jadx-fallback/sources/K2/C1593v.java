package K2;

/* JADX INFO: renamed from: K2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
public final class C1593v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K2.C1585m f10110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K2.k0 f10111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10115f;

    public C1593v(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1593v> r2) {
            r0 = this;
            r0.f10114e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f10113d = r2
            int r2 = r1.f10115f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f10115f = r2
            K2.m<java.lang.Object> r2 = r1.f10114e
            r0 = 0
            java.lang.Object r1 = K2.C1585m.e(r2, r0, r1)
            return r1
    }
}
