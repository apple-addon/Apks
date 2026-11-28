package Re;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G3 f17294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B3 f17295d;

    public H3(B3 b10) {
        this.f17295d = b10;
        this.f17294c = new G3(this, b10.f18141a);
        b10.f18141a.f17572H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17292a = jElapsedRealtime;
        this.f17293b = jElapsedRealtime;
    }

    public final boolean a(long j10, boolean z10, boolean z11) {
        B3 b10 = this.f17295d;
        b10.g();
        b10.n();
        R0 r10 = b10.f18141a;
        if (r10.i()) {
            C2001x0 c2001x0D = b10.d();
            r10.f17572H.getClass();
            c2001x0D.f18187Q.b(System.currentTimeMillis());
        }
        long j11 = j10 - this.f17292a;
        if (!z10 && j11 < 1000) {
            b10.j().f17987H.a(Long.valueOf(j11), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f17293b;
            this.f17293b = j10;
        }
        b10.j().f17987H.a(Long.valueOf(j11), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        o4.z(b10.i().p(!r10.f17595g.t()), bundle, true);
        if (!z11) {
            b10.h().K("auto", "_e", bundle);
        }
        this.f17292a = j10;
        G3 g10 = this.f17294c;
        g10.a();
        g10.b(I.f17390o0.a(null).longValue());
        return true;
    }
}
