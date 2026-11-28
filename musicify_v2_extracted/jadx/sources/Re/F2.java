package Re;

import J3.C1344j;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F2 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile D2 f17247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile D2 f17248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D2 f17249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f17250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.A0 f17251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f17252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile D2 f17253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D2 f17254k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f17255x;

    public F2(R0 r10) {
        super(r10);
        this.f17255x = new Object();
        this.f17250f = new ConcurrentHashMap();
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return false;
    }

    public final D2 p(boolean z10) {
        n();
        g();
        if (!z10) {
            return this.f17249e;
        }
        D2 d10 = this.f17249e;
        return d10 != null ? d10 : this.f17254k;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    public final void q(D2 d10, D2 d11, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        long j11;
        long j12;
        g();
        boolean z12 = false;
        if (d11 != null) {
            if (d11.f17227c == d10.f17227c && Objects.equals(d11.f17226b, d10.f17226b) && Objects.equals(d11.f17225a, d10.f17225a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z10 && this.f17249e != null) {
            z12 = true;
        }
        boolean z13 = d10.f17229e;
        R0 r10 = this.f18141a;
        if (z11) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            o4.z(d10, bundle2, true);
            if (d11 != null) {
                String str = d11.f17225a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = d11.f17226b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", d11.f17227c);
            }
            if (z12) {
                H3 h3 = l().f17193f;
                j11 = 0;
                long j13 = j10 - h3.f17293b;
                h3.f17293b = j10;
                if (j13 > 0) {
                    e().C(bundle2, j13);
                }
            } else {
                j11 = 0;
            }
            if (!r10.f17595g.t()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = z13 ? "app" : "auto";
            r10.f17572H.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z13) {
                long j14 = d10.f17230f;
                if (j14 != j11) {
                    j12 = j14;
                } else {
                    j12 = jCurrentTimeMillis;
                }
            } else {
                j12 = jCurrentTimeMillis;
            }
            h().p(j12, bundle2, str3, "_vs");
        }
        if (z12) {
            r(this.f17249e, true, j10);
        }
        this.f17249e = d10;
        if (z13) {
            this.f17254k = d10;
        }
        K2 k2D = C1344j.d(r10);
        k2D.t(new RunnableC1910e3(k2D, d10));
    }

    public final void r(D2 d10, boolean z10, long j10) {
        R0 r10 = this.f18141a;
        C1995w c1995w = r10.f17575Q;
        R0.d(c1995w);
        r10.f17572H.getClass();
        c1995w.m(SystemClock.elapsedRealtime());
        if (!l().f17193f.a(j10, d10 != null && d10.f17228d, z10) || d10 == null) {
            return;
        }
        d10.f17228d = false;
    }

    public final void s(com.google.android.gms.internal.measurement.A0 a10, Bundle bundle) {
        Bundle bundle2;
        if (!this.f18141a.f17595g.t() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f17250f.put(Integer.valueOf(a10.f53383a), new D2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void t(String str, D2 d10, boolean z10) {
        D2 d11;
        D2 d12 = this.f17247c == null ? this.f17248d : this.f17247c;
        if (d10.f17226b == null) {
            d11 = new D2(d10.f17225a, str != null ? u(str) : null, d10.f17227c, d10.f17229e, d10.f17230f);
        } else {
            d11 = d10;
        }
        this.f17248d = this.f17247c;
        this.f17247c = d11;
        this.f18141a.f17572H.getClass();
        k().r(new H2(this, d11, d12, SystemClock.elapsedRealtime(), z10));
    }

    public final String u(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        int length = str2.length();
        R0 r10 = this.f18141a;
        r10.f17595g.getClass();
        if (length <= 500) {
            return str2;
        }
        r10.f17595g.getClass();
        return str2.substring(0, 500);
    }

    public final D2 v(com.google.android.gms.internal.measurement.A0 a10) {
        C5538m.h(a10);
        D2 d10 = (D2) this.f17250f.get(Integer.valueOf(a10.f53383a));
        if (d10 == null) {
            D2 d11 = new D2(null, u(a10.f53384b), e().r0());
            this.f17250f.put(Integer.valueOf(a10.f53383a), d11);
            d10 = d11;
        }
        return this.f17253j != null ? this.f17253j : d10;
    }
}
