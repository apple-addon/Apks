package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
public final class L<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f9929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.FileInputStream f9930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.M<T> f9932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9933e;

    public L(K2.M r1, p150gi.c r2) {
            r0 = this;
            r0.f9932d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f9931c = r2
            int r2 = r1.f9933e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f9933e = r2
            K2.M<T> r2 = r1.f9932d
            java.lang.Object r1 = K2.M.f(r2, r1)
            return r1
    }
}
