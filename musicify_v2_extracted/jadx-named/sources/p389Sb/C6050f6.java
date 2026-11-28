package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2505j;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p862s0.C23009e;
import p920w0.C23984R1;
import p921w1.C24281v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.f6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6050f6 {
    /* JADX INFO: renamed from: a */
    public static final void m8406a(final InterfaceC4280i interfaceC4280i, final long j10, String str, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        String strM6520s;
        int i11;
        final String str2;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2144611513);
        int i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | 128 | (c25613qMo31819i.mo31797C(onClick) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str2 = str;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.ax_song_menu_options);
                i11 = i12 & (-897);
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-897);
                strM6520s = str;
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(2064347919);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(2064350505);
            boolean z10 = (i11 & 7168) == 2048;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6026c6(0, onClick);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(interfaceC4280i, interfaceC4709k, null, false, null, (InterfaceC21222a) objMo31795A2, 28);
            c25613qMo31819i.mo31810P(2064352255);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM6520s);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C6034d6(strM6520s, 0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM4800b, false, (InterfaceC21233l) objMo31795A3);
            C9743d c9743dM14050b = C23009e.f76896a;
            if (c9743dM14050b == null) {
                C9743d.a aVar = new C9743d.a("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i13 = C9751l.f35502a;
                C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
                C9744e c9744e = new C9744e();
                c9744e.m14056f(12.0f, 8.0f);
                c9744e.m14052b(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c9744e.m14058h(-0.9f, -2.0f, -2.0f, -2.0f);
                c9744e.m14058h(-2.0f, 0.9f, -2.0f, 2.0f);
                c9744e.m14058h(0.9f, 2.0f, 2.0f, 2.0f);
                c9744e.m14051a();
                c9744e.m14056f(12.0f, 10.0f);
                c9744e.m14052b(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                c9744e.m14058h(0.9f, 2.0f, 2.0f, 2.0f);
                c9744e.m14058h(2.0f, -0.9f, 2.0f, -2.0f);
                c9744e.m14058h(-0.9f, -2.0f, -2.0f, -2.0f);
                c9744e.m14051a();
                c9744e.m14056f(12.0f, 16.0f);
                c9744e.m14052b(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                c9744e.m14058h(0.9f, 2.0f, 2.0f, 2.0f);
                c9744e.m14058h(2.0f, -0.9f, 2.0f, -2.0f);
                c9744e.m14058h(-0.9f, -2.0f, -2.0f, -2.0f);
                c9744e.m14051a();
                C9743d.a.m14049a(aVar, c9744e.f35392a, c6997i0);
                c9743dM14050b = aVar.m14050b();
                C23009e.f76896a = c9743dM14050b;
            }
            C23984R1.m30322c(c9743dM14050b, null, interfaceC4280iM30493b, j10, c25613qMo31819i, ((i11 << 6) & 7168) | 48, 0);
            str2 = strM6520s;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, str2, onClick, i10) { // from class: Sb.e6

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20400b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f20401c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f20402d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f20401c;
                    InterfaceC21222a interfaceC21222a = this.f20402d;
                    C6050f6.m8406a(this.f20399a, this.f20400b, str3, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
