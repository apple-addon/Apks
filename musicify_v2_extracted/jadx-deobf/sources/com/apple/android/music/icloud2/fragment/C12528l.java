package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2971P;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p548a9.C8462s;
import p567b9.C9883e0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12528l implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<String> f44681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ICloudMemberEnterPasswordFragment f44682b;

    public C12528l(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f44681a = interfaceC25623t0;
        this.f44682b = iCloudMemberEnterPasswordFragment;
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
            int i10 = ICloudMemberEnterPasswordFragment.f44646e;
            InterfaceC25623t0<String> interfaceC25623t0 = this.f44681a;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(-1644761442);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C2971P(interfaceC25623t0, 3);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.enter_password_edit_hint);
            interfaceC25604n2.mo31810P(-1644751957);
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f44682b;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(iCloudMemberEnterPasswordFragment) | interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9883e0(iCloudMemberEnterPasswordFragment, interfaceC25623t0, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value, interfaceC21233l, null, null, null, strM6520s, true, 7, 7, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n2, 114819072, 0, 1052);
        }
        return Unit.f64582a;
    }
}
