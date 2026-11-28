package com.apple.android.music.collection2.fragment;

import java.util.List;
import kotlin.Unit;
import p007A7.C0089b;
import p064Ck.C0701l0;
import p112F3.C1255m;
import p389Sb.C5874H2;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11210t implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0089b> f40987a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20585d.a f40988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AlbumPageFragment f40989c;

    public C11210t(List<C0089b> list, C20585d.a aVar, AlbumPageFragment albumPageFragment) {
        this.f40987a = list;
        this.f40988b = aVar;
        this.f40989c = albumPageFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            long jM2189c = C1255m.m2189c(this.f40988b.f66788b);
            interfaceC25604n2.mo31810P(-675526887);
            AlbumPageFragment albumPageFragment = this.f40989c;
            boolean zMo31797C = interfaceC25604n2.mo31797C(albumPageFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0701l0(albumPageFragment, 3);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C5874H2.m8332a(this.f40987a, jM2189c, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
