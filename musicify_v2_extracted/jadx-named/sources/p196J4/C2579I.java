package p196J4;

import android.os.RemoteException;
import java.util.List;
import p047C3.C0519d0;
import p118F9.C1361g;
import p434Uf.AbstractC6765E;
import p987z3.BinderC25730i;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2579I implements C2694e1.c, BinderC2820z1.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8222a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8223b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8224c;

    public /* synthetic */ C2579I(Object obj, int i10, Object obj2) {
        this.f8223b = obj;
        this.f8222a = i10;
        this.f8224c = obj2;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8223b;
        c2694e1.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8224c;
            if (i11 >= list.size()) {
                interfaceC2770r.mo4442q1(c2694e1.f8594c, i10, this.f8222a, new BinderC25730i(aVar.m9128g()));
                return;
            } else {
                aVar.m9111c(((C25744w) list.get(i11)).m32162d(c2694e1.m4354x0(), true));
                i11++;
            }
        }
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        C2812y c2812y = (C2812y) c2694e1;
        if (c2812y.mo4184k()) {
            C1361g c1361g = new C1361g(c2812y, (String) this.f8223b, this.f8222a, (AbstractServiceC2541A1.a) this.f8224c);
            C2806x c2806x = c2812y.f9236J;
            C2806x.a aVar = (C2806x.a) c2806x.f8088d;
            if (aVar != null) {
                C0519d0.m974S(c2806x.f8089e, new RunnableC2794v(c1361g, 0, aVar));
            }
        }
    }
}
