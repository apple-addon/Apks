package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3 f17178b;

    public A3(B3 b10, long j10) {
        this.f17177a = j10;
        this.f17178b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B3 b10 = this.f17178b;
        b10.g();
        b10.p();
        C1947m0 c1947m0J = b10.j();
        long j10 = this.f17177a;
        c1947m0J.f17987H.a(Long.valueOf(j10), "Activity resumed, time");
        R0 r10 = b10.f18141a;
        boolean zR = r10.f17595g.r(null, I.f17350a1);
        C1931j c1931j = r10.f17595g;
        H3 h3 = b10.f17193f;
        if (zR) {
            if (c1931j.t() || b10.f17191d) {
                h3.f17295d.g();
                h3.f17294c.a();
                h3.f17292a = j10;
                h3.f17293b = j10;
            }
        } else if (c1931j.t() || b10.d().f18190V.b()) {
            h3.f17295d.g();
            h3.f17294c.a();
            h3.f17292a = j10;
            h3.f17293b = j10;
        }
        C3 c10 = b10.f17194g;
        B3 b11 = (B3) c10.f17211b;
        b11.g();
        F3 f10 = (F3) c10.f17210a;
        if (f10 != null) {
            b11.f17190c.removeCallbacks(f10);
        }
        b11.d().f18190V.a(false);
        b11.g();
        b11.f17191d = false;
        if (b11.f18141a.f17595g.r(null, I.f17345Y0) && b11.h().f17415H) {
            b11.j().f17987H.b("Retrying trigger URI registration in foreground");
            b11.h().H();
        }
        J3 j11 = b10.f17192e;
        j11.f17443a.g();
        B3 b12 = j11.f17443a;
        if (b12.f18141a.i()) {
            b12.f18141a.f17572H.getClass();
            j11.b(System.currentTimeMillis());
        }
    }
}
