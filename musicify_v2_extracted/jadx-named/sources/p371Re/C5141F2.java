package p371Re;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.C16931A0;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ne.C20856m;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.F2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5141F2 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: c */
    public volatile C5131D2 f17466c;

    /* JADX INFO: renamed from: d */
    public volatile C5131D2 f17467d;

    /* JADX INFO: renamed from: e */
    public C5131D2 f17468e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f17469f;

    /* JADX INFO: renamed from: g */
    public C16931A0 f17470g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f17471h;

    /* JADX INFO: renamed from: j */
    public volatile C5131D2 f17472j;

    /* JADX INFO: renamed from: k */
    public C5131D2 f17473k;

    /* JADX INFO: renamed from: l */
    public boolean f17474l;

    /* JADX INFO: renamed from: x */
    public final Object f17475x;

    public C5141F2(C5198R0 c5198r0) {
        super(c5198r0);
        this.f17475x = new Object();
        this.f17469f = new ConcurrentHashMap();
    }

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final C5131D2 m7428p(boolean z10) {
        m7749n();
        mo7517g();
        if (!z10) {
            return this.f17468e;
        }
        C5131D2 c5131d2 = this.f17468e;
        return c5131d2 != null ? c5131d2 : this.f17473k;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX INFO: renamed from: q */
    public final void m7429q(C5131D2 c5131d2, C5131D2 c5131d3, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        long j11;
        long j12;
        mo7517g();
        boolean z12 = false;
        if (c5131d3 != null) {
            if (c5131d3.f17446c == c5131d2.f17446c && Objects.equals(c5131d3.f17445b, c5131d2.f17445b) && Objects.equals(c5131d3.f17444a, c5131d2.f17444a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z10 && this.f17468e != null) {
            z12 = true;
        }
        boolean z13 = c5131d2.f17448e;
        C5198R0 c5198r0 = this.f18376a;
        if (z11) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            C5331o4.m7891z(c5131d2, bundle2, true);
            if (c5131d3 != null) {
                String str = c5131d3.f17444a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = c5131d3.f17445b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", c5131d3.f17446c);
            }
            if (z12) {
                C5152H3 c5152h3 = m7520l().f17412f;
                j11 = 0;
                long j13 = j10 - c5152h3.f17514b;
                c5152h3.f17514b = j10;
                if (j13 > 0) {
                    m7965e().m7892C(bundle2, j13);
                }
            } else {
                j11 = 0;
            }
            if (!c5198r0.f17823g.m7747t()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = z13 ? "app" : "auto";
            c5198r0.f17800H.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z13) {
                long j14 = c5131d2.f17449f;
                if (j14 != j11) {
                    j12 = j14;
                } else {
                    j12 = jCurrentTimeMillis;
                }
            } else {
                j12 = jCurrentTimeMillis;
            }
            m7518h().m7470p(j12, bundle2, str3, "_vs");
        }
        if (z12) {
            m7430r(this.f17468e, true, j10);
        }
        this.f17468e = c5131d2;
        if (z13) {
            this.f17473k = c5131d2;
        }
        C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
        c5166k2M3998d.m7494t(new RunnableC5270e3(c5166k2M3998d, c5131d2));
    }

    /* JADX INFO: renamed from: r */
    public final void m7430r(C5131D2 c5131d2, boolean z10, long j10) {
        C5198R0 c5198r0 = this.f18376a;
        C5374w c5374w = c5198r0.f17803Q;
        C5198R0.m7581d(c5374w);
        c5198r0.f17800H.getClass();
        c5374w.m7972m(SystemClock.elapsedRealtime());
        if (!m7520l().f17412f.m7456a(j10, c5131d2 != null && c5131d2.f17447d, z10) || c5131d2 == null) {
            return;
        }
        c5131d2.f17447d = false;
    }

    /* JADX INFO: renamed from: s */
    public final void m7431s(C16931A0 c16931a0, Bundle bundle) {
        Bundle bundle2;
        if (!this.f18376a.f17823g.m7747t() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f17469f.put(Integer.valueOf(c16931a0.f54824a), new C5131D2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX INFO: renamed from: t */
    public final void m7432t(String str, C5131D2 c5131d2, boolean z10) {
        C5131D2 c5131d3;
        C5131D2 c5131d4 = this.f17466c == null ? this.f17467d : this.f17466c;
        if (c5131d2.f17445b == null) {
            c5131d3 = new C5131D2(c5131d2.f17444a, str != null ? m7433u(str) : null, c5131d2.f17446c, c5131d2.f17448e, c5131d2.f17449f);
        } else {
            c5131d3 = c5131d2;
        }
        this.f17467d = this.f17466c;
        this.f17466c = c5131d3;
        this.f18376a.f17800H.getClass();
        mo7590k().m7526r(new RunnableC5151H2(this, c5131d3, c5131d4, SystemClock.elapsedRealtime(), z10));
    }

    /* JADX INFO: renamed from: u */
    public final String m7433u(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        int length = str2.length();
        C5198R0 c5198r0 = this.f18376a;
        c5198r0.f17823g.getClass();
        if (length <= 500) {
            return str2;
        }
        c5198r0.f17823g.getClass();
        return str2.substring(0, 500);
    }

    /* JADX INFO: renamed from: v */
    public final C5131D2 m7434v(C16931A0 c16931a0) {
        C20856m.m27427h(c16931a0);
        C5131D2 c5131d2 = (C5131D2) this.f17469f.get(Integer.valueOf(c16931a0.f54824a));
        if (c5131d2 == null) {
            C5131D2 c5131d3 = new C5131D2(null, m7433u(c16931a0.f54825b), m7965e().m7924r0());
            this.f17469f.put(Integer.valueOf(c16931a0.f54824a), c5131d3);
            c5131d2 = c5131d3;
        }
        return this.f17472j != null ? this.f17472j : c5131d2;
    }
}
