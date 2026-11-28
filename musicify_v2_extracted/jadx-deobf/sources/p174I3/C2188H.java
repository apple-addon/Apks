package p174I3;

import p047C3.C0549w;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p196J4.ExecutorC2640U1;
import p196J4.RunnableC2671a2;
import p533Zf.InterfaceFutureC8297q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2188H implements C0549w.a, BinderC2721i4.f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7051b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7052c;

    public /* synthetic */ C2188H(int i10, int i11, AbstractServiceC2541A1.a aVar, String str) {
        this.f7051b = str;
        this.f7050a = i11;
        this.f7052c = aVar;
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C2677b2 c2677b2 = (C2677b2) c2572g2;
        C2767q2.e eVarM4235z = c2677b2.m4235z(eVar);
        AbstractServiceC2541A1.b.InterfaceC25967b interfaceC25967b = c2677b2.f8535H;
        AbstractServiceC2541A1.b bVar = c2677b2.f8534G;
        String str = (String) this.f7051b;
        int i11 = this.f7050a;
        InterfaceFutureC8297q interfaceFutureC8297qMo4063l = interfaceC25967b.mo4063l(bVar, eVarM4235z, str, i11, (AbstractServiceC2541A1.a) this.f7052c);
        interfaceFutureC8297qMo4063l.mo8594o(new RunnableC2671a2(c2677b2, interfaceFutureC8297qMo4063l, eVar, i11), new ExecutorC2640U1(c2677b2));
        return interfaceFutureC8297qMo4063l;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        int i10 = this.f7050a;
        cVar.onPositionDiscontinuity(i10);
        cVar.onPositionDiscontinuity((InterfaceC25705F.d) this.f7051b, (InterfaceC25705F.d) this.f7052c, i10);
    }

    public /* synthetic */ C2188H(InterfaceC25705F.d dVar, InterfaceC25705F.d dVar2, int i10) {
        this.f7050a = i10;
        this.f7051b = dVar;
        this.f7052c = dVar2;
    }
}
