package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p377S.InterfaceC5512A;
import p388Sa.C5796d0;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14957e implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5796d0 f50913a;

    public C14957e(C5796d0 c5796d0) {
        this.f50913a = c5796d0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A GroupedSection = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(GroupedSection, "$this$GroupedSection");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AccountSettingsSubscriptionFragmentKt.m18995h(this.f50913a, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
