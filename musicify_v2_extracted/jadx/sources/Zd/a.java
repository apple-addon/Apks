package Zd;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.dynamite.DynamiteModule;
import p206je.C5158e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class a extends p227ke.f<GoogleSignInOptions> {
    public static int l = 1;

    public final synchronized int e() {
        int i10;
        try {
            i10 = l;
            if (i10 == 1) {
                Context context = this.f62867a;
                C5158e c5158e = C5158e.f61153d;
                int iB = c5158e.b(context, 12451000);
                if (iB == 0) {
                    i10 = 4;
                    l = 4;
                } else if (c5158e.a(iB, context, null) != null || DynamiteModule.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    l = 2;
                } else {
                    i10 = 3;
                    l = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }
}
