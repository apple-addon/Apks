package p817pc;

import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p480X2.C7607j;
import p520Z2.C8115f;
import p651g3.C18637B;
import p651g3.C18640E;
import p759m3.AbstractC20570b;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21613o {
    /* JADX INFO: renamed from: a */
    public static final void m28292a(final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-99857849);
        if ((i10 & 1) == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            f10 = C21181b.f69030x;
            C8115f.m10636a(new RemoteViews(((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getPackageName(), R.layout.appwidget_empty_list_item), C18637B.m24774g(new C18640E(AbstractC20570b.e.f66732a)), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f10, i10) { // from class: pc.n

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ float f70211a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C21613o.m28292a(this.f70211a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
