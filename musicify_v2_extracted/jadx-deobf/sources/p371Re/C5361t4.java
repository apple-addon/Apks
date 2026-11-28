package p371Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: renamed from: Re.t4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5361t4 {

    /* JADX INFO: renamed from: a */
    public final C5198R0 f18372a;

    public C5361t4(C5198R0 c5198r0) {
        this.f18372a = c5198r0;
    }

    /* JADX INFO: renamed from: a */
    public final void m7961a(String str, Bundle bundle) {
        String string;
        C5198R0 c5198r0 = this.f18372a;
        C5184O0 c5184o0 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.mo7517g();
        if (c5198r0.m7588i()) {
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
        C5381x0 c5381x0 = c5198r0.f17825h;
        C5198R0.m7583g(c5381x0);
        c5381x0.f18429Z.m7414b(string);
        C5198R0.m7583g(c5381x0);
        c5198r0.f17800H.getClass();
        c5381x0.f18430a0.m8000b(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7962b() {
        C5381x0 c5381x0 = this.f18372a.f17825h;
        C5198R0.m7583g(c5381x0);
        return c5381x0.f18430a0.m7999a() > 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7963c() {
        if (!m7962b()) {
            return false;
        }
        C5198R0 c5198r0 = this.f18372a;
        c5198r0.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5381x0 c5381x0 = c5198r0.f17825h;
        C5198R0.m7583g(c5381x0);
        return jCurrentTimeMillis - c5381x0.f18430a0.m7999a() > c5198r0.f17823g.m7741n(null, C5153I.f17591h0);
    }
}
