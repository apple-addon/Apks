package com.apple.android.music.p586ui.modal;

import ac.C8478e;
import kotlin.Unit;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15403V0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52178a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52179b;

    public C15403V0(String str, boolean z10) {
        this.f52178a = str;
        this.f52179b = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        long j10;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            if (this.f52179b) {
                interfaceC25604n2.mo31810P(-1918268564);
                j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36198h;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1918186352);
                j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
                interfaceC25604n2.mo31804J();
            }
            C8478e.m10974a(null, this.f52178a, null, j10, 0, interfaceC25604n2, 0, 21);
        }
        return Unit.f64582a;
    }
}
