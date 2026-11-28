package p036Be;

import android.content.Context;
import android.content.SharedPreferences;
import p227Ke.C3294c;

/* JADX INFO: renamed from: Be.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0378f {

    /* JADX INFO: renamed from: a */
    public static SharedPreferences f1284a;

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m649a(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (f1284a == null) {
                    f1284a = (SharedPreferences) C3294c.m5173a(new CallableC0377e(context));
                }
                sharedPreferences = f1284a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sharedPreferences;
    }
}
