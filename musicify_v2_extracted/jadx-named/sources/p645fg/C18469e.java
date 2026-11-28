package p645fg;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: fg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18469e {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences.Editor f59703a;

    /* JADX INFO: renamed from: b */
    public final String f59704b;

    public C18469e(Context context, String str) {
        this.f59704b = str;
        this.f59703a = context.getApplicationContext().getSharedPreferences("storeapi_encrypted_keystore", 0).edit();
    }
}
