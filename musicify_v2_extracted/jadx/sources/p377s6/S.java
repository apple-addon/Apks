package p377s6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4751c2;
import com.google.android.gms.internal.play_billing.D0;
import com.google.android.gms.internal.play_billing.E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    public static Bundle a(E0 e10, C4751c2 c4751c2) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", e10.b());
        bundle.putByteArray("REQUEST_PARAMS", c4751c2.b());
        return bundle;
    }

    public static E0 b(Context context, String str) {
        String strValueOf;
        D0 d0T = E0.t();
        d0T.e();
        E0.x((E0) d0T.f54127b);
        d0T.e();
        E0.y((E0) d0T.f54127b);
        String packageName = context.getPackageName();
        d0T.e();
        E0.v((E0) d0T.f54127b, packageName);
        d0T.e();
        E0.w((E0) d0T.f54127b, str);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            int i10 = C.f53942a;
            Log.isLoggable("DelegationApiParamsBuilder", 5);
            strValueOf = null;
        }
        if (strValueOf != null) {
            d0T.e();
            E0.u((E0) d0T.f54127b, strValueOf);
        }
        return (E0) d0T.b();
    }
}
