package Pe;

import Ck.q0;
import Ve.F;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.location.LocationRequest;
import p206je.C5157d;
import p245le.AbstractC5411p;
import p245le.C5403h;
import p245le.C5404i;
import p245le.C5408m;
import p245le.InterfaceC5409n;
import p245le.Q;
import p283ne.C5538m;

/* JADX INFO: renamed from: Pe.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1817a extends p227ke.f<ke.a.d.c> {
    public final F e(final E5.b bVar) {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.f54201j = true;
        locationRequest.f54193a = 102;
        locationRequest.f54194b = 0L;
        if (!locationRequest.f54196d) {
            locationRequest.f54195c = (long) (0 / 6.0d);
        }
        locationRequest.f54196d = true;
        locationRequest.f54195c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = 30000 <= Long.MAX_VALUE - jElapsedRealtime ? 30000 + jElapsedRealtime : Long.MAX_VALUE;
        locationRequest.f54197e = j10;
        if (j10 < 0) {
            locationRequest.f54197e = 0L;
        }
        final Le.q qVar = new Le.q(locationRequest, Le.q.f11703x, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
        qVar.f11712j = true;
        LocationRequest locationRequest2 = qVar.f11704a;
        long j11 = locationRequest2.f54194b;
        long j12 = locationRequest2.f54200h;
        if (j12 < j11) {
            j12 = j11;
        }
        if (j12 > j11) {
            long j13 = locationRequest2.f54194b;
            long j14 = locationRequest2.f54200h;
            if (j14 < j13) {
                j14 = j13;
            }
            StringBuilder sb2 = new StringBuilder(120);
            sb2.append("could not set max age when location batching is requested, interval=");
            sb2.append(j13);
            sb2.append("maxWaitTime=");
            sb2.append(j14);
            throw new IllegalArgumentException(sb2.toString());
        }
        qVar.l = 10000L;
        InterfaceC5409n interfaceC5409n = new InterfaceC5409n(this, bVar, qVar) { // from class: Pe.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C1817a f15409a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final E5.b f15410b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Le.q f15411c;

            {
                this.f15409a = this;
                this.f15410b = bVar;
                this.f15411c = qVar;
            }

            @Override // p245le.InterfaceC5409n
            public final void accept(Object obj, Object obj2) {
                Ve.l lVar = (Ve.l) obj2;
                final C1817a c1817a = this.f15409a;
                c1817a.getClass();
                final g gVar = new g(c1817a, lVar);
                E5.b bVar2 = this.f15410b;
                if (bVar2 != null) {
                    ((F) bVar2.f3194a).g(Ve.m.f24188a, new M0.k(bVar2, new Ee.e(c1817a, gVar)));
                }
                Looper mainLooper = Looper.getMainLooper();
                final Ee.f fVar = new Ee.f(lVar);
                if (mainLooper == null) {
                    C5538m.j("Can't create handler inside thread that has not called Looper.prepare()", Looper.myLooper() != null);
                    mainLooper = Looper.myLooper();
                }
                final C5403h c5403hA = C5404i.a(mainLooper, gVar, AbstractC1818b.class.getSimpleName());
                final h hVar = new h(c1817a, c5403hA);
                final Le.q qVar2 = this.f15411c;
                InterfaceC5409n interfaceC5409n2 = new InterfaceC5409n(c1817a, hVar, gVar, fVar, qVar2, c5403hA) { // from class: Pe.f

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final C1817a f15412a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final h f15413b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final g f15414c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final Ee.f f15415d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final Le.q f15416e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final C5403h f15417f;

                    {
                        this.f15412a = c1817a;
                        this.f15413b = hVar;
                        this.f15414c = gVar;
                        this.f15415d = fVar;
                        this.f15416e = qVar2;
                        this.f15417f = c5403hA;
                    }

                    @Override // p245le.InterfaceC5409n
                    public final void accept(Object obj3, Object obj4) {
                        C1817a c1817a2 = this.f15412a;
                        h hVar2 = this.f15413b;
                        g gVar2 = this.f15414c;
                        Ee.f fVar2 = this.f15415d;
                        Le.q qVar3 = this.f15416e;
                        C5403h c5403h = this.f15417f;
                        Le.o oVar = (Le.o) obj3;
                        c1817a2.getClass();
                        j jVar = new j((Ve.l) obj4, new D(c1817a2, hVar2, gVar2, fVar2));
                        qVar3.f11713k = c1817a2.f62868b;
                        synchronized (oVar.f11702h0) {
                            oVar.f11702h0.a(qVar3, c5403h, jVar);
                        }
                    }
                };
                C5408m.a aVar = new C5408m.a();
                aVar.f64438a = interfaceC5409n2;
                aVar.f64439b = hVar;
                aVar.f64440c = c5403hA;
                aVar.f64442e = 2437;
                F fB = c1817a.b(aVar.a());
                C1820d c1820d = new C1820d((Object) lVar);
                fB.getClass();
                fB.i(Ve.m.f24188a, c1820d);
            }
        };
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = interfaceC5409n;
        aVarA.f64448c = new C5157d[]{C.f15401b};
        aVarA.f64449d = 2415;
        F fD = d(0, aVarA.a());
        if (bVar == null) {
            return fD;
        }
        Ve.l lVar = new Ve.l(bVar);
        q0 q0Var = new q0(lVar);
        fD.getClass();
        fD.i(Ve.m.f24188a, q0Var);
        return lVar.f24187a;
    }

    public final void f(g gVar) {
        String simpleName = AbstractC1818b.class.getSimpleName();
        C5538m.f(simpleName, "Listener type must not be empty");
        F fC = c(new C5403h.a(gVar, simpleName), 0);
        Q q2 = new Q();
        fC.getClass();
        fC.h(Ve.m.f24188a, q2);
    }
}
