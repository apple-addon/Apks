package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15476y implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52429a;

    public C15476y(String str) {
        this.f52429a = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String str = this.f52429a;
            if (str != null) {
                C23995S5.m30325b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
            }
        }
        return Unit.f64582a;
    }
}
