package p134G4;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1541w implements InterfaceC1507C {

    /* JADX INFO: renamed from: a */
    public C25739r f5029a;

    /* JADX INFO: renamed from: b */
    public C0506U f5030b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8183M f5031c;

    public C1541w(String str) {
        C25739r.a aVar = new C25739r.a();
        aVar.f88892m = C25700A.m32069n("video/mp2t");
        aVar.f88893n = C25700A.m32069n(str);
        this.f5029a = new C25739r(aVar);
    }

    @Override // p134G4.InterfaceC1507C
    /* JADX INFO: renamed from: a */
    public final void mo2600a(C0506U c0506u, InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        this.f5030b = c0506u;
        cVar.m2611a();
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 5);
        this.f5031c = interfaceC8183MTrack;
        interfaceC8183MTrack.mo5385f(this.f5029a);
    }

    @Override // p134G4.InterfaceC1507C
    /* JADX INFO: renamed from: b */
    public final void mo2601b(C0497K c0497k) {
        long jM932d;
        long j10;
        this.f5030b.getClass();
        int i10 = C0519d0.f1713a;
        C0506U c0506u = this.f5030b;
        synchronized (c0506u) {
            try {
                long j11 = c0506u.f1689c;
                jM932d = j11 != C16311C.TIME_UNSET ? j11 + c0506u.f1688b : c0506u.m932d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0506U c0506u2 = this.f5030b;
        synchronized (c0506u2) {
            j10 = c0506u2.f1688b;
        }
        if (jM932d == C16311C.TIME_UNSET || j10 == C16311C.TIME_UNSET) {
            return;
        }
        C25739r c25739r = this.f5029a;
        if (j10 != c25739r.f88852t) {
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88898s = j10;
            C25739r c25739r2 = new C25739r(aVarM32155a);
            this.f5029a = c25739r2;
            this.f5031c.mo5385f(c25739r2);
        }
        int iM885a = c0497k.m885a();
        this.f5031c.mo7219b(iM885a, c0497k);
        this.f5031c.mo5384e(jM932d, 1, iM885a, 0, null);
    }
}
