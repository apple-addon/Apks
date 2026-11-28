package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22656tb;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10936T1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40211a;

    public C10936T1(PlaylistFragment playlistFragment) {
        this.f40211a = playlistFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17222a;
            PlaylistFragment playlistFragment = this.f40211a;
            AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
            if (abstractC22656tb == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            C25520F.m31681a(c25519e1.mo31680b(abstractC22656tb.f75270X), C1853i.m3073c(47034909, true, new C10925S1(playlistFragment), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
