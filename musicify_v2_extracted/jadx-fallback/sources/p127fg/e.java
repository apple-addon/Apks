package p127fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences.Editor f58155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f58156b;

    public e(android.content.Context r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r1.f58156b = r3
            android.content.Context r2 = r2.getApplicationContext()
            r3 = 0
            java.lang.String r0 = "storeapi_encrypted_keystore"
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r3)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r1.f58155a = r2
            return
    }
}
