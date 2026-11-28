package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p419U0.C6544d;
import p487Xa.C7752a;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p757m1.C20534n0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p862s0.C23007c;
import p888u1.C23401f;
import p920w0.C23908G1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24014V3;
import p920w0.C24134l0;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19783d1 {

    /* JADX INFO: renamed from: k8.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f63954a;

        public a(String str) {
            this.f63954a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f63954a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36261o.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.d1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63955a;

        public b(boolean z10) {
            this.f63955a = z10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else if (this.f63955a) {
                interfaceC25604n2.mo31810P(-1252977566);
                C23984R1.m30322c(C23401f.m29694b(R.drawable.concerts_bubbletip_button_locationfill, interfaceC25604n2, 54), null, null, 0L, interfaceC25604n2, 48, 12);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1252853225);
                C23984R1.m30322c(C23007c.m29346a(), null, null, 0L, interfaceC25604n2, 48, 12);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26305a(final String filterLabel, final boolean z10, InterfaceC21222a<Unit> interfaceC21222a, final boolean z11, final InterfaceC21233l<? super C6544d, Unit> onPositioned, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final InterfaceC21222a<Unit> onShowPicker = interfaceC21222a;
        C19981l.m26525g(filterLabel, "filterLabel");
        C19981l.m26525g(onShowPicker, "onShowPicker");
        C19981l.m26525g(onPositioned, "onPositioned");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2128091832);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(filterLabel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onShowPicker) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onPositioned) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "concert_hub_location_filter_chip", c25613qMo31819i);
            c25613qMo31819i.mo31810P(1329391777);
            boolean z12 = (i11 & 57344) == 16384;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z12 || objMo31795A == c26305a) {
                objMo31795A = new C19775b1(onPositioned, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM19296b, (InterfaceC21233l) objMo31795A);
            float f10 = C23908G1.f79968a;
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l;
            long j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l;
            long j12 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J;
            long j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p;
            long j14 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            int i12 = i11;
            C24014V3 c24014v3M30283a = C23908G1.m30283a(j13, j14, 0L, j12, j10, j11, c25613qMo31819i, 2428);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            c25613qMo31819i.mo31810P(1329399399);
            boolean zMo31797C = ((i12 & 896) == 256) | c25613qMo31819i.mo31797C(interfaceC3945q);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                onShowPicker = interfaceC21222a;
                objMo31795A2 = new C7752a(onShowPicker, 3, interfaceC3945q);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                onShowPicker = interfaceC21222a;
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24134l0.m30394b(z10, (InterfaceC21222a) objMo31795A2, C1853i.m3073c(-1707265675, true, new a(filterLabel), c25613qMo31819i), interfaceC4280iM27074a, z10, C1853i.m3073c(578378258, true, new b(z11), c25613qMo31819i), c8364g, c24014v3M30283a, null, null, c25613q, ((i12 >> 3) & 14) | 196992 | ((i12 << 9) & 57344), 3648);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.c1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C19783d1.m26305a(filterLabel, z10, onShowPicker, z11, onPositioned, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
