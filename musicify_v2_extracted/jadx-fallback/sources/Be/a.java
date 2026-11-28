package Be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.util.concurrent.Callable<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.SharedPreferences f1288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Boolean f1290c;

    public a(android.content.SharedPreferences r1, java.lang.String r2, java.lang.Boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f1288a = r1
            r0.f1289b = r2
            r0.f1290c = r3
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.Boolean call() throws java.lang.Exception {
            r2 = this;
            java.lang.Boolean r0 = r2.f1290c
            boolean r0 = r0.booleanValue()
            android.content.SharedPreferences r1 = r2.f1288a
            java.lang.String r2 = r2.f1289b
            boolean r2 = r1.getBoolean(r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
