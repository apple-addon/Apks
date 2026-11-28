package com.apple.android.music.settings2.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1322e;
import p151H0.C1853i;
import p388Sa.C5798e0;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14962j implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C5798e0> f50921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1322e f50922b;

    public C14962j(List list, C1322e c1322e) {
        this.f50921a = list;
        this.f50922b = c1322e;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AccountSettingsSubscriptionFragmentKt.m18989b(C1853i.m3073c(1406377834, true, new C14961i(this.f50921a, this.f50922b), interfaceC25604n2), interfaceC25604n2, 6);
        }
        return Unit.f64582a;
    }
}
