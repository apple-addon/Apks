package I3;

import C3.C1004w;
import J4.A1;
import J4.C1377b2;
import J4.C1452q2;
import J4.G2;
import J4.RunnableC1372a2;
import J4.U1;
import J4.i4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements C1004w.a, i4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6984c;

    public /* synthetic */ H(int i10, int i11, A1.a aVar, String str) {
        this.f6983b = str;
        this.f6982a = i11;
        this.f6984c = aVar;
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        C1377b2 c1377b2 = (C1377b2) g10;
        C1452q2.e eVarZ = c1377b2.z(eVar);
        A1.b.InterfaceC0072b interfaceC0072b = c1377b2.f8440H;
        A1.b bVar = c1377b2.f8439G;
        String str = (String) this.f6983b;
        int i11 = this.f6982a;
        Zf.q qVarL = interfaceC0072b.l(bVar, eVarZ, str, i11, (A1.a) this.f6984c);
        qVarL.o(new RunnableC1372a2(c1377b2, qVarL, eVar, i11), new U1(c1377b2));
        return qVarL;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        int i10 = this.f6982a;
        cVar.onPositionDiscontinuity(i10);
        cVar.onPositionDiscontinuity((z3.F.d) this.f6983b, (z3.F.d) this.f6984c, i10);
    }

    public /* synthetic */ H(z3.F.d dVar, z3.F.d dVar2, int i10) {
        this.f6982a = i10;
        this.f6983b = dVar;
        this.f6984c = dVar2;
    }
}
