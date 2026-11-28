package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p116F7.C1324g;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p368Rb.C5068n;
import p388Sa.C5796d0;
import p418U.InterfaceC6518d;
import p438V0.C6989e0;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14960h implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5796d0 f50917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1324g f50918b;

    public C14960h(C5796d0 c5796d0, C1324g c1324g) {
        this.f50917a = c5796d0;
        this.f50918b = c1324g;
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
            C5796d0 c5796d0 = this.f50917a;
            if (c5796d0.f19527h != null) {
                interfaceC25604n2.mo31810P(263244919);
                AccountSettingsSubscriptionFragmentKt.m18988a(c5796d0.f19527h, this.f50918b, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                String str = c5796d0.f19528i;
                if (str != null) {
                    interfaceC25604n2.mo31810P(263477822);
                    interfaceC25604n2.mo31810P(1719297457);
                    int i10 = C25672c.f88263e;
                    C25672c c25672cM32031a = C25683n.m32031a(str, new C25660S(new C25654L(((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9988c, (C6989e0) null, 61438), 14), 4);
                    interfaceC25604n2.mo31804J();
                    AccountSettingsSubscriptionFragmentKt.m18992e(c25672cM32031a, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(263560468);
                    interfaceC25604n2.mo31804J();
                }
            }
        }
        return Unit.f64582a;
    }
}
