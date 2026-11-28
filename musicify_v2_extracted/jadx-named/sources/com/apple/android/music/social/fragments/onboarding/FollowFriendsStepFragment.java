package com.apple.android.music.social.fragments.onboarding;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13004b;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ContactRequestBodyModel;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.social.ContactsPageData;
import com.apple.android.music.social.viewmodel.SocialImportContactsViewModel;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0292O;
import p048C4.C0558f;
import p064Ck.C0655C;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p295O1.C4303q;
import p457W.C7296K;
import p508Yb.AbstractC7971e;
import p550ab.AbstractC8467a;
import p581cb.C10189L;
import p628f.C18351j;
import p658gc.C18715d;
import p681i.C19025e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0015²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006,\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r \u000e*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;", "LYb/e;", "<init>", "()V", "", "isLoading", "isButtonVisible", "showNoContacts", "showError", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "kotlin.jvm.PlatformType", "statusOverrides", "Lcom/apple/android/music/common/T0;", "contactsResult", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfileResult", "profileShareUrl", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FollowFriendsStepFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51505e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15166a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15166a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return FollowFriendsStepFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15167b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15166a f51507a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15167b(C15166a c15166a) {
            super(0);
            this.f51507a = c15166a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51507a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15168c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51508a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15168c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51508a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51508a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15169d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51509a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15169d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51509a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51509a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15170e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51511b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15170e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51511b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51511b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = FollowFriendsStepFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FollowFriendsStepFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15167b(new C15166a()));
        this.f51505e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialImportContactsViewModel.class), new C15168c(interfaceC8534kM11030a), new C15169d(interfaceC8534kM11030a), new C15170e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: g1 */
    public static final void m19146g1(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        InterfaceC25623t0 interfaceC25623t0;
        final InterfaceC25623t0 interfaceC25623t1;
        InterfaceC25623t0 interfaceC25623t2;
        InterfaceC25623t0 interfaceC25623t3;
        Object c15191f;
        final Context context;
        InterfaceC21222a interfaceC21222a;
        InterfaceC25623t0 interfaceC25623t4;
        String str;
        List<String> emails;
        String id2;
        String str2;
        List<String> emails2;
        Object obj;
        Object obj2;
        final FollowFriendsStepFragment followFriendsStepFragment = this;
        interfaceC25604n.mo31810P(1890090384);
        final Context context2 = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        interfaceC25604n.mo31810P(-370584838);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj3 = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj3) {
            objMo31795A = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        final InterfaceC25623t0 interfaceC25623t5 = (InterfaceC25623t0) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, -370582726);
        if (objM3c == obj3) {
            objM3c = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objM3c);
        }
        final InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) objM3c;
        Object objM3c2 = C0001b.m3c(interfaceC25604n, -370580646);
        if (objM3c2 == obj3) {
            objM3c2 = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objM3c2);
        }
        InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) objM3c2;
        Object objM3c3 = C0001b.m3c(interfaceC25604n, -370578726);
        if (objM3c3 == obj3) {
            objM3c3 = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objM3c3);
        }
        InterfaceC25623t0 interfaceC25623t8 = (InterfaceC25623t0) objM3c3;
        Object objM3c4 = C0001b.m3c(interfaceC25604n, -370576564);
        if (objM3c4 == obj3) {
            objM3c4 = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objM3c4);
        }
        InterfaceC25623t0 interfaceC25623t9 = (InterfaceC25623t0) objM3c4;
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(followFriendsStepFragment.m19147h1().getStatusOverrides(), C10086y.f36820a, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(-370571121);
        boolean zMo31797C = interfaceC25604n.mo31797C(followFriendsStepFragment);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj3) {
            objMo31795A2 = new C0292O(followFriendsStepFragment, 5);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
        interfaceC25604n.mo31804J();
        C19025e c19025e = new C19025e();
        interfaceC25604n.mo31810P(-370561912);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(followFriendsStepFragment) | interfaceC25604n.mo31797C(context2);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj3) {
            objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.android.music.social.fragments.onboarding.a
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    FollowFriendsStepFragment followFriendsStepFragment2 = followFriendsStepFragment;
                    followFriendsStepFragment2.m19147h1().setContactsPageData(null);
                    SocialImportContactsViewModel socialImportContactsViewModelM19147h1 = followFriendsStepFragment2.m19147h1();
                    C18715d.m24829d().getClass();
                    if (!C18715d.m24831f(context2)) {
                        FollowFriendsStepFragment.m19146g1(interfaceC25623t5, false);
                        Unit unit = Unit.f64582a;
                    } else if (socialImportContactsViewModelM19147h1.getContactsPageData() == null) {
                        socialImportContactsViewModelM19147h1.loadListOfContacts(zBooleanValue);
                    }
                    interfaceC25623t6.setValue(Boolean.TRUE);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C18351j c18351jM9764g = C7296K.m9764g(c19025e, (InterfaceC21233l) objMo31795A3, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(followFriendsStepFragment.m19147h1().getContactsListLiveData(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(followFriendsStepFragment.m19147h1().getUserProfileLiveData(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g3 = C13012j.m16722g(followFriendsStepFragment.m19147h1().getProfileShareUrlLiveData(), interfaceC25604n);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-370547257);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(context2) | interfaceC25604n.mo31797C(followFriendsStepFragment) | interfaceC25604n.mo31797C(c18351jM9764g);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A4 == obj3) {
            interfaceC25623t0 = interfaceC25623t0M16722g3;
            objMo31795A4 = new C15189d(context2, followFriendsStepFragment, c18351jM9764g, interfaceC25623t6, interfaceC25623t5, null);
            context2 = context2;
            followFriendsStepFragment = followFriendsStepFragment;
            interfaceC25604n.mo31830t(objMo31795A4);
        } else {
            interfaceC25623t0 = interfaceC25623t0M16722g3;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A4, interfaceC25604n);
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
        interfaceC25604n.mo31810P(-370529995);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g) | interfaceC25604n.mo31797C(followFriendsStepFragment);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A5 == obj3) {
            interfaceC25623t1 = interfaceC25623t8;
            Object c15190e = new C15190e(followFriendsStepFragment, interfaceC25623t0M16722g, interfaceC25623t5, interfaceC25623t9, interfaceC25623t7, interfaceC25623t1, null);
            interfaceC25623t2 = interfaceC25623t9;
            interfaceC25623t3 = interfaceC25623t7;
            interfaceC25623t5 = interfaceC25623t5;
            interfaceC25604n.mo31830t(c15190e);
            objMo31795A5 = c15190e;
        } else {
            interfaceC25623t3 = interfaceC25623t7;
            interfaceC25623t1 = interfaceC25623t8;
            interfaceC25623t2 = interfaceC25623t9;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t0, (InterfaceC21237p) objMo31795A5, interfaceC25604n);
        C11590T0 c11590t1 = (C11590T0) r17.getValue();
        interfaceC25604n.mo31810P(-370509128);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0M16722g2) | interfaceC25604n.mo31797C(context2) | interfaceC25604n.mo31809O(interfaceC21222a2);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A6 == obj3) {
            context = context2;
            interfaceC21222a = interfaceC21222a2;
            c15191f = new C15191f(context, interfaceC21222a, interfaceC25623t0M16722g2, interfaceC25623t5, interfaceC25623t1, null);
            interfaceC25604n.mo31830t(c15191f);
        } else {
            c15191f = objMo31795A6;
            context = context2;
            interfaceC21222a = interfaceC21222a2;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t1, (InterfaceC21237p) c15191f, interfaceC25604n);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.amf_contacts_sharing_music);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.amf_contacts_on_apple_music);
        Object obj4 = (ContactsPageData) interfaceC25623t2.getValue();
        Object obj5 = (Map) interfaceC25623t0M16721f.getValue();
        interfaceC25604n.mo31810P(-370480968);
        boolean zMo31809O3 = interfaceC25604n.mo31809O(obj4) | interfaceC25604n.mo31809O(obj5);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A7 == obj3) {
            ContactsPageData contactsPageData = (ContactsPageData) interfaceC25623t2.getValue();
            Map map = (Map) interfaceC25623t0M16721f.getValue();
            C19981l.m26524f(map, "SheetContent$lambda$15(...)");
            if (contactsPageData == null) {
                obj = C10085x.f36819a;
                interfaceC25623t4 = interfaceC25623t3;
            } else {
                ArrayList arrayList = new ArrayList();
                List<SocialProfile> contactsToFollow = contactsPageData.getContactsToFollow();
                if (contactsToFollow != null) {
                    Iterator it = contactsToFollow.iterator();
                    while (it.hasNext()) {
                        ContactsPageData contactsPageData2 = contactsPageData;
                        SocialProfile socialProfile = (SocialProfile) it.next();
                        if (socialProfile == null || (id2 = socialProfile.getId()) == null) {
                            it = it;
                        } else {
                            String str3 = !C1708A.m2860Q(id2) ? id2 : null;
                            if (str3 != null) {
                                String strConcat = str3.concat("_follow");
                                String title = socialProfile.getTitle();
                                String str4 = title == null ? "" : title;
                                ContactRequestBodyModel contactDetails = socialProfile.getContactDetails();
                                String str5 = (contactDetails == null || (emails2 = contactDetails.getEmails()) == null) ? null : (String) C10083v.m14448d0(emails2);
                                String handle = socialProfile.getHandle();
                                String str6 = str3;
                                if (handle != null) {
                                    if (!C1732w.m2973E(handle, "@", false)) {
                                        handle = "@".concat(handle);
                                    }
                                    str2 = handle;
                                } else {
                                    str2 = null;
                                }
                                String imageUrl = socialProfile.getImageUrl();
                                SocialProfileStatus socialProfileFollowStatus = (SocialProfileStatus) map.get(socialProfile.getId());
                                if (socialProfileFollowStatus == null && (socialProfileFollowStatus = socialProfile.getSocialProfileFollowStatus()) == null) {
                                    socialProfileFollowStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
                                }
                                arrayList.add(new AbstractC8467a.a(strConcat, str6, str4, str5, str2, imageUrl, socialProfileFollowStatus, socialProfile.isPrivate));
                            }
                            it = it;
                            contactsPageData = contactsPageData2;
                            interfaceC25623t3 = interfaceC25623t3;
                        }
                        it = it;
                        contactsPageData = contactsPageData2;
                        interfaceC25623t3 = interfaceC25623t3;
                    }
                }
                ContactsPageData contactsPageData3 = contactsPageData;
                interfaceC25623t4 = interfaceC25623t3;
                ArrayList arrayList2 = new ArrayList();
                List<SocialProfile> contactsToInvite = contactsPageData3.getContactsToInvite();
                if (contactsToInvite != null) {
                    for (Iterator it2 = contactsToInvite.iterator(); it2.hasNext(); it2 = it2) {
                        SocialProfile socialProfile2 = (SocialProfile) it2.next();
                        if (socialProfile2 != null) {
                            String id3 = socialProfile2.getId();
                            if (id3 == null) {
                                id3 = "";
                            }
                            String strConcat2 = id3.concat("_invite");
                            String title2 = socialProfile2.getTitle();
                            String str7 = title2 == null ? "" : title2;
                            ContactRequestBodyModel contactDetails2 = socialProfile2.getContactDetails();
                            String str8 = (contactDetails2 == null || (emails = contactDetails2.getEmails()) == null) ? null : (String) C10083v.m14448d0(emails);
                            String handle2 = socialProfile2.getHandle();
                            if (handle2 != null) {
                                if (!C1732w.m2973E(handle2, "@", false)) {
                                    handle2 = "@".concat(handle2);
                                }
                                str = handle2;
                            } else {
                                str = null;
                            }
                            arrayList2.add(new AbstractC8467a.a(strConcat2, id3, str7, str8, str, socialProfile2.getImageUrl(), SocialProfileStatus.PROFILE_NONE, false));
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    arrayList3.add(new AbstractC8467a.b(strM6520s));
                    arrayList3.addAll(arrayList);
                }
                obj = arrayList3;
                if (!arrayList2.isEmpty()) {
                    arrayList3.add(new AbstractC8467a.b(strM6520s2));
                    arrayList3.addAll(arrayList2);
                    obj = arrayList3;
                }
            }
            interfaceC25604n.mo31830t(obj);
            obj2 = obj;
        } else {
            interfaceC25623t4 = interfaceC25623t3;
            obj2 = objMo31795A7;
        }
        List list = (List) obj2;
        interfaceC25604n.mo31804J();
        boolean z10 = !followFriendsStepFragment.m19148i1();
        boolean zBooleanValue = ((Boolean) interfaceC25623t5.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC25623t6.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) interfaceC25623t4.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) interfaceC25623t1.getValue()).booleanValue();
        interfaceC25604n.mo31810P(-370466308);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(followFriendsStepFragment);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A8 == obj3) {
            objMo31795A8 = new C0655C(followFriendsStepFragment, 6);
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A8;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-370463930);
        boolean zMo31797C5 = interfaceC25604n.mo31797C(followFriendsStepFragment) | interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31809O(interfaceC21222a);
        Object objMo31795A9 = interfaceC25604n.mo31795A();
        if (zMo31797C5 || objMo31795A9 == obj3) {
            objMo31795A9 = new C13004b(followFriendsStepFragment, context, interfaceC21222a, interfaceC25623t5);
            interfaceC25604n.mo31830t(objMo31795A9);
        }
        InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A9;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-370451533);
        boolean zMo31797C6 = interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31797C(followFriendsStepFragment);
        Object objMo31795A10 = interfaceC25604n.mo31795A();
        if (zMo31797C6 || objMo31795A10 == obj3) {
            objMo31795A10 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.b
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25623t1.setValue(Boolean.FALSE);
                    SocialImportContactsViewModel socialImportContactsViewModelM19147h1 = followFriendsStepFragment.m19147h1();
                    Context context3 = context;
                    boolean z11 = context3.checkSelfPermission("android.permission.READ_CONTACTS") == 0;
                    InterfaceC25623t0 interfaceC25623t10 = interfaceC25623t5;
                    C18715d.m24829d().getClass();
                    if (!C18715d.m24831f(context3)) {
                        FollowFriendsStepFragment.m19146g1(interfaceC25623t10, false);
                        Unit unit2 = Unit.f64582a;
                    } else if (socialImportContactsViewModelM19147h1.getContactsPageData() == null) {
                        socialImportContactsViewModelM19147h1.loadListOfContacts(z11);
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A10);
        }
        InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A10;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-370441217);
        final InterfaceC25623t0 interfaceC25623t10 = interfaceC25623t0;
        boolean zMo31809O4 = interfaceC25604n.mo31809O(interfaceC25623t10) | interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31797C(followFriendsStepFragment) | interfaceC25604n.mo31809O(interfaceC25623t0M16721f);
        Object objMo31795A11 = interfaceC25604n.mo31795A();
        if (zMo31809O4 || objMo31795A11 == obj3) {
            objMo31795A11 = new InterfaceC21233l() { // from class: com.apple.android.music.social.fragments.onboarding.c
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj6) {
                    SocialProfileStatus socialProfileStatus;
                    String str9;
                    AbstractC8467a.a contact = (AbstractC8467a.a) obj6;
                    C19981l.m26525g(contact, "contact");
                    SocialProfileStatus socialProfileStatus2 = SocialProfileStatus.PROFILE_NONE;
                    Context context3 = context;
                    SocialProfileStatus socialProfileStatus3 = contact.f29347g;
                    if (socialProfileStatus3 == socialProfileStatus2) {
                        String str10 = (String) interfaceC25623t10.getValue();
                        if (str10 != null) {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType(AppleHeaderName.ContentTypePlainText);
                            intent.putExtra("android.intent.extra.TEXT", str10);
                            context3.startActivity(Intent.createChooser(intent, null));
                        }
                    } else {
                        FollowFriendsStepFragment followFriendsStepFragment2 = followFriendsStepFragment;
                        SocialImportContactsViewModel socialImportContactsViewModelM19147h1 = followFriendsStepFragment2.m19147h1();
                        Map map2 = (Map) interfaceC25623t0M16721f.getValue();
                        C19981l.m26524f(map2, "SheetContent$lambda$15(...)");
                        if (socialProfileStatus3 != socialProfileStatus2) {
                            String str11 = contact.f29342b;
                            SocialProfileStatus socialProfileStatus4 = (SocialProfileStatus) map2.get(str11);
                            if (socialProfileStatus4 != null) {
                                socialProfileStatus3 = socialProfileStatus4;
                            }
                            int[] iArr = C15192g.f51564a;
                            if (iArr[socialProfileStatus3.ordinal()] == 1) {
                                socialProfileStatus = contact.f29348h ? SocialProfileStatus.PROFILE_FOLLOW_REQUESTED : SocialProfileStatus.PROFILE_FOLLOWING;
                            } else {
                                socialProfileStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
                            }
                            followFriendsStepFragment2.m19147h1().getStatusOverrides().setValue(C10056H.m14328w(map2, new Pair(str11, socialProfileStatus)));
                            Unit unit2 = Unit.f64582a;
                            if (socialProfileStatus != SocialProfileStatus.PROFILE_NOT_FOLLOWING) {
                                socialImportContactsViewModelM19147h1.followContact(str11);
                            } else if (socialProfileStatus3 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                                socialImportContactsViewModelM19147h1.cancelContactFollowRequest(str11);
                            } else {
                                socialImportContactsViewModelM19147h1.unfollowContact(str11);
                            }
                            int i10 = iArr[socialProfileStatus.ordinal()];
                            if (i10 != 1) {
                                str9 = i10 != 2 ? "follow" : "removeFollowRequest";
                            } else {
                                str9 = "unfollow";
                            }
                            EnumC13331b.m16921t(context3, ClickEvent.ClickTargetType.socialOnBoardingFriendsFinder, ClickEvent.ClickActionType.NAVIGATE, null, null, null, C10056H.m14323r(new Pair("action", str9)));
                        }
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A11);
        }
        interfaceC25604n.mo31804J();
        C10189L.m14710e(z10, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, list, interfaceC21222a3, interfaceC21222a4, interfaceC21222a5, (InterfaceC21233l) objMo31795A11, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "socialOnboardingFollowFriends";
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }

    /* JADX INFO: renamed from: h1 */
    public final SocialImportContactsViewModel m19147h1() {
        return (SocialImportContactsViewModel) this.f51505e.getValue();
    }

    /* JADX INFO: renamed from: i1 */
    public final boolean m19148i1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("is.fragment.standalone", false);
    }

    @Override // p508Yb.AbstractC7971e, com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (!m19148i1() && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.FadeInOutDialogAnimation);
        }
        return dialogOnCreateDialog;
    }
}
