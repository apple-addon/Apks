package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21481r1;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24344Y {
    /* JADX INFO: renamed from: a */
    public static final void m30544a(final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        String string;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-360294531);
        if ((((c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            c25613qMo31819i.mo31810P(48201431);
            float fMo6322q1 = interfaceC4289c.mo6322q1((int) (((InterfaceC21481r1) c25613qMo31819i.mo31835y(C21471o0.f69663t)).mo28150a() & 4294967295L)) * 0.12f;
            c25613qMo31819i.m31917Y(false);
            if (z10) {
                c25613qMo31819i.mo31810P(1494461115);
                string = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getString(R.string.playlist_edit_emptystate_guidance);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1494556626);
                string = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getString(R.string.playlist_edit_emptystate_guidance_noanthem);
                c25613qMo31819i.m31917Y(false);
            }
            C19981l.m26522d(string);
            float f10 = 36;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(string, C5550O0.m8151i(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), f10, fMo6322q1, f10, 0), C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B, 0.65f), C4303q.m6512k(16), null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613qMo31819i), c25613q, 24576, 0, 130024);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, i10) { // from class: w7.X

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f82277a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24344Y.m30544a(this.f82277a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
