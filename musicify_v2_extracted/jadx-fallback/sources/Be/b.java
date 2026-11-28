package Be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements java.util.concurrent.Callable<java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.SharedPreferences f1291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f1293c;

    public b(android.content.SharedPreferences r1, java.lang.String r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.f1291a = r1
            r0.f1292b = r2
            r0.f1293c = r3
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.Integer call() throws java.lang.Exception {
            r2 = this;
            java.lang.Integer r0 = r2.f1293c
            int r0 = r0.intValue()
            android.content.SharedPreferences r1 = r2.f1291a
            java.lang.String r2 = r2.f1292b
            int r2 = r1.getInt(r2, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
