package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p368Rb.C5068n;
import p389Sb.C6066i;
import p568bc.C9916a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21430a1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11027u0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21430a1 f40475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditCoverFragment f40476b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f40477c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40478d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<String> f40479e;

    public C11027u0(InterfaceC21430a1 interfaceC21430a1, PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2) {
        this.f40475a = interfaceC21430a1;
        this.f40476b = playlistEditCoverFragment;
        this.f40477c = interfaceC25623t0;
        this.f40478d = interfaceC25623t1;
        this.f40479e = interfaceC25623t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
            boolean z10 = !C1708A.m2860Q((String) this.f40477c.getValue());
            long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l;
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f40476b;
            C1852h c1852hM3073c = C1853i.m3073c(-1113439485, true, new C11024t0(playlistEditCoverFragment), interfaceC25604n2);
            interfaceC25604n2.mo31810P(-852571910);
            InterfaceC21430a1 interfaceC21430a1 = this.f40475a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21430a1) | interfaceC25604n2.mo31797C(playlistEditCoverFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                C11021s0 c11021s0 = new C11021s0(interfaceC21430a1, playlistEditCoverFragment, this.f40478d, this.f40479e, 0);
                interfaceC25604n2.mo31830t(c11021s0);
                objMo31795A = c11021s0;
            }
            interfaceC25604n2.mo31804J();
            C6066i.m8408a(c1852hM3073c, (InterfaceC21222a) objMo31795A, z10, j10, interfaceC25604n2, 6, 0);
        }
        return Unit.f64582a;
    }
}
