package G4;

import J3.C1365w;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<p509z3.r> f4714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D3.j f4716c;

    public N(List list) {
        this.f4714a = list;
        this.f4715b = new Z3.M[list.size()];
        D3.j jVar = new D3.j(new M(this, 0));
        this.f4716c = jVar;
        jVar.c(3);
    }

    public final void a(long j10, C3.K k10) {
        if (k10.a() < 9) {
            return;
        }
        int iM = k10.m();
        int iM2 = k10.m();
        int iA = k10.A();
        if (iM == 434 && iM2 == 1195456820 && iA == 3) {
            this.f4716c.a(j10, k10);
        }
    }

    public final void b(InterfaceC2808p interfaceC2808p, K.c cVar) {
        int i10 = 0;
        while (true) {
            Z3.M[] mArr = this.f4715b;
            if (i10 >= mArr.length) {
                return;
            }
            cVar.a();
            cVar.b();
            Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 3);
            p509z3.r rVar = this.f4714a.get(i10);
            String str = rVar.f86915o;
            F3.m.q(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: %s", str);
            z3.r.a aVar = new z3.r.a();
            cVar.b();
            aVar.f86947a = cVar.f4711e;
            aVar.f86958m = p509z3.A.n("video/mp2t");
            aVar.f86959n = p509z3.A.n(str);
            aVar.f86951e = rVar.f86906e;
            aVar.f86950d = rVar.f86905d;
            aVar.f86936K = rVar.f86890L;
            aVar.f86962q = rVar.f86918r;
            C1365w.a(aVar, mTrack);
            mArr[i10] = mTrack;
            i10++;
        }
    }
}
