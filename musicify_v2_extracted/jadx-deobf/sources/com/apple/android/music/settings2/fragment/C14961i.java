package com.apple.android.music.settings2.fragment;

import bi.C10076o;
import com.apple.android.music.collection2.fragment.C11193c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1322e;
import p377S.InterfaceC5512A;
import p388Sa.C5798e0;
import p389Sb.C5952S4;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14961i implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C5798e0> f50919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1322e f50920b;

    public C14961i(List list, C1322e c1322e) {
        this.f50919a = list;
        this.f50920b = c1322e;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        C14961i c14961i = this;
        InterfaceC5512A GroupedSection = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(GroupedSection, "$this$GroupedSection");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            List<C5798e0> list = c14961i.f50919a;
            boolean z10 = false;
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C5798e0 c5798e0 = (C5798e0) obj;
                int i12 = i10;
                String str = c5798e0.f19531b;
                interfaceC25604n2.mo31810P(1222032581);
                C1322e c1322e = c14961i.f50920b;
                boolean zMo31809O = interfaceC25604n2.mo31809O(c1322e) | interfaceC25604n2.mo31809O(c5798e0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C11193c(c1322e, 2, c5798e0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C5952S4.m8363a(null, str, c5798e0.f19532c, true, true, false, false, (InterfaceC21222a) objMo31795A, null, null, interfaceC25604n2, 27648, 865);
                interfaceC25604n2.mo31810P(30202585);
                if (i12 != C10076o.m14389s(list)) {
                    AccountSettingsSubscriptionFragmentKt.m18991d(interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                c14961i = this;
                z10 = false;
                i10 = i11;
            }
        }
        return Unit.f64582a;
    }
}
