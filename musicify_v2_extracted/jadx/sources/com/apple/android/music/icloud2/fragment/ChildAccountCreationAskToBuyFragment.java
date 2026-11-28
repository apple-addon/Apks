package com.apple.android.music.icloud2.fragment;

import D1.v;
import Gj.A;
import Nj.K;
import O1.q;
import S.C2062f1;
import S.C2076l;
import Sa.B;
import Sb.C2253o2;
import Sb.E1;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p011a9.o;
import p011a9.u;
import p033b9.AbstractC3088b;
import p033b9.C3089c;
import p033b9.C3090d;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;", "Lb9/b;", "<init>", "()V", "", "askToBuy", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationAskToBuyFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43313f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43314e = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            boolean z10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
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
                    ChildAccount childAccountY1 = childAccountCreationAskToBuyFragment.y1();
                    if (childAccountY1 != null) {
                        if (v.e().a().shouldSwapNameOrder()) {
                            String str = childAccountY1.lastName;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = childAccountY1.firstName;
                            string = str.concat(str2 != null ? str2 : "");
                        } else {
                            String str3 = childAccountY1.firstName;
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = childAccountY1.lastName;
                            string = A.k0(str3 + " " + (str4 != null ? str4 : "")).toString();
                        }
                    }
                }
                u.a(0, null, q.r(R.string.add_member_asktobuy_screen_description, new Object[]{string}, interfaceC6988n2), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f43317b;

        public b(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f43317b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = q.s(interfaceC6988n2, R.string.next);
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
                ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = ChildAccountCreationAskToBuyFragment.this;
                boolean z10 = !((Boolean) childAccountCreationAskToBuyFragment.f43314e.getValue()).booleanValue();
                interfaceC6988n2.P(-253753991);
                boolean zO = interfaceC6988n2.O(childAccountCreationAskToBuyFragment);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f43317b;
                boolean zO2 = zO | interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3090d(childAccountCreationAskToBuyFragment, 0, interfaceC7000t0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                o.a(strS, z10, 0, (p308oi.a) objA, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    @Override // p033b9.AbstractC3088b, com.apple.android.music.common.fragment.C3464a
    public final void e1() {
        x1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1737127132);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1429195734);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new B(1);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
        interfaceC6988n.P(1429201769);
        boolean zC = interfaceC6988n.c(zBooleanValue);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            boolean zBooleanValue2 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            D0.g gVar = new D0.g(interfaceC7000t0, 2);
            List listT = p042bi.o.t(Boolean.TRUE, Boolean.FALSE);
            ArrayList arrayList = new ArrayList(p042bi.p.A(listT, 10));
            Iterator it = listT.iterator();
            while (it.hasNext()) {
                boolean zBooleanValue3 = ((Boolean) it.next()).booleanValue();
                String string = getString(zBooleanValue3 ? R.string.add_member_asktobuy_turn_on : R.string.add_member_asktobuy_turn_off);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.g(string, zBooleanValue3 == zBooleanValue2, null, false, false, new C3089c(0, gVar, zBooleanValue3), 28));
            }
            objA2 = Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
            interfaceC6988n.t(objA2);
        }
        List list = (List) objA2;
        interfaceC6988n.J();
        O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        C2253o2.a(list, (E0) this.f35463b.getValue(), null, null, q.s(interfaceC6988n, R.string.title_family_ask_to_buy), 0.0f, null, H0.i.c(-1884107773, true, new a(), interfaceC6988n), H0.i.c(-1438570462, true, new b(interfaceC7000t0), interfaceC6988n), interfaceC6988n, 113246208, 108);
        interfaceC6988n.P(-1236952124);
        if (((Boolean) this.f43314e.getValue()).booleanValue()) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        error.toString();
        z1(false);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        error.toString();
        z1(false);
        error.toString();
    }

    public final void z1(boolean z10) {
        this.f43314e.setValue(Boolean.valueOf(z10));
    }
}
