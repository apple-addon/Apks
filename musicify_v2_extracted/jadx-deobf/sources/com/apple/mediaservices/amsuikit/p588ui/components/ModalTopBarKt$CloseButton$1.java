package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import kotlin.Metadata;
import kotlin.Unit;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p559b1.C9743d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ModalTopBarKt$CloseButton$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ InterfaceC21222a<Unit> $onClick;
    final /* synthetic */ long $tint;

    public ModalTopBarKt$CloseButton$1(InterfaceC21222a<Unit> interfaceC21222a, long j10) {
        this.$onClick = interfaceC21222a;
        this.$tint = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        C9743d c9743dM29694b = C23401f.m29694b(SFSymbolDrawables.INSTANCE.getXmark(), interfaceC25604n, 54);
        String strM6520s = C4303q.m6520s(interfaceC25604n, C15686R.string.ax_sign_in_close);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31809O = interfaceC25604n.mo31809O(this.$onClick);
        final InterfaceC21222a<Unit> interfaceC21222a = this.$onClick;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.G
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return ModalTopBarKt$CloseButton$1.invoke$lambda$1$lambda$0(interfaceC21222a);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C23984R1.m30322c(c9743dM29694b, strM6520s, C5589f1.m8203n(C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A, 15), ModalTopButtonStyle.INSTANCE.m32734getIconSizeD9Ej5fM()), this.$tint, interfaceC25604n, 0, 0);
    }
}
