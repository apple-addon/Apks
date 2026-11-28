package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11034w1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40494a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40495b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f40496c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f40497d;

    public C11034w1(PlaylistEditFragment playlistEditFragment, InterfaceC25623t0 interfaceC25623t0, InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l) {
        this.f40494a = playlistEditFragment;
        this.f40495b = interfaceC25623t0;
        this.f40496c = interfaceC4052G;
        this.f40497d = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1070619961);
            final PlaylistEditFragment playlistEditFragment = this.f40494a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
            final InterfaceC25623t0 interfaceC25623t0 = this.f40495b;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC25623t0);
            final InterfaceC4052G interfaceC4052G = this.f40496c;
            boolean zMo31797C2 = zMo31809O | interfaceC25604n2.mo31797C(interfaceC4052G);
            final InterfaceC21233l<Boolean, Unit> interfaceC21233l = this.f40497d;
            boolean zMo31809O2 = zMo31797C2 | interfaceC25604n2.mo31809O(interfaceC21233l);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.t1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        int iIntValue = ((Number) interfaceC25623t0.getValue()).intValue();
                        final InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                        final InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                        final PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        C10964c0.m15553a(playlistEditFragment2, iIntValue, new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.u1
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C11031v1(playlistEditFragment2, interfaceC21233l2, null), 3);
                                return Unit.f64582a;
                            }
                        });
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24329I.m30536a((InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
