package com.apple.android.music.settings2.fragment;

import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p388Sa.C5796d0;
import p389Sb.C6164w;
import p418U.InterfaceC6518d;
import p449Vb.C7160t0;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14959g implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5796d0 f50915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6164w f50916b;

    public C14959g(C5796d0 c5796d0, C6164w c6164w) {
        this.f50915a = c5796d0;
        this.f50916b = c6164w;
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
            AccountSettingsSubscriptionFragmentKt.m18994g(interfaceC25604n2, 0);
            C5796d0 c5796d0 = this.f50915a;
            String str = c5796d0.f19525f;
            interfaceC25604n2.mo31810P(-545734937);
            if (str != null) {
                AccountSettingsSubscriptionFragmentKt.m18993f(str, interfaceC25604n2, 0);
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            if (!((Collection) c5796d0.f19526g).isEmpty()) {
                AccountSettingsSubscriptionFragmentKt.m18989b(C1853i.m3073c(458026494, true, new C7160t0(c5796d0, 1, this.f50916b), interfaceC25604n2), interfaceC25604n2, 6);
            }
        }
        return Unit.f64582a;
    }
}
