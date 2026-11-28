package Re;

import F.C1093a;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1995w f17482c;

    public N(C1995w c1995w, String str, long j10) {
        this.f17480a = str;
        this.f17481b = j10;
        this.f17482c = c1995w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C1995w c1995w = this.f17482c;
        c1995w.g();
        String str = this.f17480a;
        C5538m.e(str);
        C1093a c1093a = c1995w.f18171c;
        Integer num = (Integer) c1093a.get(str);
        if (num == null) {
            c1995w.j().f17991f.a(str, "Call to endAdUnitExposure for unknown ad unit id");
            return;
        }
        D2 d2P = c1995w.i().p(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            c1093a.put(str, Integer.valueOf(iIntValue));
            return;
        }
        c1093a.remove(str);
        C1093a c1093a2 = c1995w.f18170b;
        Long l = (Long) c1093a2.get(str);
        long j10 = this.f17481b;
        if (l == null) {
            c1995w.j().f17991f.b("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l.longValue();
            c1093a2.remove(str);
            c1995w.p(str, jLongValue, d2P);
        }
        if (c1093a.isEmpty()) {
            long j11 = c1995w.f18172d;
            if (j11 == 0) {
                c1995w.j().f17991f.b("First ad exposure time was never set");
            } else {
                c1995w.n(j10 - j11, d2P);
                c1995w.f18172d = 0L;
            }
        }
    }
}
