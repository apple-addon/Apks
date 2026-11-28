package Re;

import android.content.Context;
import android.os.SystemClock;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import p283ne.C5536k;
import p283ne.C5541p;
import p283ne.C5542q;

/* JADX INFO: renamed from: Re.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1937k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C1937k0 f17914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Duration f17915e = Duration.ofMinutes(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f17916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p324pe.c f17917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f17918c = new AtomicLong(-1);

    public C1937k0(Context context, R0 r10) {
        this.f17917b = new p324pe.c(context, null, p324pe.c.l, new C5542q("measurement:api"), ke.f.a.f62878c);
        this.f17916a = r10;
    }

    public static C1937k0 a(R0 r10) {
        if (f17914d == null) {
            f17914d = new C1937k0(r10.f17583a, r10);
        }
        return f17914d;
    }

    public final synchronized void b(long j10, int i10, int i11, long j11) {
        this.f17916a.f17572H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f17918c.get() != -1 && jElapsedRealtime - this.f17918c.get() <= f17915e.toMillis()) {
            return;
        }
        Ve.F fE = this.f17917b.e(new C5541p(0, Arrays.asList(new C5536k(36301, i10, 0, j10, j11, null, null, 0, i11))));
        C1927i0 c1927i0 = new C1927i0();
        c1927i0.f17876a = this;
        c1927i0.f17877b = jElapsedRealtime;
        fE.d(c1927i0);
    }
}
