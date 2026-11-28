package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import p295O1.C4303q;
import p548a9.C8462s;
import p567b9.C9892m;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12521e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<String> f44669a;

    public C12521e(InterfaceC25623t0<String> interfaceC25623t0) {
        this.f44669a = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = ChildAccountCreationNameFragment.f44553e;
            InterfaceC25623t0<String> interfaceC25623t0 = this.f44669a;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(-1826865977);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9892m(interfaceC25623t0, 0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value, (InterfaceC21233l) objMo31795A, null, null, null, C4303q.m6520s(interfaceC25604n2, R.string.add_child_firstname_hint), false, 0, 0, null, null, interfaceC25604n2, 0, 0, 2012);
        }
        return Unit.f64582a;
    }
}
