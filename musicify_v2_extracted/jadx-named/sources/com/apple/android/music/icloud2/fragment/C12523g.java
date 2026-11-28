package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p388Sa.C5775L;
import p548a9.C8462s;
import p567b9.C9896q;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12523g implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<String> f44671a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<String> f44672b;

    public C12523g(InterfaceC25623t0<String> interfaceC25623t0, InterfaceC25623t0<String> interfaceC25623t1) {
        this.f44671a = interfaceC25623t0;
        this.f44672b = interfaceC25623t1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 0;
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i11 = ChildAccountCreationPasswordFragment.f44560f;
            InterfaceC25623t0<String> interfaceC25623t0 = this.f44671a;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(-1995809834);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C5775L(interfaceC25623t0, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value, (InterfaceC21233l) objMo31795A, null, null, null, C4303q.m6520s(interfaceC25604n2, R.string.enter_password_edit_hint), true, 7, 0, null, null, interfaceC25604n2, 14155776, 0, 1820);
            C8462s.m10970b(interfaceC25604n2, 0);
            InterfaceC25623t0<String> interfaceC25623t1 = this.f44672b;
            String value2 = interfaceC25623t1.getValue();
            interfaceC25604n2.mo31810P(-1995797827);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25623t1);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9896q(interfaceC25623t1, i10);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value2, (InterfaceC21233l) objMo31795A2, null, null, null, C4303q.m6520s(interfaceC25604n2, R.string.confirm_password), true, 7, 7, null, null, interfaceC25604n2, 114819072, 0, 1564);
        }
        return Unit.f64582a;
    }
}
