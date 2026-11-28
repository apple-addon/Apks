package Re;

import F.C1093a;
import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: renamed from: Re.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1995w extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1093a f18170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1093a f18171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18172d;

    public C1995w(R0 r10) {
        super(r10);
        this.f18171c = new C1093a();
        this.f18170b = new C1093a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(long j10) {
        D2 d2P = i().p(false);
        C1093a c1093a = this.f18170b;
        for (String str : (C1093a.c) c1093a.keySet()) {
            p(str, j10 - ((Long) c1093a.get(str)).longValue(), d2P);
        }
        if (!c1093a.isEmpty()) {
            n(j10 - this.f18172d, d2P);
        }
        q(j10);
    }

    public final void n(long j10, D2 d10) {
        if (d10 == null) {
            j().f17987H.b("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17987H.a(Long.valueOf(j10), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            o4.z(d10, bundle, true);
            h().K("am", "_xa", bundle);
        }
    }

    public final void o(long j10, String str) {
        if (str == null || str.length() == 0) {
            j().f17991f.b("Ad unit id must be a non-empty string");
        } else {
            k().r(new RunnableC1886a(this, str, j10));
        }
    }

    public final void p(String str, long j10, D2 d10) {
        if (d10 == null) {
            j().f17987H.b("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17987H.a(Long.valueOf(j10), "Not logging ad unit exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            o4.z(d10, bundle, true);
            h().K("am", "_xu", bundle);
        }
    }

    public final void q(long j10) {
        C1093a c1093a = this.f18170b;
        Iterator it = ((C1093a.c) c1093a.keySet()).iterator();
        while (it.hasNext()) {
            c1093a.put((String) it.next(), Long.valueOf(j10));
        }
        if (c1093a.isEmpty()) {
            return;
        }
        this.f18172d = j10;
    }

    public final void r(long j10, String str) {
        if (str == null || str.length() == 0) {
            j().f17991f.b("Ad unit id must be a non-empty string");
        } else {
            k().r(new N(this, str, j10));
        }
    }
}
