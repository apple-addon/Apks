package Re;

import J3.C1344j;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ F3 f17240a;

    @Override // java.lang.Runnable
    public final void run() {
        F3 f10 = this.f17240a;
        C3 c10 = f10.f17258c;
        ((B3) c10.f17211b).g();
        B3 b10 = (B3) c10.f17211b;
        b10.j().f17997y.b("Application going to the background");
        b10.d().f18190V.a(true);
        b10.g();
        b10.f17191d = true;
        R0 r10 = b10.f18141a;
        if (!r10.f17595g.t()) {
            long j10 = f10.f17257b;
            H3 h3 = b10.f17193f;
            h3.a(j10, false, false);
            h3.f17294c.a();
        }
        b10.j().f17996x.a(Long.valueOf(f10.f17256a), "Application backgrounded at: timestamp_millis");
        I1 i1H = b10.h();
        i1H.g();
        i1H.n();
        R0 r11 = i1H.f18141a;
        K2 k2D = C1344j.d(r11);
        if (!k2D.y() || k2D.e().n0() >= 242600) {
            K2 k2D2 = C1344j.d(r11);
            k2D2.t(new RunnableC1895b3(k2D2, k2D2.B(true)));
        }
        S<Boolean> s10 = I.f17331R0;
        C1931j c1931j = r10.f17595g;
        if (c1931j.r(null, s10)) {
            o4 o4VarE = b10.e();
            Context context = r10.f17583a;
            long jN = o4VarE.k0(context.getPackageName(), c1931j.f17897c) ? 1000L : c1931j.n(context.getPackageName(), I.f17304E);
            b10.j().f17987H.a(Long.valueOf(jN), "[sgtm] Scheduling batch upload with minimum latency in millis");
            r10.r().p(jN);
        }
    }
}
