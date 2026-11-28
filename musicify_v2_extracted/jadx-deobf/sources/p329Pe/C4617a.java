package p329Pe;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.location.LocationRequest;
import je.C19514d;
import ke.AbstractC19925f;
import ke.C19920a;
import ne.C20856m;
import p064Ck.C0711q0;
import p093E5.C1000b;
import p102Ee.C1073e;
import p102Ee.C1074f;
import p247Le.C3518o;
import p247Le.C3520q;
import p253M0.C3578k;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7203m;
import p750le.AbstractC20376p;
import p750le.C20343Q;
import p750le.C20366h;
import p750le.C20368i;
import p750le.C20373m;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: Pe.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4617a extends AbstractC19925f<C19920a.d.c> {
    /* JADX INFO: renamed from: e */
    public final C7190F m6909e(final C1000b c1000b) {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.f55646j = true;
        locationRequest.f55638a = 102;
        locationRequest.f55639b = 0L;
        if (!locationRequest.f55641d) {
            locationRequest.f55640c = (long) (0 / 6.0d);
        }
        locationRequest.f55641d = true;
        locationRequest.f55640c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = 30000 <= Long.MAX_VALUE - jElapsedRealtime ? 30000 + jElapsedRealtime : Long.MAX_VALUE;
        locationRequest.f55642e = j10;
        if (j10 < 0) {
            locationRequest.f55642e = 0L;
        }
        final C3520q c3520q = new C3520q(locationRequest, C3520q.f11838x, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
        c3520q.f11847j = true;
        LocationRequest locationRequest2 = c3520q.f11839a;
        long j11 = locationRequest2.f55639b;
        long j12 = locationRequest2.f55645h;
        if (j12 < j11) {
            j12 = j11;
        }
        if (j12 > j11) {
            long j13 = locationRequest2.f55639b;
            long j14 = locationRequest2.f55645h;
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
        c3520q.f11849l = 10000L;
        InterfaceC20374n interfaceC20374n = new InterfaceC20374n(this, c1000b, c3520q) { // from class: Pe.e

            /* JADX INFO: renamed from: a */
            public final C4617a f15600a;

            /* JADX INFO: renamed from: b */
            public final C1000b f15601b;

            /* JADX INFO: renamed from: c */
            public final C3520q f15602c;

            {
                this.f15600a = this;
                this.f15601b = c1000b;
                this.f15602c = c3520q;
            }

            @Override // p750le.InterfaceC20374n
            public final void accept(Object obj, Object obj2) {
                C7202l c7202l = (C7202l) obj2;
                final C4617a c4617a = this.f15600a;
                c4617a.getClass();
                final C4623g c4623g = new C4623g(c4617a, c7202l);
                C1000b c1000b2 = this.f15601b;
                if (c1000b2 != null) {
                    ((C7190F) c1000b2.f3199a).mo9667g(C7203m.f24507a, new C3578k(c1000b2, new C1073e(c4617a, c4623g)));
                }
                Looper mainLooper = Looper.getMainLooper();
                final C1074f c1074f = new C1074f(c7202l);
                if (mainLooper == null) {
                    C20856m.m27429j("Can't create handler inside thread that has not called Looper.prepare()", Looper.myLooper() != null);
                    mainLooper = Looper.myLooper();
                }
                final C20366h c20366hM26840a = C20368i.m26840a(mainLooper, c4623g, AbstractC4618b.class.getSimpleName());
                final C4624h c4624h = new C4624h(c4617a, c20366hM26840a);
                final C3520q c3520q2 = this.f15602c;
                InterfaceC20374n interfaceC20374n2 = new InterfaceC20374n(c4617a, c4624h, c4623g, c1074f, c3520q2, c20366hM26840a) { // from class: Pe.f

                    /* JADX INFO: renamed from: a */
                    public final C4617a f15603a;

                    /* JADX INFO: renamed from: b */
                    public final C4624h f15604b;

                    /* JADX INFO: renamed from: c */
                    public final C4623g f15605c;

                    /* JADX INFO: renamed from: d */
                    public final C1074f f15606d;

                    /* JADX INFO: renamed from: e */
                    public final C3520q f15607e;

                    /* JADX INFO: renamed from: f */
                    public final C20366h f15608f;

                    {
                        this.f15603a = c4617a;
                        this.f15604b = c4624h;
                        this.f15605c = c4623g;
                        this.f15606d = c1074f;
                        this.f15607e = c3520q2;
                        this.f15608f = c20366hM26840a;
                    }

                    @Override // p750le.InterfaceC20374n
                    public final void accept(Object obj3, Object obj4) {
                        C4617a c4617a2 = this.f15603a;
                        C4624h c4624h2 = this.f15604b;
                        C4623g c4623g2 = this.f15605c;
                        C1074f c1074f2 = this.f15606d;
                        C3520q c3520q3 = this.f15607e;
                        C20366h c20366h = this.f15608f;
                        C3518o c3518o = (C3518o) obj3;
                        c4617a2.getClass();
                        BinderC4626j binderC4626j = new BinderC4626j((C7202l) obj4, new C4616D(c4617a2, c4624h2, c4623g2, c1074f2));
                        c3520q3.f11848k = c4617a2.f64484b;
                        synchronized (c3518o.f11837h0) {
                            c3518o.f11837h0.m5452a(c3520q3, c20366h, binderC4626j);
                        }
                    }
                };
                C20373m.a aVar = new C20373m.a();
                aVar.f66082a = interfaceC20374n2;
                aVar.f66083b = c4624h;
                aVar.f66084c = c20366hM26840a;
                aVar.f66086e = 2437;
                C7190F c7190fM26402b = c4617a.m26402b(aVar.m26841a());
                C4620d c4620d = new C4620d((Object) c7202l);
                c7190fM26402b.getClass();
                c7190fM26402b.mo9669i(C7203m.f24507a, c4620d);
            }
        };
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = interfaceC20374n;
        aVarM26842a.f66092c = new C19514d[]{C4615C.f15592b};
        aVarM26842a.f66093d = 2415;
        C7190F c7190fM26404d = m26404d(0, aVarM26842a.m26843a());
        if (c1000b == null) {
            return c7190fM26404d;
        }
        C7202l c7202l = new C7202l(c1000b);
        C0711q0 c0711q0 = new C0711q0(c7202l);
        c7190fM26404d.getClass();
        c7190fM26404d.mo9669i(C7203m.f24507a, c0711q0);
        return c7202l.f24506a;
    }

    /* JADX INFO: renamed from: f */
    public final void m6910f(C4623g c4623g) {
        String simpleName = AbstractC4618b.class.getSimpleName();
        C20856m.m27425f(simpleName, "Listener type must not be empty");
        C7190F c7190fM26403c = m26403c(new C20366h.a(c4623g, simpleName), 0);
        C20343Q c20343q = new C20343Q();
        c7190fM26403c.getClass();
        c7190fM26403c.mo9668h(C7203m.f24507a, c20343q);
    }
}
