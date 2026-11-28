package p127fg;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences.Editor f58155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58156b;

    public e(Context context, String str) {
        this.f58156b = str;
        this.f58155a = context.getApplicationContext().getSharedPreferences("storeapi_encrypted_keystore", 0).edit();
    }
}
