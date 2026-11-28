package p371Re;

import android.os.Bundle;
import java.util.Iterator;
import p108F.C1199a;

/* JADX INFO: renamed from: Re.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5374w extends C5183O {

    /* JADX INFO: renamed from: b */
    public final C1199a f18405b;

    /* JADX INFO: renamed from: c */
    public final C1199a f18406c;

    /* JADX INFO: renamed from: d */
    public long f18407d;

    public C5374w(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18406c = new C1199a();
        this.f18405b = new C1199a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final void m7972m(long j10) {
        C5131D2 c5131d2M7428p = m7519i().m7428p(false);
        C1199a c1199a = this.f18405b;
        for (String str : (C1199a.c) c1199a.keySet()) {
            m7975p(str, j10 - ((Long) c1199a.get(str)).longValue(), c5131d2M7428p);
        }
        if (!c1199a.isEmpty()) {
            m7973n(j10 - this.f18407d, c5131d2M7428p);
        }
        m7976q(j10);
    }

    /* JADX INFO: renamed from: n */
    public final void m7973n(long j10, C5131D2 c5131d2) {
        if (c5131d2 == null) {
            mo7589j().f18220H.m7868b("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18220H.m7867a(Long.valueOf(j10), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            C5331o4.m7891z(c5131d2, bundle, true);
            m7518h().m7469K("am", "_xa", bundle);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7974o(long j10, String str) {
        if (str == null || str.length() == 0) {
            mo7589j().f18224f.m7868b("Ad unit id must be a non-empty string");
        } else {
            mo7590k().m7526r(new RunnableC5242a(this, str, j10));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7975p(String str, long j10, C5131D2 c5131d2) {
        if (c5131d2 == null) {
            mo7589j().f18220H.m7868b("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18220H.m7867a(Long.valueOf(j10), "Not logging ad unit exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            C5331o4.m7891z(c5131d2, bundle, true);
            m7518h().m7469K("am", "_xu", bundle);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m7976q(long j10) {
        C1199a c1199a = this.f18405b;
        Iterator it = ((C1199a.c) c1199a.keySet()).iterator();
        while (it.hasNext()) {
            c1199a.put((String) it.next(), Long.valueOf(j10));
        }
        if (c1199a.isEmpty()) {
            return;
        }
        this.f18407d = j10;
    }

    /* JADX INFO: renamed from: r */
    public final void m7977r(long j10, String str) {
        if (str == null || str.length() == 0) {
            mo7589j().f18224f.m7868b("Ad unit id must be a non-empty string");
        } else {
            mo7590k().m7526r(new RunnableC5178N(this, str, j10));
        }
    }
}
