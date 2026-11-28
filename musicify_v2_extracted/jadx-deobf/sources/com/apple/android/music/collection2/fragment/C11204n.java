package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5058d;
import p508Yb.C7967a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p894u7.C23429g;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11204n implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5058d f40967a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlbumPageFragment f40968b;

    public C11204n(C5058d c5058d, AlbumPageFragment albumPageFragment) {
        this.f40967a = c5058d;
        this.f40968b = albumPageFragment;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i modifier = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C5058d c5058d = this.f40967a;
            interfaceC25604n2.mo31810P(-1874729403);
            AlbumPageFragment albumPageFragment = this.f40968b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(albumPageFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C7967a(albumPageFragment, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23429g.m29721a(modifier, c5058d.f17212f, (InterfaceC21222a) objMo31795A, interfaceC25604n2, iIntValue & 14);
        }
        return Unit.f64582a;
    }
}
