package Be;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f1301a;

    public static SharedPreferences a(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (f1301a == null) {
                    f1301a = (SharedPreferences) Ke.c.a(new e(context));
                }
                sharedPreferences = f1301a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sharedPreferences;
    }
}
