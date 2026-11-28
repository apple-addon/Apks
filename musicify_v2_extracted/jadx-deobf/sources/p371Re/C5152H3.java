package p371Re;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: renamed from: Re.H3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5152H3 {

    /* JADX INFO: renamed from: a */
    public long f17513a;

    /* JADX INFO: renamed from: b */
    public long f17514b;

    /* JADX INFO: renamed from: c */
    public final C5147G3 f17515c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5122B3 f17516d;

    public C5152H3(C5122B3 c5122b3) {
        this.f17516d = c5122b3;
        this.f17515c = new C5147G3(this, c5122b3.f18376a);
        c5122b3.f18376a.f17800H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17513a = jElapsedRealtime;
        this.f17514b = jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7456a(long j10, boolean z10, boolean z11) {
        C5122B3 c5122b3 = this.f17516d;
        c5122b3.mo7517g();
        c5122b3.m7749n();
        C5198R0 c5198r0 = c5122b3.f18376a;
        if (c5198r0.m7588i()) {
            C5381x0 c5381x0M7964d = c5122b3.m7964d();
            c5198r0.f17800H.getClass();
            c5381x0M7964d.f18422Q.m8000b(System.currentTimeMillis());
        }
        long j11 = j10 - this.f17513a;
        if (!z10 && j11 < 1000) {
            c5122b3.mo7589j().f18220H.m7867a(Long.valueOf(j11), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f17514b;
            this.f17514b = j10;
        }
        c5122b3.mo7589j().f18220H.m7867a(Long.valueOf(j11), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        C5331o4.m7891z(c5122b3.m7519i().m7428p(!c5198r0.f17823g.m7747t()), bundle, true);
        if (!z11) {
            c5122b3.m7518h().m7469K("auto", "_e", bundle);
        }
        this.f17513a = j10;
        C5147G3 c5147g3 = this.f17515c;
        c5147g3.m7967a();
        c5147g3.m7968b(C5153I.f17612o0.m7600a(null).longValue());
        return true;
    }
}
