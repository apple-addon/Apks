package J3;

import C3.C1004w;
import J4.C1391e1;
import J4.C1394f;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import J4.m4;
import Nj.C1699g;
import android.os.RemoteException;
import p224kb.C5256j;

/* JADX INFO: renamed from: J3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1352n implements C1004w.a, C1391e1.c, G2.e, i4.f, Dh.e, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7968b;

    public /* synthetic */ C1352n(InterfaceC1328b.a aVar, p509z3.W w) {
        this.f7967a = 0;
        this.f7968b = w;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.music.common.O o10 = (com.apple.android.music.common.O) obj;
        ((com.apple.android.music.common.N) this.f7968b).getClass();
        o10.f40600d.getId();
        o10.f40600d.getTitle();
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.a(i10, (Uf.E) this.f7968b);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.U(((C1391e1) this.f7968b).f8499c, i10);
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        Object obj = ((C1394f) this.f7968b).f8552j;
        obj.getClass();
        C1452q2.e eVarZ = g10.z(eVar);
        return g10.f8081e.e(g10.f8087k, eVarZ, (p509z3.G) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f7967a) {
            case 0:
                p509z3.W w = (p509z3.W) this.f7968b;
                ((InterfaceC1328b) obj).onVideoSizeChanged(w);
                int i10 = w.f86692a;
                break;
            default:
                ((z3.F.c) obj).onCues(((m4) this.f7968b).f8813r);
                break;
        }
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n nVar) {
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(Nj.H.a(Xj.b.f26480b), null, null, new C5256j((Mh.a.C0120a) nVar, (String) this.f7968b, null), 3);
    }

    public /* synthetic */ C1352n(Object obj, int i10) {
        this.f7967a = i10;
        this.f7968b = obj;
    }
}
