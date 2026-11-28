package Re;

import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3 f17232b;

    public D3(B3 b10, long j10) {
        this.f17231a = j10;
        this.f17232b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B3 b10 = this.f17232b;
        b10.g();
        b10.p();
        C1947m0 c1947m0J = b10.j();
        long j10 = this.f17231a;
        c1947m0J.f17987H.a(Long.valueOf(j10), "Activity paused, time");
        C3 c10 = b10.f17194g;
        B3 b11 = (B3) c10.f17211b;
        b11.f18141a.f17572H.getClass();
        F3 f10 = new F3(c10, System.currentTimeMillis(), j10);
        c10.f17210a = f10;
        b11.f17190c.postDelayed(f10, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        if (b10.f18141a.f17595g.t()) {
            b10.f17193f.f17294c.a();
        }
    }
}
