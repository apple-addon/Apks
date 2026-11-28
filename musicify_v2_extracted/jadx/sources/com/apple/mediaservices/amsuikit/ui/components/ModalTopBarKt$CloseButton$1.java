package com.apple.mediaservices.amsuikit.ui.components;

import K.U;
import S.C2062f1;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ModalTopBarKt$CloseButton$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ p308oi.a<Unit> $onClick;
    final /* synthetic */ long $tint;

    public ModalTopBarKt$CloseButton$1(p308oi.a<Unit> aVar, long j10) {
        this.$onClick = aVar;
        this.$tint = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        p025b1.d dVarB = p411u1.f.b(SFSymbolDrawables.INSTANCE.getXmark(), interfaceC6988n, 54);
        String strS = O1.q.s(interfaceC6988n, R.string.ax_sign_in_close);
        O0.i.a aVar = O0.i.a.f14365a;
        interfaceC6988n.P(5004770);
        boolean zO = interfaceC6988n.O(this.$onClick);
        final p308oi.a<Unit> aVar2 = this.$onClick;
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.G
                @Override // p308oi.a
                public final Object invoke() {
                    return ModalTopBarKt$CloseButton$1.invoke$lambda$1$lambda$0(aVar2);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        R1.c(dVarB, strS, C2062f1.n(U.c(aVar, false, null, null, (p308oi.a) objA, 15), ModalTopButtonStyle.INSTANCE.m429getIconSizeD9Ej5fM()), this.$tint, interfaceC6988n, 0, 0);
    }
}
