package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {201}, m = "writeData")
public final class U extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.io.FileOutputStream f9964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.FileOutputStream f9965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.V<java.lang.Object> f9967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9968e;

    public U(K2.V r1, p150gi.c r2) {
            r0 = this;
            r0.f9967d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f9966c = r2
            int r2 = r1.f9968e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f9968e = r2
            K2.V<java.lang.Object> r2 = r1.f9967d
            r0 = 0
            java.lang.Object r1 = r2.c(r0, r1)
            return r1
    }
}
