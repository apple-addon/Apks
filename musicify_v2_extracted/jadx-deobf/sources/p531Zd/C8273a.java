package p531Zd;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.dynamite.DynamiteModule;
import je.C19515e;
import ke.AbstractC19925f;

/* JADX INFO: renamed from: Zd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C8273a extends AbstractC19925f<GoogleSignInOptions> {

    /* JADX INFO: renamed from: l */
    public static int f28734l = 1;

    /* JADX INFO: renamed from: e */
    public final synchronized int m10811e() {
        int i10;
        try {
            i10 = f28734l;
            if (i10 == 1) {
                Context context = this.f64483a;
                C19515e c19515e = C19515e.f62742d;
                int iM25890b = c19515e.m25890b(context, 12451000);
                if (iM25890b == 0) {
                    i10 = 4;
                    f28734l = 4;
                } else if (c19515e.m25889a(iM25890b, context, null) != null || DynamiteModule.m20354a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    f28734l = 2;
                } else {
                    i10 = 3;
                    f28734l = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }
}
