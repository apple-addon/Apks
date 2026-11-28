package com.apple.android.music.collection.mediaapi.fragment;

import bi.C10083v;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p477X.C7541d;
import p477X.InterfaceC7523K;
import p776n7.C20765a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11015q0 implements InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f40440b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f40441c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f40442d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f40443e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f40444f;

    public C11015q0(PlaylistEditCoverFragment playlistEditCoverFragment, C7541d c7541d, boolean z10, int i10, InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0) {
        this.f40439a = playlistEditCoverFragment;
        this.f40440b = c7541d;
        this.f40441c = z10;
        this.f40442d = i10;
        this.f40443e = interfaceC21233l;
        this.f40444f = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC7523K interfaceC7523K, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC7523K HorizontalPager = interfaceC7523K;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(HorizontalPager, "$this$HorizontalPager");
        HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
        List list = (List) this.f40444f.getValue();
        C20765a.a aVar = list != null ? (C20765a.a) C10083v.m14449e0(iIntValue, list) : null;
        if (aVar != null) {
            boolean z10 = this.f40441c && iIntValue == this.f40442d;
            this.f40439a.m15507s1(aVar, iIntValue, this.f40440b, z10, this.f40443e, interfaceC25604n2, iIntValue2 & 112);
        }
        return Unit.f64582a;
    }
}
