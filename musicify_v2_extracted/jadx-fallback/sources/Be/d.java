package Be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements java.util.concurrent.Callable<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.SharedPreferences f1297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1299c;

    public d(android.content.SharedPreferences r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f1297a = r1
            r0.f1298b = r2
            r0.f1299c = r3
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.String call() throws java.lang.Exception {
            r2 = this;
            java.lang.String r0 = r2.f1298b
            java.lang.String r1 = r2.f1299c
            android.content.SharedPreferences r2 = r2.f1297a
            java.lang.String r2 = r2.getString(r0, r1)
            return r2
    }
}
