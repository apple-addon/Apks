package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3034o;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11030v0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40485a;

    public C11030v0(PlaylistEditCoverFragment playlistEditCoverFragment) {
        this.f40485a = playlistEditCoverFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-1541425023);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3034o(5);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
            String string = this.f40485a.getString(R.string.select_cover);
            C19981l.m26524f(string, "getString(...)");
            C23995S5.m30325b(string, interfaceC4280iM30493b, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131064);
        }
        return Unit.f64582a;
    }
}
