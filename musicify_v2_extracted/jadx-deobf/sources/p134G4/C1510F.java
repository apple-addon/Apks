package p134G4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import p069D3.C0782j;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1510F {

    /* JADX INFO: renamed from: a */
    public final List<C25739r> f4681a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8183M[] f4682b;

    /* JADX INFO: renamed from: c */
    public final C0782j f4683c = new C0782j(new C1509E(this, 0));

    public C1510F(List list) {
        this.f4681a = list;
        this.f4682b = new InterfaceC8183M[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public final void m2605a(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        int i10 = 0;
        while (true) {
            InterfaceC8183M[] interfaceC8183MArr = this.f4682b;
            if (i10 >= interfaceC8183MArr.length) {
                return;
            }
            cVar.m2611a();
            cVar.m2612b();
            InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 3);
            C25739r c25739r = this.f4681a.get(i10);
            String str = c25739r.f88847o;
            C1255m.m2203q(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: %s", str);
            String str2 = c25739r.f88833a;
            if (str2 == null) {
                cVar.m2612b();
                str2 = cVar.f4733e;
            }
            C25739r.a aVar = new C25739r.a();
            aVar.f88880a = str2;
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
