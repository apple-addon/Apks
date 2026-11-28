package Re;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4693t1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends T3 {
    public static boolean o(String str) {
        String strA = I.f17400t.a(null);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        for (String str2 : strA.split(",")) {
            if (str.equalsIgnoreCase(str2.trim())) {
                return true;
            }
        }
        return false;
    }

    public final boolean m(String str, String str2) {
        P pH0;
        C4693t1 c4693t1Z = l().z(str);
        if (c4693t1Z == null || (pH0 = i().h0(str)) == null) {
            return false;
        }
        if ((c4693t1Z.N() && c4693t1Z.E().t() == 100) || e().k0(str, pH0.l())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && Math.abs(str2.hashCode() % 100) < c4693t1Z.E().t();
    }

    public final String n(String str) {
        String strD = l().D(str);
        if (TextUtils.isEmpty(strD)) {
            return I.f17396r.a(null);
        }
        Uri uri = Uri.parse(I.f17396r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strD + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
