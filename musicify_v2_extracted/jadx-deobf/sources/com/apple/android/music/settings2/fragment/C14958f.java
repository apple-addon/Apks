package com.apple.android.music.settings2.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p295O1.C4303q;
import p388Sa.C5796d0;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14958f implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5796d0 f50914a;

    public C14958f(C5796d0 c5796d0) {
        this.f50914a = c5796d0;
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
            AccountSettingsSubscriptionFragmentKt.m18993f(C4303q.m6520s(interfaceC25604n2, R.string.account_your_subscription), interfaceC25604n2, 0);
            C5796d0 c5796d0 = this.f50914a;
            AccountSettingsSubscriptionFragmentKt.m18989b(C1853i.m3073c(-1620281740, true, new C14957e(c5796d0), interfaceC25604n2), interfaceC25604n2, 6);
            String str = c5796d0.f19524e;
            if (str != null) {
                AccountSettingsSubscriptionFragmentKt.m18992e(new C25672c(str), interfaceC25604n2, 0);
            }
        }
        return Unit.f64582a;
    }
}
