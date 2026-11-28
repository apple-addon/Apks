package p731k8;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0310d0;
import p048C4.C0558f;
import p064Ck.C0661I;
import p064Ck.C0673V;
import p151H0.C1853i;
import p295O1.C4303q;
import p362R5.C5021a;
import p368Rb.C5068n;
import p389Sb.C6167w2;
import p457W.C7296K;
import p558b0.C9653Y0;
import p559b1.C9743d;
import p568bc.C9921f;
import p628f.C18351j;
import p681i.C19025e;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21845c;
import p888u1.C23401f;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19803i1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m26309a(ConcertHubLocationPickerFragment.C12211c c12211c, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1351411845);
        int i11 = (c25613qMo31819i.mo31797C(c12211c) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            c25613qMo31819i.mo31810P(-789623647);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-789620938);
            int i12 = i11 & 14;
            boolean zMo31797C = (i12 == 4) | c25613qMo31819i.mo31797C(interfaceC9131C);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0661I(interfaceC9131C, 5, c12211c);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(interfaceC9131C, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            C19025e c19025e = new C19025e();
            c25613qMo31819i.mo31810P(-789605149);
            boolean z10 = i12 == 4;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0310d0(c12211c, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C18351j c18351jM9764g = C7296K.m9764g(c19025e, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.concerts_bubbletip_button_locationfill, c25613qMo31819i, 54);
            c25613qMo31819i.mo31810P(-789595233);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c18351jM9764g);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C0673V(c18351jM9764g, 7);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C19832q1.m26324a(null, c9743dM29694b, (InterfaceC21222a) objMo31795A4, false, true, false, c25613qMo31819i, 221190, 8);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                c25613qMo31819i.mo31810P(-789588011);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (objMo31795A5 == c26305a) {
                    objMo31795A5 = new C19791f1(interfaceC25623t0, 0);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                C19815l1.m26316a((InterfaceC21222a) objMo31795A5, c25613qMo31819i, 6);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9653Y0(c12211c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26310b(C19329C c19329c, final InterfaceC21233l<? super C19329C, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        final C19329C c19329c2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(535597175);
        int i11 = (c25613qMo31819i.mo31809O(c19329c) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c19329c2 = c19329c;
        } else {
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.concerts_bubbletip_button_locationfill, c25613qMo31819i, 54);
            c25613qMo31819i.mo31810P(1889012855);
            boolean z10 = (i11 & 112) == 32;
            int i12 = i11 & 14;
            boolean z11 = z10 | (i12 == 4);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5021a(interfaceC21233l, 2, c19329c);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c19329c2 = c19329c;
            C19832q1.m26324a(c19329c2, c9743dM29694b, (InterfaceC21222a) objMo31795A, false, true, true, c25613qMo31819i, i12 | 221184, 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC21233l, i10) { // from class: k8.e1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f63964b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C19803i1.m26310b(this.f63963a, this.f63964b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26311c(InterfaceC21233l onUpdateSelection, C19329C c19329c, ConcertHubLocationPickerFragment.C12211c c12211c, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-526006555);
        if ((((c25613qMo31819i.mo31797C(onUpdateSelection) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c19329c) ? 32 : 16) | (c25613qMo31819i.mo31797C(c12211c) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C19856y1.m26331a(C4303q.m6520s(c25613qMo31819i, R.string.nearby_location), null, null, C1853i.m3073c(-184401326, true, new C19799h1(c12211c, c19329c, onUpdateSelection), c25613qMo31819i), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k, c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6167w2(onUpdateSelection, c19329c, c12211c, i10);
        }
    }
}
