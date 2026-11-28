package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1328k;
import p151H0.C1853i;
import p234L0.C3411d;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p429Ua.C6689N;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8462s;
import p567b9.AbstractC9876b;
import p567b9.C9891l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;", "Lb9/b;", "<init>", "()V", "", AccountProperties.FirstName, AccountProperties.LastName, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationNameFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44553e = 0;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12464a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<String> f44554a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<String> f44555b;

        public C12464a(InterfaceC25623t0<String> interfaceC25623t0, InterfaceC25623t0<String> interfaceC25623t1) {
            this.f44554a = interfaceC25623t0;
            this.f44555b = interfaceC25623t1;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A FlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8462s.m10969a(null, C1853i.m3073c(-39486315, true, new C12520d(C1853i.m3073c(-1812982915, true, new C12522f(this.f44555b), interfaceC25604n2), C1853i.m3073c(952956581, true, new C12521e(this.f44554a), interfaceC25604n2)), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1147573436);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(-861965267);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C1328k(2);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC25604n.mo31810P(-861963219);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C6689N(1);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, interfaceC25604n, 48);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_child_name_actionbar);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        interfaceC25604n.mo31810P(-861957431);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC25623t1);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == obj) {
            objMo31795A3 = new C9891l(this, interfaceC25623t0, interfaceC25623t1, 0);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, false, new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A3), C1853i.m3073c(1814881758, true, new C12464a(interfaceC25623t0, interfaceC25623t1), interfaceC25604n), interfaceC25604n, 196608, 22);
        interfaceC25604n.mo31804J();
    }
}
