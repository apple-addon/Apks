package com.apple.android.music.icloud2.fragment;

import ai.C8541r;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p048C4.C0558f;
import p064Ck.C0695i0;
import p087E.C0911a;
import p089E1.C0953M;
import p151H0.C1853i;
import p234L0.C3408a;
import p234L0.C3411d;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4390w;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5063i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.InterfaceC5512A;
import p388Sa.C5794c0;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8462s;
import p548a9.C8464u;
import p567b9.AbstractC9873Z;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;", "Lb9/Z;", "<init>", "()V", "", "password", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ICloudMemberEnterPasswordFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44646e = 0;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f44647d = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12511a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<String> f44649b;

        public C12511a(InterfaceC25623t0<String> interfaceC25623t0) {
            this.f44649b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            String strM16387x1;
            String strM6519r;
            InterfaceC5512A FlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = ICloudMemberEnterPasswordFragment.this;
                if (iCloudMemberEnterPasswordFragment.m16388y1()) {
                    interfaceC25604n2.mo31810P(2124072825);
                    String strM16387x2 = iCloudMemberEnterPasswordFragment.m16387x1();
                    if (strM16387x2 == null) {
                        strM16387x2 = "";
                    }
                    strM6519r = C4303q.m6519r(R.string.add_member_share_purchases_details, new Object[]{strM16387x2}, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(2124200731);
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    if (arguments == null || (strM16387x1 = arguments.getString("key_intent_contact_display_name")) == null) {
                        strM16387x1 = iCloudMemberEnterPasswordFragment.m16387x1();
                    }
                    if (strM16387x1 == null) {
                        strM16387x1 = "";
                    }
                    strM6519r = C4303q.m6519r(R.string.enter_password_screen_description, new Object[]{strM16387x1}, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
                C8464u.m10972a(0, null, strM6519r, interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8));
                String strM16387x3 = iCloudMemberEnterPasswordFragment.m16387x1();
                C23995S5.m30325b(strM16387x3 != null ? strM16387x3 : "", interfaceC4280iM8149g, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131064);
                if (!iCloudMemberEnterPasswordFragment.m16388y1()) {
                    C8462s.m10969a(null, C1853i.m3073c(-694344634, true, new C12528l(iCloudMemberEnterPasswordFragment, this.f44649b), interfaceC25604n2), interfaceC25604n2, 48, 1);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$validatePassword$1", m24904f = "ICloudMemberEnterPasswordFragment.kt", m24905l = {135}, m24906m = "invokeSuspend")
    public static final class C12512b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44650a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44652c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44653d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ICloudMemberEnterPasswordFragment f44654a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f44655b;

            public a(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, String str) {
                this.f44654a = iCloudMemberEnterPasswordFragment;
                this.f44655b = str;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                AppleIdValidityResponse appleIdValidityResponse = (AppleIdValidityResponse) obj;
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f44654a;
                iCloudMemberEnterPasswordFragment.m16389z1(false);
                if (appleIdValidityResponse == null || !appleIdValidityResponse.isAuthenticated()) {
                    iCloudMemberEnterPasswordFragment.m14178w1(null, iCloudMemberEnterPasswordFragment.getString(R.string.error_changeaccount_validation), new C0324k0(1));
                } else {
                    C4390w c4390wM1666g = C0953M.m1666g(iCloudMemberEnterPasswordFragment);
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    Bundle bundle = new Bundle(arguments);
                    bundle.putBoolean("key_is_icloud_enter_password_confirm_activity", true);
                    bundle.putString("key_intent_inline_contact_pwd", this.f44655b);
                    Unit unit = Unit.f64582a;
                    C3671p.m5699p(c4390wM1666g, R.id.family_member_enter_password_fragment, bundle, null, null, 12);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12512b(String str, String str2, Continuation<? super C12512b> continuation) {
            super(2, continuation);
            this.f44652c = str;
            this.f44653d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudMemberEnterPasswordFragment.this.new C12512b(this.f44652c, this.f44653d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12512b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44650a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = ICloudMemberEnterPasswordFragment.this;
                FamilyViewModel familyViewModelM14175t1 = iCloudMemberEnterPasswordFragment.m14175t1();
                String str = this.f44652c;
                String str2 = this.f44653d;
                InterfaceC4864g<AppleIdValidityResponse> interfaceC4864gValidateAppleId = familyViewModelM14175t1.validateAppleId(str, str2);
                a aVar = new a(iCloudMemberEnterPasswordFragment, str2);
                this.f44650a = 1;
                if (interfaceC4864gValidateAppleId.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A1 */
    public final void m16386A1(String str) {
        String strM16387x1;
        if (((Boolean) this.f44647d.getValue()).booleanValue() || (strM16387x1 = m16387x1()) == null || str.length() == 0) {
            return;
        }
        m16389z1(true);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12512b(strM16387x1, str, null), 3);
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C3408a.m5301f(requireActivity().mo12349m0(), getViewLifecycleOwner(), new C0695i0(this, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-2043128528);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1342369125);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C5063i(3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_family_member_actionbar);
        boolean zBooleanValue = ((Boolean) this.f44647d.getValue()).booleanValue();
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, m16388y1() ? R.string.confirm : R.string.next);
        interfaceC25604n.mo31810P(1342378963);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C5794c0(this, 1, interfaceC25623t0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, zBooleanValue, new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A2), C1853i.m3073c(1607962954, true, new C12511a(interfaceC25623t0), interfaceC25604n), interfaceC25604n, 196608, 18);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16389z1(false);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16389z1(false);
        error.toString();
    }

    /* JADX INFO: renamed from: x1 */
    public final String m16387x1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("key_intent_invitee_emailid");
        }
        return null;
    }

    /* JADX INFO: renamed from: y1 */
    public final boolean m16388y1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("key_is_icloud_enter_password_confirm_activity");
    }

    /* JADX INFO: renamed from: z1 */
    public final void m16389z1(boolean z10) {
        this.f44647d.setValue(Boolean.valueOf(z10));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: e1 */
    public final void mo14179e1() {
    }
}
