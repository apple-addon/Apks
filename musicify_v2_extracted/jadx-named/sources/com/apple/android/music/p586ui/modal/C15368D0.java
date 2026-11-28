package com.apple.android.music.p586ui.modal;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.InterfaceC5577b1;
import p568bc.C9916a;
import p568bc.C9921f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C23871B;
import p920w0.C23941L;
import p920w0.C23995S5;
import p920w0.C24156n6;
import p920w0.C24164o6;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15368D0 {

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52038a;

        public a(String str) {
            this.f52038a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f52038a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C24156n6) interfaceC25604n2.mo31835y(C24164o6.f81381a)).f81260h, interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m19250a(String label, InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C19981l.m26525g(label, "label");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-388421377);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(label) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f10 = C15385M.f52106a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5550O0.m8151i(interfaceC4280iM8194e, f10, C15385M.f52107b, f10, f10), C15385M.f52108c);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23941L.m30292a(onClick, interfaceC4280iM8195f, false, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36234j, new C23871B(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36213w, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A), null, null, null, null, C1853i.m3073c(-1339780337, true, new a(label), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | C16311C.ENCODING_PCM_32BIT, 484);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15366C0(i10, 0, label, onClick);
        }
    }
}
