package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.p586ui.modal.C15390O0;
import kotlin.Unit;
import p235L1.C3439i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11022s1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40464a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15390O0 f40465b;

    public C11022s1(PlaylistEditFragment playlistEditFragment, C15390O0 c15390o0) {
        this.f40464a = playlistEditFragment;
        this.f40465b = c15390o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1070627116);
            PlaylistEditFragment playlistEditFragment = this.f40464a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
            C15390O0 c15390o0 = this.f40465b;
            boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(c15390o0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3439i(playlistEditFragment, 1, c15390o0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24329I.m30537b((InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
