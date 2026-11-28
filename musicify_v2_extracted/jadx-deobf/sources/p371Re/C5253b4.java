package p371Re;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17252t1;

/* JADX INFO: renamed from: Re.b4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5253b4 extends C5211T3 {
    /* JADX INFO: renamed from: o */
    public static boolean m7645o(String str) {
        String strM7600a = C5153I.f17622t.m7600a(null);
        if (TextUtils.isEmpty(strM7600a)) {
            return false;
        }
        for (String str2 : strM7600a.split(",")) {
            if (str.equalsIgnoreCase(str2.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7646m(String str, String str2) {
        C5188P c5188pM7837h0;
        C17252t1 c17252t1M7453z = m7606l().m7453z(str);
        if (c17252t1M7453z == null || (c5188pM7837h0 = m7605i().m7837h0(str)) == null) {
            return false;
        }
        if ((c17252t1M7453z.m21708N() && c17252t1M7453z.m21699E().m21751t() == 100) || m7965e().m7916k0(str, c5188pM7837h0.m7562l())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && Math.abs(str2.hashCode() % 100) < c17252t1M7453z.m21699E().m21751t();
    }

    /* JADX INFO: renamed from: n */
    public final String m7647n(String str) {
        String strM7440D = m7606l().m7440D(str);
        if (TextUtils.isEmpty(strM7440D)) {
            return C5153I.f17618r.m7600a(null);
        }
        Uri uri = Uri.parse(C5153I.f17618r.m7600a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strM7440D + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
