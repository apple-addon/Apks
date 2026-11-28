package G4;

import C3.U;
import C3.d0;
import Z3.InterfaceC2808p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p509z3.r f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public U f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.M f4994c;

    public w(String str) {
        z3.r.a aVar = new z3.r.a();
        aVar.f86958m = p509z3.A.n("video/mp2t");
        aVar.f86959n = p509z3.A.n(str);
        this.f4992a = new p509z3.r(aVar);
    }

    @Override // G4.C
    public final void a(U u9, InterfaceC2808p interfaceC2808p, K.c cVar) {
        this.f4993b = u9;
        cVar.a();
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 5);
        this.f4994c = mTrack;
        mTrack.f(this.f4992a);
    }

    @Override // G4.C
    public final void b(C3.K k10) {
        long jD;
        long j10;
        this.f4993b.getClass();
        int i10 = d0.f1720a;
        U u9 = this.f4993b;
        synchronized (u9) {
            try {
                long j11 = u9.f1696c;
                jD = j11 != com.google.android.exoplayer2.C.TIME_UNSET ? j11 + u9.f1695b : u9.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        U u10 = this.f4993b;
        synchronized (u10) {
            j10 = u10.f1695b;
        }
        if (jD == com.google.android.exoplayer2.C.TIME_UNSET || j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return;
        }
        p509z3.r rVar = this.f4992a;
        if (j10 != rVar.f86920t) {
            z3.r.a aVarA = rVar.a();
            aVarA.f86964s = j10;
            p509z3.r rVar2 = new p509z3.r(aVarA);
            this.f4992a = rVar2;
            this.f4994c.f(rVar2);
        }
        int iA = k10.a();
        this.f4994c.b(iA, k10);
        this.f4994c.e(jD, 1, iA, 0, null);
    }
}
