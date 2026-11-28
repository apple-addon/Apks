package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13041w0 implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12891H f46035a;

    public C13041w0(C12891H c12891h) {
        this.f46035a = c12891h;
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
            C12891H c12891h = this.f46035a;
            C23995S5.m30325b(c12891h.f45573d, null, C23396a.m29690a(interfaceC25604n2, R.color.white), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
        }
        return Unit.f64582a;
    }
}
