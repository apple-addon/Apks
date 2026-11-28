package p134G4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import p047C3.C0497K;
import p069D3.C0782j;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1518N {

    /* JADX INFO: renamed from: a */
    public final List<C25739r> f4736a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8183M[] f4737b;

    /* JADX INFO: renamed from: c */
    public final C0782j f4738c;

    public C1518N(List list) {
        this.f4736a = list;
        this.f4737b = new InterfaceC8183M[list.size()];
        C0782j c0782j = new C0782j(new C1517M(this, 0));
        this.f4738c = c0782j;
        c0782j.m1436c(3);
    }

    /* JADX INFO: renamed from: a */
    public final void m2619a(long j10, C0497K c0497k) {
        if (c0497k.m885a() < 9) {
            return;
        }
        int iM894m = c0497k.m894m();
        int iM894m2 = c0497k.m894m();
        int iM870A = c0497k.m870A();
        if (iM894m == 434 && iM894m2 == 1195456820 && iM870A == 3) {
            this.f4738c.m1434a(j10, c0497k);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2620b(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        int i10 = 0;
        while (true) {
            InterfaceC8183M[] interfaceC8183MArr = this.f4737b;
            if (i10 >= interfaceC8183MArr.length) {
                return;
            }
            cVar.m2611a();
            cVar.m2612b();
            InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 3);
            C25739r c25739r = this.f4736a.get(i10);
            String str = c25739r.f88847o;
            C1255m.m2203q(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: %s", str);
            C25739r.a aVar = new C25739r.a();
            cVar.m2612b();
            aVar.f88880a = cVar.f4733e;
            aVar.f88892m = C25700A.m32069n("video/mp2t");
            aVar.f88893n = C25700A.m32069n(str);
            aVar.f88884e = c25739r.f88837e;
            aVar.f88883d = c25739r.f88836d;
            aVar.f88869K = c25739r.f88821L;
            aVar.f88896q = c25739r.f88850r;
            C2531w.m4039a(aVar, interfaceC8183MTrack);
            interfaceC8183MArr[i10] = interfaceC8183MTrack;
            i10++;
        }
    }
}
