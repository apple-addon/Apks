package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p012Ac.C0114a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10961b1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40267b;

    public C10961b1(PlaylistEditFragment playlistEditFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f40266a = playlistEditFragment;
        this.f40267b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1449016319);
            PlaylistEditFragment playlistEditFragment = this.f40266a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0114a(playlistEditFragment, 4);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC25623t0 interfaceC25623t0 = this.f40267b;
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            playlistEditFragment.m15523v1((InterfaceC21233l) objMo31795A, ((Number) interfaceC25623t0.getValue()).intValue(), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
