package p371Re;

import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C16930A;
import com.google.android.gms.internal.measurement.C17252t1;
import ne.C20856m;
import p108F.C1199a;
import p108F.C1228w;

/* JADX INFO: renamed from: Re.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5159J0 extends C1228w<String, C16930A> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5144G0 f17663g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5159J0(C5144G0 c5144g0) {
        super(20);
        this.f17663g = c5144g0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p108F.C1228w
    /* JADX INFO: renamed from: a */
    public final C16930A mo2133a(String str) throws Throwable {
        String str2 = str;
        C20856m.m27424e(str2);
        C5144G0 c5144g0 = this.f17663g;
        boolean zM7745r = c5144g0.f18376a.f17823g.m7745r(null, C5153I.f17610n1);
        C5159J0 c5159j0 = c5144g0.f17490k;
        if (zM7745r) {
            c5144g0.m7639m();
            C20856m.m27424e(str2);
            C5338q c5338qM7838i0 = c5144g0.m7605i().m7838i0(str2);
            if (c5338qM7838i0 == null) {
                return null;
            }
            c5144g0.mo7589j().f18220H.m7867a(str2, "Populate EES config from database on cache miss. appId");
            c5144g0.m7449v(str2, c5144g0.m7447t(str2, c5338qM7838i0.f18296a));
            return (C16930A) c5159j0.m2140h().get(str2);
        }
        c5144g0.m7639m();
        C20856m.m27424e(str2);
        if (!TextUtils.isEmpty(str2)) {
            C1199a c1199a = c5144g0.f17488h;
            C17252t1 c17252t1 = (C17252t1) c1199a.get(str2);
            if (c17252t1 != null && c17252t1.m21710t() != 0) {
                if (!c1199a.containsKey(str2) || c1199a.get(str2) == 0) {
                    c5144g0.m7443G(str2);
                } else {
                    c5144g0.m7449v(str2, (C17252t1) c1199a.get(str2));
                }
                return (C16930A) c5159j0.m2140h().get(str2);
            }
        }
        return null;
    }
}
