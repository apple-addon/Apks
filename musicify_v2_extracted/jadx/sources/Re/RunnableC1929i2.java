package Re;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1929i2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17883b;

    public RunnableC1929i2(I1 i10, long j10) {
        this.f17882a = j10;
        this.f17883b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17883b;
        i10.g();
        i10.n();
        i10.j().f17997y.b("Resetting analytics data (FE)");
        B3 b3L = i10.l();
        b3L.g();
        H3 h3 = b3L.f17193f;
        h3.f17294c.a();
        B3 b10 = h3.f17295d;
        if (b10.f18141a.f17595g.r(null, I.f17353b1)) {
            b10.f18141a.f17572H.getClass();
            h3.f17292a = SystemClock.elapsedRealtime();
        } else {
            h3.f17292a = 0L;
        }
        h3.f17293b = h3.f17292a;
        R0 r10 = i10.f18141a;
        r10.o().r();
        boolean zI = r10.i();
        C2001x0 c2001x0D = i10.d();
        c2001x0D.f18201g.b(this.f17882a);
        if (!TextUtils.isEmpty(c2001x0D.d().f18193Y.a())) {
            c2001x0D.f18193Y.b(null);
        }
        c2001x0D.f18187Q.b(0L);
        c2001x0D.f18188T.b(0L);
        Boolean boolQ = c2001x0D.f18141a.f17595g.q("firebase_analytics_collection_deactivated");
        if (boolQ == null || !boolQ.booleanValue()) {
            c2001x0D.o(!zI);
        }
        c2001x0D.f18194Z.b(null);
        c2001x0D.f18195a0.b(0L);
        c2001x0D.f18196b0.b(null);
        K2 k2S = r10.s();
        k2S.g();
        k2S.n();
        k4 k4VarB = k2S.B(false);
        k2S.f18141a.p().r();
        k2S.t(new Z2(k2S, k4VarB));
        i10.l().f17192e.a();
        i10.f17420U = !zI;
        r10.s().s(new AtomicReference<>());
    }
}
