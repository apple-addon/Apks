package p196J4;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10560F0;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.util.List;
import p047C3.InterfaceC0540o;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.AbstractC6837z0;
import p987z3.BinderC25730i;
import p987z3.C25713N;
import p987z3.C25714O;
import p987z3.C25715P;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2604N implements C2694e1.c, InterfaceC0540o, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8286b;

    public /* synthetic */ C2604N(Object obj, Object obj2) {
        this.f8285a = obj;
        this.f8286b = obj2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        C2751n4 c2751n4 = (C2751n4) obj;
        BinderC2721i4 binderC2721i4 = (BinderC2721i4) this.f8285a;
        binderC2721i4.getClass();
        C25715P c25715pMo8947b = (C25715P) this.f8286b;
        AbstractC6767G<C25713N, C25714O> abstractC6767G = c25715pMo8947b.f88527H;
        if (!abstractC6767G.isEmpty()) {
            C25715P.b bVarMo8948c = c25715pMo8947b.mo8944a().mo8948c();
            AbstractC6837z0<C25714O> it = abstractC6767G.values().iterator();
            while (it.hasNext()) {
                C25714O next = it.next();
                C25713N c25713n = (C25713N) binderC2721i4.f8726j.f23111h.get(next.f88479a.f88473b);
                if (c25713n == null || next.f88479a.f88472a != c25713n.f88472a) {
                    bVarMo8948c.mo8946a(next);
                } else {
                    bVarMo8948c.mo8946a(new C25714O(c25713n, next.f88480b));
                }
            }
            c25715pMo8947b = bVarMo8948c.mo8947b();
        }
        c2751n4.mo4082M(c25715pMo8947b);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f8286b;
        BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$11((String) this.f8285a, baseProfileEpoxyController, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8285a;
        c2694e1.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8286b;
            if (i11 >= list.size()) {
                interfaceC2770r.mo4422Y(c2694e1.f8594c, i10, new BinderC25730i(aVar.m9128g()));
                return;
            } else {
                aVar.m9111c(((C25744w) list.get(i11)).m32162d(c2694e1.m4354x0(), true));
                i11++;
            }
        }
    }
}
