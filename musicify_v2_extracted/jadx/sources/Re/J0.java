package Re;

import F.C1093a;
import F.C1114w;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4693t1;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J0 extends C1114w<String, com.google.android.gms.internal.measurement.A> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G0 f17439g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(G0 g10) {
        super(20);
        this.f17439g = g10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // F.C1114w
    public final com.google.android.gms.internal.measurement.A a(String str) throws Throwable {
        String str2 = str;
        C5538m.e(str2);
        G0 g10 = this.f17439g;
        boolean zR = g10.f18141a.f17595g.r(null, I.f17388n1);
        J0 j10 = g10.f17270k;
        if (zR) {
            g10.m();
            C5538m.e(str2);
            C1966q c1966qI0 = g10.i().i0(str2);
            if (c1966qI0 == null) {
                return null;
            }
            g10.j().f17987H.a(str2, "Populate EES config from database on cache miss. appId");
            g10.v(str2, g10.t(str2, c1966qI0.f18061a));
            return (com.google.android.gms.internal.measurement.A) j10.h().get(str2);
        }
        g10.m();
        C5538m.e(str2);
        if (!TextUtils.isEmpty(str2)) {
            C1093a c1093a = g10.f17268h;
            C4693t1 c4693t1 = (C4693t1) c1093a.get(str2);
            if (c4693t1 != null && c4693t1.t() != 0) {
                if (!c1093a.containsKey(str2) || c1093a.get(str2) == 0) {
                    g10.G(str2);
                } else {
                    g10.v(str2, (C4693t1) c1093a.get(str2));
                }
                return (com.google.android.gms.internal.measurement.A) j10.h().get(str2);
            }
        }
        return null;
    }
}
