package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p368Rb.C5068n;
import p379S1.C5684H;
import p568bc.C9921f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23996T;
import p920w0.C24133l;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15465s0 {

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52393a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f52394b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21222a<Unit> f52395c;

        public a(String str, String str2, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f52393a = str;
            this.f52394b = str2;
            this.f52395c = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23996T.m30327a(null, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36225a, null, null, null, C1853i.m3073c(124471090, true, new C15463r0(this.f52393a, this.f52394b, this.f52395c), interfaceC25604n2), interfaceC25604n2, 196608, 29);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m19264a(final String str, final String str2, InterfaceC21222a<Unit> onDismissRequest, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21222a<Unit> interfaceC21222a;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2108637114);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(onDismissRequest) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onDismissRequest;
        } else {
            interfaceC21222a = onDismissRequest;
            C24133l.m30392d(interfaceC21222a, null, new C5684H(5, false, false), C1853i.m3073c(-1884467392, true, new a(str, str2, onDismissRequest), c25613qMo31819i), c25613qMo31819i, ((i11 >> 6) & 14) | 3456, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, interfaceC21222a, i10) { // from class: com.apple.android.music.ui.modal.q0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f52382a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f52383b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f52384c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f52383b;
                    InterfaceC21222a interfaceC21222a2 = this.f52384c;
                    C15465s0.m19264a(this.f52382a, str3, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
