package com.apple.android.music.collection.mediaapi.fragment;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p000A.C0001b;
import p151H0.C1852h;
import p151H0.C1853i;
import p389Sb.C5850E;
import p558b0.C9581A;
import p567b9.C9862N;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11033w0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40491a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f40492b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<String> f40493c;

    public C11033w0(PlaylistEditCoverFragment playlistEditCoverFragment, ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0) {
        this.f40491a = playlistEditCoverFragment;
        this.f40492b = arrayList;
        this.f40493c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-852492242);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = this.f40492b;
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            List list = (List) objMo31795A;
            interfaceC25604n2.mo31804J();
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f40491a;
            C1852h c1852hM3073c = C1853i.m3073c(-185543646, true, new C11030v0(playlistEditCoverFragment), interfaceC25604n2);
            interfaceC25604n2.mo31810P(-852488232);
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditCoverFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9862N(playlistEditCoverFragment, 2, this.f40493c);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n2, -852489959);
            if (objM3c == c26305a) {
                objM3c = new C9581A(1);
                interfaceC25604n2.mo31830t(objM3c);
            }
            interfaceC25604n2.mo31804J();
            C5850E.m8323a(c1852hM3073c, list, false, interfaceC21222a, (InterfaceC21233l) objM3c, interfaceC25604n2, 24582, 4);
        }
        return Unit.f64582a;
    }
}
