package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p398T0.InterfaceC6251o;
import p567b9.C9862N;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p927w7.C24323C;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10965c1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6251o f40273b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f40274c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40275d;

    public C10965c1(PlaylistEditFragment playlistEditFragment, InterfaceC6251o interfaceC6251o, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f40272a = playlistEditFragment;
        this.f40273b = interfaceC6251o;
        this.f40274c = interfaceC25623t0;
        this.f40275d = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC25623t0 interfaceC25623t0 = this.f40274c;
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            int iIntValue = ((Number) interfaceC25623t0.getValue()).intValue();
            boolean zBooleanValue = this.f40275d.getValue().booleanValue();
            PlaylistEditFragment playlistEditFragment = this.f40272a;
            boolean zIsAnthemEnabled = playlistEditFragment.m15517A1().isAnthemEnabled();
            interfaceC25604n2.mo31810P(-1448992749);
            InterfaceC6251o interfaceC6251o = this.f40273b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC6251o) | interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9862N(interfaceC6251o, 3, playlistEditFragment);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24323C.m30533b((InterfaceC21222a) objMo31795A, zBooleanValue, zIsAnthemEnabled, iIntValue, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
