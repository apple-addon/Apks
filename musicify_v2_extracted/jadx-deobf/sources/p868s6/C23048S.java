package p868s6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17312D0;
import com.google.android.gms.internal.play_billing.C17316E0;
import com.google.android.gms.internal.play_billing.C17415c2;

/* JADX INFO: renamed from: s6.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23048S {
    /* JADX INFO: renamed from: a */
    public static Bundle m29374a(C17316E0 c17316e0, C17415c2 c17415c2) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", c17316e0.m21833b());
        bundle.putByteArray("REQUEST_PARAMS", c17415c2.m21833b());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static C17316E0 m29375b(Context context, String str) {
        String strValueOf;
        C17312D0 c17312d0M21809t = C17316E0.m21809t();
        c17312d0M21809t.m22112e();
        C17316E0.m21813x((C17316E0) c17312d0M21809t.f55572b);
        c17312d0M21809t.m22112e();
        C17316E0.m21814y((C17316E0) c17312d0M21809t.f55572b);
        String packageName = context.getPackageName();
        c17312d0M21809t.m22112e();
        C17316E0.m21811v((C17316E0) c17312d0M21809t.f55572b, packageName);
        c17312d0M21809t.m22112e();
        C17316E0.m21812w((C17316E0) c17312d0M21809t.f55572b, str);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            int i10 = C17307C.f55387a;
            Log.isLoggable("DelegationApiParamsBuilder", 5);
            strValueOf = null;
        }
        if (strValueOf != null) {
            c17312d0M21809t.m22112e();
            C17316E0.m21810u((C17316E0) c17312d0M21809t.f55572b, strValueOf);
        }
        return (C17316E0) c17312d0M21809t.m22110b();
    }
}
