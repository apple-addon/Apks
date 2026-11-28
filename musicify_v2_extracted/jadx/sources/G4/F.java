package G4;

import J3.C1365w;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<p509z3.r> f4660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D3.j f4662c = new D3.j(new E(this, 0));

    public F(List list) {
        this.f4660a = list;
        this.f4661b = new Z3.M[list.size()];
    }

    public final void a(InterfaceC2808p interfaceC2808p, K.c cVar) {
        int i10 = 0;
        while (true) {
            Z3.M[] mArr = this.f4661b;
            if (i10 >= mArr.length) {
                return;
            }
            cVar.a();
            cVar.b();
            Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 3);
            p509z3.r rVar = this.f4660a.get(i10);
            String str = rVar.f86915o;
            F3.m.q(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: %s", str);
            String str2 = rVar.f86902a;
            if (str2 == null) {
                cVar.b();
                str2 = cVar.f4711e;
            }
            z3.r.a aVar = new z3.r.a();
            aVar.f86947a = str2;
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
