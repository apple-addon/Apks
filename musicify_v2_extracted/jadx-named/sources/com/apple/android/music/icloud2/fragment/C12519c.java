package com.apple.android.music.icloud2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p377S.InterfaceC5512A;
import p517Z.C8037k;
import p548a9.C8462s;
import p567b9.C9851C;
import p567b9.C9889j;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12519c implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<String> f44665a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ChildAccountCreationEmailFragment f44666b;

    public C12519c(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f44665a = interfaceC25623t0;
        this.f44666b = childAccountCreationEmailFragment;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = ChildAccountCreationEmailFragment.f44539f;
            InterfaceC25623t0<String> interfaceC25623t0 = this.f44665a;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(224971134);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C8037k(interfaceC25623t0, 2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(224979109);
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f44666b;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(childAccountCreationEmailFragment) | interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9889j(childAccountCreationEmailFragment, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value, interfaceC21233l, null, null, null, null, false, 6, 7, (InterfaceC21222a) objMo31795A2, C9851C.f35951a, interfaceC25604n2, 113246208, 6, 124);
        }
        return Unit.f64582a;
    }
}
