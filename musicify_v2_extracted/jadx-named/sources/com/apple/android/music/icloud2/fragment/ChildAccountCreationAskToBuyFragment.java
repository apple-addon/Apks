package com.apple.android.music.icloud2.fragment;

import android.os.Bundle;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p048C4.C0558f;
import p066D0.C0737g;
import p067D1.C0767v;
import p149Gj.C1708A;
import p151H0.C1853i;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p377S.C5605l;
import p388Sa.C5765B;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p548a9.C8458o;
import p548a9.C8464u;
import p567b9.AbstractC9876b;
import p567b9.C9878c;
import p567b9.C9880d;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;", "Lb9/b;", "<init>", "()V", "", "askToBuy", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationAskToBuyFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44531f = 0;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44532e = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12457a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C12457a() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            boolean z10;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = ChildAccountCreationAskToBuyFragment.this;
                Bundle arguments = childAccountCreationAskToBuyFragment.getArguments();
                if (arguments != null) {
                    z10 = arguments.containsKey("intent_key_family_invitee_under18");
                }
                String string = "";
                if (z10) {
                    Bundle arguments2 = childAccountCreationAskToBuyFragment.getArguments();
                    String string2 = arguments2 != null ? arguments2.getString("intent_key_family_invitee_username") : null;
                    if (string2 != null) {
                        string = string2;
                    }
                } else {
                    ChildAccount childAccountM14181y1 = childAccountCreationAskToBuyFragment.m14181y1();
                    if (childAccountM14181y1 != null) {
                        if (C0767v.m1394e().m26791a().shouldSwapNameOrder()) {
                            String str = childAccountM14181y1.lastName;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = childAccountM14181y1.firstName;
                            string = str.concat(str2 != null ? str2 : "");
                        } else {
                            String str3 = childAccountM14181y1.firstName;
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = childAccountM14181y1.lastName;
                            string = C1708A.m2880k0(str3 + " " + (str4 != null ? str4 : "")).toString();
                        }
                    }
                }
                C8464u.m10972a(0, null, C4303q.m6519r(R.string.add_member_asktobuy_screen_description, new Object[]{string}, interfaceC25604n2), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12458b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f44535b;

        public C12458b(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f44535b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.next);
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = ChildAccountCreationAskToBuyFragment.this;
                boolean z10 = !((Boolean) childAccountCreationAskToBuyFragment.f44532e.getValue()).booleanValue();
                interfaceC25604n2.mo31810P(-253753991);
                boolean zMo31809O = interfaceC25604n2.mo31809O(childAccountCreationAskToBuyFragment);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f44535b;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C9880d(childAccountCreationAskToBuyFragment, 0, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8458o.m10968a(strM6520s, z10, 0, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    @Override // p567b9.AbstractC9876b, com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: e1 */
    public final void mo14179e1() {
        m14180x1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1737127132);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1429195734);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C5765B(1);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
        interfaceC25604n.mo31810P(1429201769);
        boolean zMo31813c = interfaceC25604n.mo31813c(zBooleanValue);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A2 == c26305a) {
            boolean zBooleanValue2 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            C0737g c0737g = new C0737g(interfaceC25623t0, 2);
            List listM14390t = C10076o.m14390t(Boolean.TRUE, Boolean.FALSE);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14390t, 10));
            Iterator it = listM14390t.iterator();
            while (it.hasNext()) {
                boolean zBooleanValue3 = ((Boolean) it.next()).booleanValue();
                String string = getString(zBooleanValue3 ? R.string.add_member_asktobuy_turn_on : R.string.add_member_asktobuy_turn_off);
                C19981l.m26524f(string, "getString(...)");
                arrayList.add(new AbstractC15100b.b.g(string, zBooleanValue3 == zBooleanValue2, null, false, false, new C9878c(0, c0737g, zBooleanValue3), 28));
            }
            objMo31795A2 = C0354c.m568l(new AbstractC15100b.a(null, arrayList, null, 59));
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        List list = (List) objMo31795A2;
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C6111o2.m8434a(list, (C19374E0) this.f36010b.getValue(), null, null, C4303q.m6520s(interfaceC25604n, R.string.title_family_ask_to_buy), 0.0f, null, C1853i.m3073c(-1884107773, true, new C12457a(), interfaceC25604n), C1853i.m3073c(-1438570462, true, new C12458b(interfaceC25623t0), interfaceC25604n), interfaceC25604n, 113246208, 108);
        interfaceC25604n.mo31810P(-1236952124);
        if (((Boolean) this.f44532e.getValue()).booleanValue()) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        error.toString();
        m16372z1(false);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        error.toString();
        m16372z1(false);
        error.toString();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m16372z1(boolean z10) {
        this.f44532e.setValue(Boolean.valueOf(z10));
    }
}
