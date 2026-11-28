package com.apple.android.music.icloud2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0657E;
import p067D1.C0767v;
import p149Gj.C1722m;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p362R5.C5021a;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p567b9.AbstractC9873Z;
import p580c9.C10162c;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;", "state", "", "finished", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyMemberDetailsFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44602e = 0;

    /* JADX INFO: renamed from: d */
    public final C9163d0 f44603d;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$ScreenContent$1$1", m24904f = "FamilyMemberDetailsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12489a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f44605b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12489a(InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
            super(2, continuation);
            this.f44605b = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyMemberDetailsFragment.this.new C12489a(this.f44605b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12489a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC25623t0 interfaceC25623t0 = this.f44605b;
            int i10 = FamilyMemberDetailsFragment.f44602e;
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                FamilyMemberDetailsFragment.this.finish();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12490b extends C19980k implements InterfaceC21237p<FamilyMemberDetailsViewModel.EnumC12549d, Boolean, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(FamilyMemberDetailsViewModel.EnumC12549d enumC12549d, Boolean bool) {
            FamilyMemberDetailsViewModel.EnumC12549d p8 = enumC12549d;
            boolean zBooleanValue = bool.booleanValue();
            C19981l.m26525g(p8, "p0");
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f44602e;
            familyMemberDetailsFragment.m16381x1().setToggle(familyMemberDetailsFragment.m14175t1(), p8, zBooleanValue);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12491c extends C19980k implements InterfaceC21233l<FamilyMemberDetailsViewModel.EnumC12547b, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(FamilyMemberDetailsViewModel.EnumC12547b enumC12547b) {
            FamilyMemberDetailsViewModel.EnumC12547b p8 = enumC12547b;
            C19981l.m26525g(p8, "p0");
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f44602e;
            familyMemberDetailsFragment.getClass();
            int i11 = C12493e.f44606a[p8.ordinal()];
            C15402V c15402v = null;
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
                C19981l.m26524f(string3, "getString(...)");
                C15402V.b bVar = new C15402V.b(string3, (InterfaceC21222a) null, 6);
                String string4 = familyMemberDetailsFragment.getString(R.string.family_remove_from_family_dialog_action);
                C19981l.m26524f(string4, "getString(...)");
                c15402v = new C15402V(string, string2, C10076o.m14390t(bVar, new C15402V.b(string4, true, (InterfaceC21222a<Unit>) new C0657E(familyMemberDetailsFragment, 3, p8))), null, 56);
            } else if (i11 == 2) {
                String string5 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_title);
                String string6 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_body);
                String string7 = familyMemberDetailsFragment.getString(R.string.family_stop_sharing_dialog_action);
                C19981l.m26524f(string7, "getString(...)");
                C15402V.b bVar2 = new C15402V.b(string7, true, (InterfaceC21222a<Unit>) new C1722m(familyMemberDetailsFragment, 3, p8));
                String string8 = familyMemberDetailsFragment.getString(R.string.cancel);
                C19981l.m26524f(string8, "getString(...)");
                c15402v = new C15402V(string5, string6, C10076o.m14390t(bVar2, new C15402V.b(string8, (InterfaceC21222a) null, 6)), C15402V.a.HORIZONTAL, 48);
            } else if (i11 == 3) {
                String string9 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_title);
                String string10 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_body);
                String string11 = familyMemberDetailsFragment.getString(R.string.cancel);
                C19981l.m26524f(string11, "getString(...)");
                C15402V.b bVar3 = new C15402V.b(string11, (InterfaceC21222a) null, 6);
                String string12 = familyMemberDetailsFragment.getString(R.string.family_leave_family_dialog_action);
                C19981l.m26524f(string12, "getString(...)");
                c15402v = new C15402V(string9, string10, C10076o.m14390t(bVar3, new C15402V.b(string12, true, (InterfaceC21222a<Unit>) new C5021a(familyMemberDetailsFragment, 1, p8))), null, 56);
            } else if (i11 != 4 && i11 != 5) {
                throw new C8537n();
            }
            if (c15402v == null) {
                familyMemberDetailsFragment.m16381x1().performAction(familyMemberDetailsFragment.m14175t1(), p8);
            } else {
                familyMemberDetailsFragment.showAlertDialog(c15402v);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12492d extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.receiver;
            int i10 = FamilyMemberDetailsFragment.f44602e;
            String bag_value_childtransfer_learn_more = familyMemberDetailsFragment.m14175t1().getBAG_VALUE_CHILDTRANSFER_LEARN_MORE();
            Intent intent = new Intent(familyMemberDetailsFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
            intent.putExtra("settings_detail_page_type", bag_value_childtransfer_learn_more);
            intent.putExtra("key_webview_url", bag_value_childtransfer_learn_more);
            familyMemberDetailsFragment.startActivity(intent);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12493e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44606a;

        static {
            int[] iArr = new int[FamilyMemberDetailsViewModel.EnumC12547b.values().length];
            try {
                iArr[FamilyMemberDetailsViewModel.EnumC12547b.REMOVE_FROM_FAMILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.EnumC12547b.STOP_SHARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.EnumC12547b.LEAVE_FAMILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.EnumC12547b.REMOVE_INVITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FamilyMemberDetailsViewModel.EnumC12547b.RESEND_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f44606a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12494f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12494f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return FamilyMemberDetailsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12495g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12494f f44608a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12495g(C12494f c12494f) {
            super(0);
            this.f44608a = c12494f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44608a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12496h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44609a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12496h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44609a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44609a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12497i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44610a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12497i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44610a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44610a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12498j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44612b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12498j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44612b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44612b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = FamilyMemberDetailsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilyMemberDetailsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12495g(new C12494f()));
        this.f44603d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(FamilyMemberDetailsViewModel.class), new C12496h(interfaceC8534kM11030a), new C12497i(interfaceC8534kM11030a), new C12498j(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m16381x1().initialize(getArguments());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        String string;
        interfaceC25604n.mo31810P(722516738);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16381x1().getState(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16381x1().getFinished(), interfaceC25604n);
        Boolean bool = (Boolean) interfaceC25623t0M28510c2.getValue();
        bool.booleanValue();
        interfaceC25604n.mo31810P(-1408771488);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M28510c2) | interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new C12489a(interfaceC25623t0M28510c2, null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A, interfaceC25604n);
        Object obj2 = ((FamilyMemberDetailsViewModel.C12548c) interfaceC25623t0M28510c.getValue()).f44736a;
        interfaceC25604n.mo31810P(-1408763369);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(obj2);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A2 == obj) {
            objMo31795A2 = m16381x1().getPreferenceItems(((FamilyMemberDetailsViewModel.C12548c) interfaceC25623t0M28510c.getValue()).f44736a, new C12490b(2, this, FamilyMemberDetailsFragment.class, "onToggleChanged", "onToggleChanged(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberToggle;Z)V", 0), new C12491c(1, this, FamilyMemberDetailsFragment.class, "confirmAction", "confirmAction(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberAction;)V", 0), new C12492d(0, this, FamilyMemberDetailsFragment.class, "showChildTransferLearnMore", "showChildTransferLearnMore()V", 0));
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
        C19374E0 settingsManager = m16381x1().getSettingsManager();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("key_family_member_details") : null;
        ICloudFamilyMember iCloudFamilyMember = serializable instanceof ICloudFamilyMember ? (ICloudFamilyMember) serializable : null;
        if (iCloudFamilyMember != null) {
            string = C10162c.m14704a(iCloudFamilyMember, C0767v.m1394e().m26791a().shouldSwapNameOrder());
        } else {
            string = getString(R.string.add_family_member_actionbar);
            C19981l.m26524f(string, "getString(...)");
        }
        C6111o2.m8434a(list, settingsManager, null, null, string, 0.0f, null, null, null, interfaceC25604n, 0, 492);
        interfaceC25604n.mo31810P(-532466830);
        if (((FamilyMemberDetailsViewModel.C12548c) interfaceC25623t0M28510c.getValue()).f44737b) {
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
        m16381x1().onRequestFailed();
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16381x1().onRequestFailed();
        error.toString();
    }

    /* JADX INFO: renamed from: x1 */
    public final FamilyMemberDetailsViewModel m16381x1() {
        return (FamilyMemberDetailsViewModel) this.f44603d.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: e1 */
    public final void mo14179e1() {
    }
}
