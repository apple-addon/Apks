package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {348}, m = "writeData$datastore_core_release")
public final class I extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.D f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9920d;

    public I(K2.C1585m r1, p150gi.c r2) {
            r0 = this;
            r0.f9919c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f9918b = r3
            int r3 = r2.f9920d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f9920d = r3
            r3 = 0
            K2.m<java.lang.Object> r0 = r2.f9919c
            r1 = 0
            java.lang.Object r2 = r0.j(r1, r3, r2)
            return r2
    }
}
