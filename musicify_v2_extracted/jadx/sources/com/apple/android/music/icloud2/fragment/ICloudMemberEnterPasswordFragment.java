package com.apple.android.music.icloud2.fragment;

import Ba.k0;
import Ck.i0;
import E1.M;
import Nj.C1699g;
import Nj.G;
import O4.C1812w;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rb.C1880i;
import Rb.n;
import S.A;
import S.O0;
import Sa.c0;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p011a9.m;
import p011a9.s;
import p011a9.u;
import p020ai.r;
import p033b9.Z;
import p308oi.p;
import p308oi.q;
import p446w0.S5;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;", "Lb9/Z;", "<init>", "()V", "", "password", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudMemberEnterPasswordFragment extends Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43428e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f43429d = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43431b;

        public a(InterfaceC7000t0<String> interfaceC7000t0) {
            this.f43431b = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            String strX1;
            String strR;
            A FlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = ICloudMemberEnterPasswordFragment.this;
                if (iCloudMemberEnterPasswordFragment.y1()) {
                    interfaceC6988n2.P(2124072825);
                    String strX2 = iCloudMemberEnterPasswordFragment.x1();
                    if (strX2 == null) {
                        strX2 = "";
                    }
                    strR = O1.q.r(R.string.add_member_share_purchases_details, new Object[]{strX2}, interfaceC6988n2);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(2124200731);
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    if (arguments == null || (strX1 = arguments.getString("key_intent_contact_display_name")) == null) {
                        strX1 = iCloudMemberEnterPasswordFragment.x1();
                    }
                    if (strX1 == null) {
                        strX1 = "";
                    }
                    strR = O1.q.r(R.string.enter_password_screen_description, new Object[]{strX1}, interfaceC6988n2);
                    interfaceC6988n2.J();
                }
                u.a(0, null, strR, interfaceC6988n2);
                O0.i iVarG = O0.g(O0.i.a.f14365a, M.f(interfaceC6988n2, R.dimen.default_padding), M.f(interfaceC6988n2, R.dimen.padding_8));
                String strX3 = iCloudMemberEnterPasswordFragment.x1();
                S5.b(strX3 != null ? strX3 : "", iVarG, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
                if (!iCloudMemberEnterPasswordFragment.y1()) {
                    s.a(null, H0.i.c(-694344634, true, new l(iCloudMemberEnterPasswordFragment, this.f43431b), interfaceC6988n2), interfaceC6988n2, 48, 1);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$validatePassword$1", f = "ICloudMemberEnterPasswordFragment.kt", l = {135}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43432a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43435d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ICloudMemberEnterPasswordFragment f43436a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f43437b;

            public a(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, String str) {
                this.f43436a = iCloudMemberEnterPasswordFragment;
                this.f43437b = str;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                AppleIdValidityResponse appleIdValidityResponse = (AppleIdValidityResponse) obj;
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f43436a;
                iCloudMemberEnterPasswordFragment.z1(false);
                if (appleIdValidityResponse == null || !appleIdValidityResponse.isAuthenticated()) {
                    iCloudMemberEnterPasswordFragment.w1(null, iCloudMemberEnterPasswordFragment.getString(R.string.error_changeaccount_validation), new k0(1));
                } else {
                    C1812w c1812wG = M.g(iCloudMemberEnterPasswordFragment);
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    Bundle bundle = new Bundle(arguments);
                    bundle.putBoolean("key_is_icloud_enter_password_confirm_activity", true);
                    bundle.putString("key_intent_inline_contact_pwd", this.f43437b);
                    Unit unit = Unit.f62964a;
                    M9.p.p(c1812wG, R.id.family_member_enter_password_fragment, bundle, null, null, 12);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f43434c = str;
            this.f43435d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudMemberEnterPasswordFragment.this.new b(this.f43434c, this.f43435d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43432a;
            if (i10 == 0) {
                r.b(obj);
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = ICloudMemberEnterPasswordFragment.this;
                FamilyViewModel familyViewModelT1 = iCloudMemberEnterPasswordFragment.t1();
                String str = this.f43434c;
                String str2 = this.f43435d;
                InterfaceC1832g<AppleIdValidityResponse> interfaceC1832gValidateAppleId = familyViewModelT1.validateAppleId(str, str2);
                a aVar2 = new a(iCloudMemberEnterPasswordFragment, str2);
                this.f43432a = 1;
                if (interfaceC1832gValidateAppleId.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(String str) {
        String strX1;
        if (((Boolean) this.f43429d.getValue()).booleanValue() || (strX1 = x1()) == null || str.length() == 0) {
            return;
        }
        z1(true);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new b(strX1, str, null), 3);
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        L0.a.f(requireActivity().m0(), getViewLifecycleOwner(), new i0(this, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-2043128528);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1342369125);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new C1880i(3);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        String strS = O1.q.s(interfaceC6988n, R.string.add_family_member_actionbar);
        boolean zBooleanValue = ((Boolean) this.f43429d.getValue()).booleanValue();
        String strS2 = O1.q.s(interfaceC6988n, y1() ? R.string.confirm : R.string.next);
        interfaceC6988n.P(1342378963);
        boolean zO = interfaceC6988n.O(interfaceC7000t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new c0(this, 1, interfaceC7000t0);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        m.a(strS, null, zBooleanValue, new p011a9.i(strS2, true, (p308oi.a) objA2), H0.i.c(1607962954, true, new a(interfaceC7000t0), interfaceC6988n), interfaceC6988n, 196608, 18);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        z1(false);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        z1(false);
        error.toString();
    }

    public final String x1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("key_intent_invitee_emailid");
        }
        return null;
    }

    public final boolean y1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("key_is_icloud_enter_password_confirm_activity");
    }

    public final void z1(boolean z10) {
        this.f43429d.setValue(Boolean.valueOf(z10));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void e1() {
    }
}
