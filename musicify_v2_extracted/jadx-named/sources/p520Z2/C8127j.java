package p520Z2;

import android.content.Context;
import android.os.Bundle;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p480X2.C7607j;
import p803oi.InterfaceC21237p;
import p822q0.C21764S;
import p822q0.C21840z0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25551T;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Z2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8127j implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28169c;

    public /* synthetic */ C8127j(Object obj, int i10, Object obj2) {
        this.f28167a = i10;
        this.f28168b = obj;
        this.f28169c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f28167a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if ((iIntValue & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C25519E1 c25519e1 = C7607j.f25862b;
                    Context context = (Context) this.f28168b;
                    C25545P0 c25545p0Mo31680b = c25519e1.mo31680b(context);
                    C25519E1 c25519e2 = C7607j.f25864d;
                    C8133l c8133l = (C8133l) this.f28169c;
                    C25545P0 c25545p0Mo31680b2 = c25519e2.mo31680b(c8133l.f28189f);
                    C25551T c25551t = C8055D.f28018a;
                    Bundle bundle = (Bundle) c8133l.f28194k.getValue();
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    C25520F.m31682b(new C25545P0[]{c25545p0Mo31680b, c25545p0Mo31680b2, c25551t.mo31680b(bundle), C7607j.f25863c.mo31680b(c8133l.f28193j.getValue())}, C1853i.m3073c(-1811403166, true, new C8130k(c8133l, context), interfaceC25604n), interfaceC25604n, 56);
                }
                break;
            default:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C25520F.m31681a(C21840z0.f71053a.mo31680b((C21764S) this.f28168b), (C1852h) this.f28169c, interfaceC25604n, 8);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
