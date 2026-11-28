package p477X;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p151H0.C1853i;
import p457W.C7326g;
import p457W.C7363y0;
import p457W.C7365z0;
import p457W.InterfaceC7298L;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7518F implements InterfaceC7298L {

    /* JADX INFO: renamed from: a */
    public final C7541d f25499a;

    /* JADX INFO: renamed from: b */
    public final C7515C f25500b;

    /* JADX INFO: renamed from: c */
    public final C7365z0 f25501c;

    public C7518F(C7541d c7541d, C7515C c7515c, C7365z0 c7365z0) {
        this.f25499a = c7541d;
        this.f25500b = c7515c;
        this.f25501c = c7365z0;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: b */
    public final int mo8788b(Object obj) {
        return this.f25501c.mo9768b(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7518F)) {
            return false;
        }
        return C19981l.m26521c(this.f25500b, ((C7518F) obj).f25500b);
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: f */
    public final Object mo8790f(int i10) {
        Object objM9807a = this.f25501c.m9807a(i10);
        return objM9807a == null ? this.f25500b.m9796j(i10) : objM9807a;
    }

    @Override // p457W.InterfaceC7298L
    public final int getItemCount() {
        return this.f25500b.mo8784i().f24968b;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: h */
    public final void mo8791h(final int i10, Object obj, InterfaceC25604n interfaceC25604n, final int i11) {
        final int i12;
        final Object obj2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1201380429);
        int i13 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31797C(obj) ? 32 : 16) | (c25613qMo31819i.mo31809O(this) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i13 & 1, (i13 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            i12 = i10;
            obj2 = obj;
            C0938x.m1633g(obj2, i12, this.f25499a.f25563C, C1853i.m3073c(1142237095, true, new InterfaceC21237p() { // from class: X.D
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C7363y0 c7363y0 = this.f25494a.f25500b.f25493c;
                        int i14 = i10;
                        C7326g c7326gM9806b = c7363y0.m9806b(i14);
                        int i15 = i14 - c7326gM9806b.f24823a;
                        ((C7556s) c7326gM9806b.f24825c).f25677b.invoke(C7524L.f25537a, Integer.valueOf(i15), interfaceC25604n2, 0);
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & 112));
        } else {
            i12 = i10;
            obj2 = obj;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i12, obj2, i11) { // from class: X.E

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f25497b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Object f25498c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i14 = this.f25497b;
                    Object obj5 = this.f25498c;
                    this.f25496a.mo8791h(i14, obj5, (InterfaceC25604n) obj3, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    public final int hashCode() {
        return this.f25500b.hashCode();
    }
}
