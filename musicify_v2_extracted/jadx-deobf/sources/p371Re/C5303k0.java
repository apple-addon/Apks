package p371Re;

import android.content.Context;
import android.os.SystemClock;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import ke.AbstractC19925f;
import ne.C20852k;
import ne.C20859p;
import ne.C20860q;
import p452Ve.C7190F;
import pe.C21635c;

/* JADX INFO: renamed from: Re.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5303k0 {

    /* JADX INFO: renamed from: d */
    public static C5303k0 f18146d;

    /* JADX INFO: renamed from: e */
    public static final Duration f18147e = Duration.ofMinutes(30);

    /* JADX INFO: renamed from: a */
    public final C5198R0 f18148a;

    /* JADX INFO: renamed from: b */
    public final C21635c f18149b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f18150c = new AtomicLong(-1);

    public C5303k0(Context context, C5198R0 c5198r0) {
        this.f18149b = new C21635c(context, null, C21635c.f70241l, new C20860q("measurement:api"), AbstractC19925f.a.f64494c);
        this.f18148a = c5198r0;
    }

    /* JADX INFO: renamed from: a */
    public static C5303k0 m7787a(C5198R0 c5198r0) {
        if (f18146d == null) {
            f18146d = new C5303k0(c5198r0.f17811a, c5198r0);
        }
        return f18146d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m7788b(long j10, int i10, int i11, long j11) {
        this.f18148a.f17800H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f18150c.get() != -1 && jElapsedRealtime - this.f18150c.get() <= f18147e.toMillis()) {
            return;
        }
        C7190F c7190fM28295e = this.f18149b.m28295e(new C20859p(0, Arrays.asList(new C20852k(36301, i10, 0, j10, j11, null, null, 0, i11))));
        C5291i0 c5291i0 = new C5291i0();
        c5291i0.f18108a = this;
        c5291i0.f18109b = jElapsedRealtime;
        c7190fM28295e.mo9664d(c5291i0);
    }
}
