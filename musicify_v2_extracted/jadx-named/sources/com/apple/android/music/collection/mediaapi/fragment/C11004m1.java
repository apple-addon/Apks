package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p064Ck.C0673V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11004m1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f40400a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditFragment f40401b;

    public C11004m1(boolean z10, PlaylistEditFragment playlistEditFragment) {
        this.f40400a = z10;
        this.f40401b = playlistEditFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1070745808);
            PlaylistEditFragment playlistEditFragment = this.f40401b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0673V(playlistEditFragment, 3);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24329I.m30540e(this.f40400a, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
