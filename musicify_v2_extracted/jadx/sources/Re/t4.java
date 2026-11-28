package Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f18137a;

    public t4(R0 r10) {
        this.f18137a = r10;
    }

    public final void a(String str, Bundle bundle) {
        String string;
        R0 r10 = this.f18137a;
        O0 o10 = r10.f17601k;
        R0.h(o10);
        o10.g();
        if (r10.i()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C2001x0 c2001x0 = r10.f17597h;
        R0.g(c2001x0);
        c2001x0.f18194Z.b(string);
        R0.g(c2001x0);
        r10.f17572H.getClass();
        c2001x0.f18195a0.b(System.currentTimeMillis());
    }

    public final boolean b() {
        C2001x0 c2001x0 = this.f18137a.f17597h;
        R0.g(c2001x0);
        return c2001x0.f18195a0.a() > 0;
    }

    public final boolean c() {
        if (!b()) {
            return false;
        }
        R0 r10 = this.f18137a;
        r10.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2001x0 c2001x0 = r10.f17597h;
        R0.g(c2001x0);
        return jCurrentTimeMillis - c2001x0.f18195a0.a() > r10.f17595g.n(null, I.f17370h0);
    }
}
