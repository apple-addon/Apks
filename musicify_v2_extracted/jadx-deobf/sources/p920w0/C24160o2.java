package p920w0;

import android.content.Context;
import android.view.Window;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p048C4.C0558f;
import p379S1.InterfaceC5685I;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.o2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24160o2 extends AbstractC21428a implements InterfaceC5685I {

    /* JADX INFO: renamed from: k */
    public final Window f81358k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f81359l;

    /* JADX INFO: renamed from: x */
    public boolean f81360x;

    public C24160o2(Context context, Window window) {
        super(context, null, 6, 0);
        this.f81358k = window;
        this.f81359l = C0558f.m1093h(C24187s0.f81523a);
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: a */
    public final void mo8275a(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(576708319);
        int i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            ((InterfaceC21237p) this.f81359l.getValue()).invoke(c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.n2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f81226a.mo8275a((InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    @Override // p808p1.AbstractC21428a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f81360x;
    }

    @Override // p379S1.InterfaceC5685I
    public final Window getWindow() {
        return this.f81358k;
    }
}
