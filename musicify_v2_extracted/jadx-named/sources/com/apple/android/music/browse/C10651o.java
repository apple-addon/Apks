package com.apple.android.music.browse;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0300X;
import p368Rb.C5068n;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10651o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39557b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f39558c;

    public /* synthetic */ C10651o(Object obj, int i10, Object obj2) {
        this.f39556a = i10;
        this.f39557b = obj;
        this.f39558c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f39556a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C25520F.m31681a(C5068n.f17222a.mo31680b((BlurTarget) this.f39557b), C10638b.f39528a, interfaceC25604n, 56);
                    C10649m c10649m = C10649m.f39549a;
                    interfaceC25604n.mo31810P(1593042004);
                    TopChartsFragment topChartsFragment = (TopChartsFragment) this.f39558c;
                    boolean zMo31797C = interfaceC25604n.mo31797C(topChartsFragment);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C0300X(topChartsFragment, 3);
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    interfaceC25604n.mo31804J();
                    c10649m.m15254a((InterfaceC21233l) objMo31795A, interfaceC25604n, 48);
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    boolean zIsEmptyState = ((PlaylistEditViewModel) this.f39557b).isEmptyState(interfaceC25604n2, 0);
                    Context context = (Context) this.f39558c;
                    String string = zIsEmptyState ? context.getString(R.string.anthem_emptystate_search_hint) : context.getString(R.string.anthem_search_hint);
                    C19981l.m26522d(string);
                    C23995S5.m30325b(string, null, C7017y.m9469b(((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, 0.7f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
                }
                break;
        }
        return Unit.f64582a;
    }
}
