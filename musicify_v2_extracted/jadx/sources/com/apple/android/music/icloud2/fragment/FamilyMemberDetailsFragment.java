package com.apple.android.music.icloud2.fragment;

import Ck.E;
import D1.v;
import Gj.m;
import Nj.G;
import Nj.K;
import S.C2062f1;
import S.C2076l;
import Sb.C2253o2;
import Sb.E1;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.ui.modal.V;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.n;
import p020ai.r;
import p033b9.Z;
import p042bi.o;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;", "state", "", "finished", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyMemberDetailsFragment extends Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43384e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f43385d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$ScreenContent$1$1", f = "FamilyMemberDetailsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43387b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
            super(2, continuation);
            this.f43387b = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyMemberDetailsFragment.this.new a(this.f43387b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            InterfaceC7000t0 interfaceC7000t0 = this.f43387b;
            int i10 = FamilyMemberDetailsFragment.f43384e;
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                FamilyMemberDetailsFragment.this.finish();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p<FamilyMemberDetailsViewModel.d, Boolean, Unit> {
        @Override // p308oi.p
        public final Unit invoke(FamilyMemberDetailsViewModel.d dVar, Boolean bool) {
            FamilyMemberDetailsViewModel.d p8 = dVar;
            boolean zBooleanValue = bool.booleanValue();
            kotlin.jvm.internal.l.g(p8, "p0");
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f43384e;
            familyMemberDetailsFragment.x1().setToggle(familyMemberDetailsFragment.t1(), p8, zBooleanValue);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.l<FamilyMemberDetailsViewModel.b, Unit> {
        @Override // p308oi.l
        public final Unit invoke(FamilyMemberDetailsViewModel.b bVar) {
            FamilyMemberDetailsViewModel.b p8 = bVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f43384e;
            familyMemberDetailsFragment.getClass();
            int i11 = e.f43388a[p8.ordinal()];
            V v9 = null;
            if (i11 == 1) {
                String string = familyMemberDetailsFragment.getString(R.string.family_remove_from_family_dialog_title);
                Bundle arguments = familyMemberDetailsFragment.getArguments();
                Serializable serializable = arguments != null ? arguments.getSerializable("key_family_member_details") : null;
                ICloudFamilyMember iCloudFamilyMember = serializable instanceof ICloudFamilyMember ? (ICloudFamilyMember) serializable : null;
                String firstName = iCloudFamilyMember != null ? iCloudFamilyMember.getFirstName() : null;
                if (firstName == null) {
                    firstName = "";
                }
                String string2 = familyMemberDetailsFragment.getString(R.string.family_remove_from_family_dialog_body, firstName);
                String string3 = familyMemberDetailsFragment.getString(R.string.cancel);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                V.b bVar2 = new V.b(string3, (p308oi.a) null, 6);
                String string4 = familyMemberDetailsFragment.getString(R.string.family_remove_from_family_dialog_action);
                kotlin.jvm.internal.l.f(string4, "getString(...)");
                v9 = new V(string, string2, o.t(bVar2, new V.b(string4, true, (p308oi.a<Unit>) new E(familyMemberDetailsFragment, 3, p8))), null, 56);
            } else if (i11 == 2) {
                String string5 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_title);
                String string6 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_body);
                String string7 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_action);
                kotlin.jvm.internal.l.f(string7, "getString(...)");
                V.b bVar3 = new V.b(string7, true, (p308oi.a<Unit>) new m(familyMemberDetailsFragment, 3, p8));
                String string8 = familyMemberDetailsFragment.getString(R.string.cancel);
                kotlin.jvm.internal.l.f(string8, "getString(...)");
                v9 = new V(string5, string6, o.t(bVar3, new V.b(string8, (p308oi.a) null, 6)), V.a.HORIZONTAL, 48);
            } else if (i11 == 3) {
                String string9 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_title);
                String string10 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_body);
                String string11 = familyMemberDetailsFragment.getString(R.string.cancel);
                kotlin.jvm.internal.l.f(string11, "getString(...)");
                V.b bVar4 = new V.b(string11, (p308oi.a) null, 6);
                String string12 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_action);
                kotlin.jvm.internal.l.f(string12, "getString(...)");
                v9 = new V(string9, string10, o.t(bVar4, new V.b(string12, true, (p308oi.a<Unit>) new R5.a(familyMemberDetailsFragment, 1, p8))), null, 56);
            } else if (i11 != 4 && i11 != 5) {
                throw new n();
            }
            if (v9 == null) {
                familyMemberDetailsFragment.x1().performAction(familyMemberDetailsFragment.t1(), p8);
            } else {
                familyMemberDetailsFragment.showAlertDialog(v9);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f43384e;
            String bag_value_childtransfer_learn_more = familyMemberDetailsFragment.t1().getBAG_VALUE_CHILDTRANSFER_LEARN_MORE();
            Intent intent = new Intent(familyMemberDetailsFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
            intent.putExtra("settings_detail_page_type", bag_value_childtransfer_learn_more);
            intent.putExtra("key_webview_url", bag_value_childtransfer_learn_more);
            familyMemberDetailsFragment.startActivity(intent);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43388a;

        static {
            int[] iArr = new int[FamilyMemberDetailsViewModel.b.values().length];
            try {
                iArr[FamilyMemberDetailsViewModel.b.REMOVE_FROM_FAMILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.b.STOP_SHARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.b.LEAVE_FAMILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.b.REMOVE_INVITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.b.RESEND_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f43388a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return FamilyMemberDetailsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f43390a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f43390a = fVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43390a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43391a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f43391a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43391a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43392a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f43392a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43392a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43394b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f43394b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43394b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = FamilyMemberDetailsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilyMemberDetailsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new g(new f()));
        this.f43385d = a0.a(this, kotlin.jvm.internal.G.f62970a.b(FamilyMemberDetailsViewModel.class), new h(kVarA), new i(kVarA), new j(kVarA));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x1().initialize(getArguments());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        String string;
        interfaceC6988n.P(722516738);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(x1().getState(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(x1().getFinished(), interfaceC6988n);
        Boolean bool = (Boolean) interfaceC7000t0C2.getValue();
        bool.booleanValue();
        interfaceC6988n.P(-1408771488);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C2) | interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = new a(interfaceC7000t0C2, null);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        p506z0.V.g(bool, (p) objA, interfaceC6988n);
        Object obj2 = ((FamilyMemberDetailsViewModel.c) interfaceC7000t0C.getValue()).f43518a;
        interfaceC6988n.P(-1408763369);
        boolean zO2 = interfaceC6988n.O(obj2);
        Object objA2 = interfaceC6988n.A();
        if (zO2 || objA2 == obj) {
            objA2 = x1().getPreferenceItems(((FamilyMemberDetailsViewModel.c) interfaceC7000t0C.getValue()).f43518a, new b(2, this, FamilyMemberDetailsFragment.class, "onToggleChanged", "onToggleChanged(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberToggle;Z)V", 0), new c(1, this, FamilyMemberDetailsFragment.class, "confirmAction", "confirmAction(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberAction;)V", 0), new d(0, this, FamilyMemberDetailsFragment.class, "showChildTransferLearnMore", "showChildTransferLearnMore()V", 0));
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
        o1.E.a aVar = InterfaceC5563g.a.f66767b;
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
        E0 settingsManager = x1().getSettingsManager();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("key_family_member_details") : null;
        ICloudFamilyMember iCloudFamilyMember = serializable instanceof ICloudFamilyMember ? (ICloudFamilyMember) serializable : null;
        if (iCloudFamilyMember != null) {
            string = p055c9.c.a(iCloudFamilyMember, v.e().a().shouldSwapNameOrder());
        } else {
            string = getString(R.string.add_family_member_actionbar);
            kotlin.jvm.internal.l.f(string, "getString(...)");
        }
        C2253o2.a(list, settingsManager, null, null, string, 0.0f, null, null, null, interfaceC6988n, 0, 492);
        interfaceC6988n.P(-532466830);
        if (((FamilyMemberDetailsViewModel.c) interfaceC7000t0C.getValue()).f43519b) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1().onRequestFailed();
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1().onRequestFailed();
        error.toString();
    }

    public final FamilyMemberDetailsViewModel x1() {
        return (FamilyMemberDetailsViewModel) this.f43385d.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void e1() {
    }
}
