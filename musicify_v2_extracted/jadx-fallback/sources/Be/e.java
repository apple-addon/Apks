package Be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements java.util.concurrent.Callable<android.content.SharedPreferences> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f1300a;

    public e(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f1300a = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ android.content.SharedPreferences call() throws java.lang.Exception {
            r2 = this;
            java.lang.String r0 = "google_sdk_flags"
            r1 = 0
            android.content.Context r2 = r2.f1300a
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r1)
            return r2
    }
}
