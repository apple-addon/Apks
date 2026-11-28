package p561b3;

import bi.C10076o;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p438V0.C7017y;
import p457W.C7359w0;
import p651g3.C18641a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p822q0.C21817o;
import p822q0.C21819p;
import p822q0.C21833w;
import p822q0.C21835x;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25551T;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9766i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35553a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35554b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35555c;

    public /* synthetic */ C9766i(Object obj, int i10, Object obj2) {
        this.f35553a = i10;
        this.f35554b = obj;
        this.f35555c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35553a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    int i10 = 0;
                    for (Object obj3 : (ArrayList) this.f35554b) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        Pair pair = (Pair) obj3;
                        Long l = (Long) pair.component1();
                        InterfaceC21238q interfaceC21238q = (InterfaceC21238q) pair.component2();
                        Long l10 = (l == null || l.longValue() != Long.MIN_VALUE) ? l : null;
                        long jLongValue = l10 != null ? l10.longValue() : (-4611686018427387904L) - ((long) i10);
                        if (jLongValue == Long.MIN_VALUE) {
                            throw new IllegalStateException("Implicit list item ids exhausted.");
                        }
                        C9777t.m14083b(jLongValue, (C18641a) this.f35555c, C1853i.m3073c(1419565165, true, new C9767j(interfaceC21238q, 0), interfaceC25604n), interfaceC25604n, C13449BR.showDescription);
                        i10 = i11;
                    }
                }
                return Unit.f64582a;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C25551T c25551t = C21833w.f71025a;
                    long j10 = ((C7017y) interfaceC25604n2.mo31835y(C21835x.f71034a)).f23614a;
                    C25545P0 c25545p0Mo31680b = c25551t.mo31680b(Float.valueOf((!((C21817o) interfaceC25604n2.mo31835y(C21819p.f70954a)).m28497d() ? ((double) C1255m.m2179D(j10)) < 0.5d : ((double) C1255m.m2179D(j10)) > 0.5d) ? 0.87f : 1.0f));
                    final C1852h c1852h = (C1852h) this.f35555c;
                    final C1852h c1852h2 = (C1852h) this.f35554b;
                    C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(1236486620, true, new InterfaceC21237p() { // from class: q0.O0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj4, Object obj5) {
                            InterfaceC25604n interfaceC25604n3 = (InterfaceC25604n) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            if (interfaceC25604n3.mo31829s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                C21800g1.m28486a(((C21803h1) interfaceC25604n3.mo31835y(C21806i1.f70900b)).f70889j, C1853i.m3073c(1789628237, true, new C7359w0(c1852h2, c1852h, 2), interfaceC25604n3), interfaceC25604n3, 48);
                            } else {
                                interfaceC25604n3.mo31803I();
                            }
                            return Unit.f64582a;
                        }
                    }, interfaceC25604n2), interfaceC25604n2, 56);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                return Unit.f64582a;
        }
    }
}
