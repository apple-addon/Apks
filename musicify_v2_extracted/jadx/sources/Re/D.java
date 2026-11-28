package Re;

import I3.C1283d;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f17217f;

    public D(R0 r10, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        F f10;
        C5538m.e(str2);
        C5538m.e(str3);
        this.f17212a = str2;
        this.f17213b = str3;
        this.f17214c = TextUtils.isEmpty(str) ? null : str;
        this.f17215d = j10;
        this.f17216e = j11;
        if (j11 != 0 && j11 > j10) {
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(C1947m0.m(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            f10 = new F(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    C1947m0 c1947m1 = r10.f17600j;
                    R0.h(c1947m1);
                    c1947m1.f17991f.b("Param name can't be null");
                    it.remove();
                } else {
                    o4 o4Var = r10.f17602x;
                    R0.g(o4Var);
                    Object objB0 = o4Var.b0(bundle2.get(next), next);
                    if (objB0 == null) {
                        C1947m0 c1947m2 = r10.f17600j;
                        R0.h(c1947m2);
                        c1947m2.f17994j.a(r10.f17603y.f(next), "Param value can't be null");
                        it.remove();
                    } else {
                        o4 o4Var2 = r10.f17602x;
                        R0.g(o4Var2);
                        o4Var2.E(bundle2, next, objB0);
                    }
                }
            }
            f10 = new F(bundle2);
        }
        this.f17217f = f10;
    }

    public final D a(R0 r10, long j10) {
        return new D(r10, this.f17214c, this.f17212a, this.f17213b, this.f17215d, j10, this.f17217f);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17217f);
        StringBuilder sb2 = new StringBuilder("Event{appId='");
        sb2.append(this.f17212a);
        sb2.append("', name='");
        return C1283d.e(sb2, this.f17213b, "', params=", strValueOf, "}");
    }

    public D(R0 r10, String str, String str2, String str3, long j10, long j11, F f10) {
        C5538m.e(str2);
        C5538m.e(str3);
        C5538m.h(f10);
        this.f17212a = str2;
        this.f17213b = str3;
        this.f17214c = TextUtils.isEmpty(str) ? null : str;
        this.f17215d = j10;
        this.f17216e = j11;
        if (j11 != 0 && j11 > j10) {
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.c("Event created with reverse previous/current timestamps. appId, name", C1947m0.m(str2), C1947m0.m(str3));
        }
        this.f17217f = f10;
    }
}
