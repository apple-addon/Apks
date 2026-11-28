package p389Sb;

import android.graphics.drawable.Drawable;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0687e0;
import p212K.C2942A0;
import p212K.C2980U;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6992g;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p787o2.C21041b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.M2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5909M2 {
    /* JADX INFO: renamed from: a */
    public static final void m8341a(final Drawable appDrawable, final float f10, final String str, final InterfaceC21222a<Unit> onClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(appDrawable, "appDrawable");
        C19981l.m26525g(onClicked, "onClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(300233);
        int i11 = i10 | (c25613qMo31819i.mo31797C(appDrawable) ? 4 : 2) | (c25613qMo31819i.mo31814d(f10) ? 32 : 16) | (c25613qMo31819i.mo31809O(str) ? 256 : 128) | (c25613qMo31819i.mo31797C(onClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(aVar, f10);
            c25613qMo31819i.mo31810P(1128082587);
            boolean z10 = (i11 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0687e0(onClicked, 3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8208s, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C2942A0.m4781c(new C6992g(C21041b.m27806b(appDrawable, 0, 0, 7)), null, C5550O0.m8152j(aVar, 0.0f, C6133r3.f20700a, 0.0f, C6133r3.f20701b, 5), null, c25613qMo31819i, C13449BR.textColorOverride, C13449BR.isProfileEditMode);
            C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 2, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36238B.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 6) & 14, 196608, 97274);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(appDrawable, f10, str, onClicked, i10) { // from class: Sb.L2

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Drawable f19867a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ float f19868b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f19869c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f19870d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str2 = this.f19869c;
                    InterfaceC21222a interfaceC21222a = this.f19870d;
                    C5909M2.m8341a(this.f19867a, this.f19868b, str2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
