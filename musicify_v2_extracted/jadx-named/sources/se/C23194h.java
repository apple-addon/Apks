package se;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import je.C19519i;
import je.C19520j;
import p899ue.C23513b;
import p899ue.C23514c;

/* JADX INFO: renamed from: se.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23194h {
    /* JADX INFO: renamed from: a */
    public static boolean m29491a(Context context, int i10) {
        if (m29492b(i10, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                C19520j c19520jM25893a = C19520j.m25893a(context);
                c19520jM25893a.getClass();
                return packageInfo != null && (C19520j.m25894c(packageInfo, false) || (C19520j.m25894c(packageInfo, true) && C19519i.m25891a(c19520jM25893a.f62751a)));
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("UidVerifier", 3);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29492b(int i10, Context context, String str) {
        C23513b c23513bM29838a = C23514c.m29838a(context);
        c23513bM29838a.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) c23513bM29838a.f78631a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i10, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
