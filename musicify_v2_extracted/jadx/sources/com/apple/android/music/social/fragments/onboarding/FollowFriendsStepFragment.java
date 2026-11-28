package com.apple.android.music.social.fragments.onboarding;

import Ba.O;
import Ck.C;
import Gj.A;
import W.K;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.figarometrics.events.ClickEvent;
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
import kotlin.jvm.internal.G;
import p042bi.H;
import p042bi.x;
import p042bi.y;
import p057cb.L;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0015²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006,\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r \u000e*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;", "LYb/e;", "<init>", "()V", "", "isLoading", "isButtonVisible", "showNoContacts", "showError", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "kotlin.jvm.PlatformType", "statusOverrides", "Lcom/apple/android/music/common/T0;", "contactsResult", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfileResult", "profileShareUrl", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FollowFriendsStepFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50134e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return FollowFriendsStepFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50136a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50136a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50136a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50137a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50137a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50137a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50138a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50138a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50138a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50140b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50140b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50140b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = FollowFriendsStepFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FollowFriendsStepFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50134e = a0.a(this, G.f62970a.b(SocialImportContactsViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public static final void g1(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        InterfaceC7000t0 interfaceC7000t0;
        final InterfaceC7000t0 interfaceC7000t1;
        InterfaceC7000t0 interfaceC7000t2;
        InterfaceC7000t0 interfaceC7000t3;
        Object fVar;
        final Context context;
        p308oi.a aVar;
        InterfaceC7000t0 interfaceC7000t4;
        String str;
        List<String> emails;
        String id2;
        String str2;
        List<String> emails2;
        Object obj;
        Object obj2;
        final FollowFriendsStepFragment followFriendsStepFragment = this;
        interfaceC6988n.P(1890090384);
        final Context context2 = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        interfaceC6988n.P(-370584838);
        Object objA = interfaceC6988n.A();
        Object obj3 = InterfaceC6988n.a.f86081a;
        if (objA == obj3) {
            objA = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA);
        }
        final InterfaceC7000t0 interfaceC7000t5 = (InterfaceC7000t0) objA;
        Object objC = A.b.c(interfaceC6988n, -370582726);
        if (objC == obj3) {
            objC = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objC);
        }
        final InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) objC;
        Object objC2 = A.b.c(interfaceC6988n, -370580646);
        if (objC2 == obj3) {
            objC2 = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objC2);
        }
        InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) objC2;
        Object objC3 = A.b.c(interfaceC6988n, -370578726);
        if (objC3 == obj3) {
            objC3 = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objC3);
        }
        InterfaceC7000t0 interfaceC7000t8 = (InterfaceC7000t0) objC3;
        Object objC4 = A.b.c(interfaceC6988n, -370576564);
        if (objC4 == obj3) {
            objC4 = C4.f.h(null);
            interfaceC6988n.t(objC4);
        }
        InterfaceC7000t0 interfaceC7000t9 = (InterfaceC7000t0) objC4;
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(followFriendsStepFragment.h1().getStatusOverrides(), y.f36259a, interfaceC6988n, 48);
        interfaceC6988n.P(-370571121);
        boolean zC = interfaceC6988n.C(followFriendsStepFragment);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj3) {
            objA2 = new O(followFriendsStepFragment, 5);
            interfaceC6988n.t(objA2);
        }
        p308oi.a aVar2 = (p308oi.a) objA2;
        interfaceC6988n.J();
        p171i.e eVar = new p171i.e();
        interfaceC6988n.P(-370561912);
        boolean zC2 = interfaceC6988n.C(followFriendsStepFragment) | interfaceC6988n.C(context2);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj3) {
            objA3 = new p308oi.l() { // from class: com.apple.android.music.social.fragments.onboarding.a
                @Override // p308oi.l
                public final Object invoke(Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    FollowFriendsStepFragment followFriendsStepFragment2 = followFriendsStepFragment;
                    followFriendsStepFragment2.h1().setContactsPageData(null);
                    SocialImportContactsViewModel socialImportContactsViewModelH1 = followFriendsStepFragment2.h1();
                    p144gc.d.d().getClass();
                    if (!p144gc.d.f(context2)) {
                        FollowFriendsStepFragment.g1(interfaceC7000t5, false);
                        Unit unit = Unit.f62964a;
                    } else if (socialImportContactsViewModelH1.getContactsPageData() == null) {
                        socialImportContactsViewModelH1.loadListOfContacts(zBooleanValue);
                    }
                    interfaceC7000t6.setValue(Boolean.TRUE);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        p110f.j jVarG = K.g(eVar, (p308oi.l) objA3, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(followFriendsStepFragment.h1().getContactsListLiveData(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(followFriendsStepFragment.h1().getUserProfileLiveData(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G3 = com.apple.android.music.library3.librarypin.j.g(followFriendsStepFragment.h1().getProfileShareUrlLiveData(), interfaceC6988n);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-370547257);
        boolean zC3 = interfaceC6988n.C(context2) | interfaceC6988n.C(followFriendsStepFragment) | interfaceC6988n.C(jVarG);
        Object objA4 = interfaceC6988n.A();
        if (zC3 || objA4 == obj3) {
            interfaceC7000t0 = interfaceC7000t0G3;
            objA4 = new com.apple.android.music.social.fragments.onboarding.d(context2, followFriendsStepFragment, jVarG, interfaceC7000t6, interfaceC7000t5, null);
            context2 = context2;
            followFriendsStepFragment = followFriendsStepFragment;
            interfaceC6988n.t(objA4);
        } else {
            interfaceC7000t0 = interfaceC7000t0G3;
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA4, interfaceC6988n);
        T0 t9 = (T0) interfaceC7000t0G.getValue();
        interfaceC6988n.P(-370529995);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G) | interfaceC6988n.C(followFriendsStepFragment);
        Object objA5 = interfaceC6988n.A();
        if (zO || objA5 == obj3) {
            interfaceC7000t1 = interfaceC7000t8;
            Object eVar2 = new com.apple.android.music.social.fragments.onboarding.e(followFriendsStepFragment, interfaceC7000t0G, interfaceC7000t5, interfaceC7000t9, interfaceC7000t7, interfaceC7000t1, null);
            interfaceC7000t2 = interfaceC7000t9;
            interfaceC7000t3 = interfaceC7000t7;
            interfaceC7000t5 = interfaceC7000t5;
            interfaceC6988n.t(eVar2);
            objA5 = eVar2;
        } else {
            interfaceC7000t3 = interfaceC7000t7;
            interfaceC7000t1 = interfaceC7000t8;
            interfaceC7000t2 = interfaceC7000t9;
        }
        interfaceC6988n.J();
        V.g(t9, (p308oi.p) objA5, interfaceC6988n);
        T0 t10 = (T0) r17.getValue();
        interfaceC6988n.P(-370509128);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t0G2) | interfaceC6988n.C(context2) | interfaceC6988n.O(aVar2);
        Object objA6 = interfaceC6988n.A();
        if (zO2 || objA6 == obj3) {
            context = context2;
            aVar = aVar2;
            fVar = new f(context, aVar, interfaceC7000t0G2, interfaceC7000t5, interfaceC7000t1, null);
            interfaceC6988n.t(fVar);
        } else {
            fVar = objA6;
            context = context2;
            aVar = aVar2;
        }
        interfaceC6988n.J();
        V.g(t10, (p308oi.p) fVar, interfaceC6988n);
        String strS = O1.q.s(interfaceC6988n, R.string.amf_contacts_sharing_music);
        String strS2 = O1.q.s(interfaceC6988n, R.string.amf_contacts_on_apple_music);
        Object obj4 = (ContactsPageData) interfaceC7000t2.getValue();
        Object obj5 = (Map) interfaceC7000t0F.getValue();
        interfaceC6988n.P(-370480968);
        boolean zO3 = interfaceC6988n.O(obj4) | interfaceC6988n.O(obj5);
        Object objA7 = interfaceC6988n.A();
        if (zO3 || objA7 == obj3) {
            ContactsPageData contactsPageData = (ContactsPageData) interfaceC7000t2.getValue();
            Map map = (Map) interfaceC7000t0F.getValue();
            kotlin.jvm.internal.l.f(map, "SheetContent$lambda$15(...)");
            if (contactsPageData == null) {
                obj = x.f36258a;
                interfaceC7000t4 = interfaceC7000t3;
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
                            String str3 = !A.Q(id2) ? id2 : null;
                            if (str3 != null) {
                                String strConcat = str3.concat("_follow");
                                String title = socialProfile.getTitle();
                                String str4 = title == null ? "" : title;
                                ContactRequestBodyModel contactDetails = socialProfile.getContactDetails();
                                String str5 = (contactDetails == null || (emails2 = contactDetails.getEmails()) == null) ? null : (String) p042bi.v.d0(emails2);
                                String handle = socialProfile.getHandle();
                                String str6 = str3;
                                if (handle != null) {
                                    if (!Gj.w.E(handle, "@", false)) {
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
                                arrayList.add(new p013ab.a.C0333a(strConcat, str6, str4, str5, str2, imageUrl, socialProfileFollowStatus, socialProfile.isPrivate));
                            }
                            it = it;
                            contactsPageData = contactsPageData2;
                            interfaceC7000t3 = interfaceC7000t3;
                        }
                        it = it;
                        contactsPageData = contactsPageData2;
                        interfaceC7000t3 = interfaceC7000t3;
                    }
                }
                ContactsPageData contactsPageData3 = contactsPageData;
                interfaceC7000t4 = interfaceC7000t3;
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
                            String str8 = (contactDetails2 == null || (emails = contactDetails2.getEmails()) == null) ? null : (String) p042bi.v.d0(emails);
                            String handle2 = socialProfile2.getHandle();
                            if (handle2 != null) {
                                if (!Gj.w.E(handle2, "@", false)) {
                                    handle2 = "@".concat(handle2);
                                }
                                str = handle2;
                            } else {
                                str = null;
                            }
                            arrayList2.add(new p013ab.a.C0333a(strConcat2, id3, str7, str8, str, socialProfile2.getImageUrl(), SocialProfileStatus.PROFILE_NONE, false));
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    arrayList3.add(new ab.a.b(strS));
                    arrayList3.addAll(arrayList);
                }
                obj = arrayList3;
                if (!arrayList2.isEmpty()) {
                    arrayList3.add(new ab.a.b(strS2));
                    arrayList3.addAll(arrayList2);
                    obj = arrayList3;
                }
            }
            interfaceC6988n.t(obj);
            obj2 = obj;
        } else {
            interfaceC7000t4 = interfaceC7000t3;
            obj2 = objA7;
        }
        List list = (List) obj2;
        interfaceC6988n.J();
        boolean z10 = !followFriendsStepFragment.i1();
        boolean zBooleanValue = ((Boolean) interfaceC7000t5.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC7000t6.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) interfaceC7000t4.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) interfaceC7000t1.getValue()).booleanValue();
        interfaceC6988n.P(-370466308);
        boolean zC4 = interfaceC6988n.C(followFriendsStepFragment);
        Object objA8 = interfaceC6988n.A();
        if (zC4 || objA8 == obj3) {
            objA8 = new C(followFriendsStepFragment, 6);
            interfaceC6988n.t(objA8);
        }
        p308oi.a aVar3 = (p308oi.a) objA8;
        interfaceC6988n.J();
        interfaceC6988n.P(-370463930);
        boolean zC5 = interfaceC6988n.C(followFriendsStepFragment) | interfaceC6988n.C(context) | interfaceC6988n.O(aVar);
        Object objA9 = interfaceC6988n.A();
        if (zC5 || objA9 == obj3) {
            objA9 = new com.apple.android.music.library3.librarypin.b(followFriendsStepFragment, context, aVar, interfaceC7000t5);
            interfaceC6988n.t(objA9);
        }
        p308oi.a aVar4 = (p308oi.a) objA9;
        interfaceC6988n.J();
        interfaceC6988n.P(-370451533);
        boolean zC6 = interfaceC6988n.C(context) | interfaceC6988n.C(followFriendsStepFragment);
        Object objA10 = interfaceC6988n.A();
        if (zC6 || objA10 == obj3) {
            objA10 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.b
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC7000t1.setValue(Boolean.FALSE);
                    SocialImportContactsViewModel socialImportContactsViewModelH1 = followFriendsStepFragment.h1();
                    Context context3 = context;
                    boolean z11 = context3.checkSelfPermission("android.permission.READ_CONTACTS") == 0;
                    InterfaceC7000t0 interfaceC7000t10 = interfaceC7000t5;
                    p144gc.d.d().getClass();
                    if (!p144gc.d.f(context3)) {
                        FollowFriendsStepFragment.g1(interfaceC7000t10, false);
                        Unit unit2 = Unit.f62964a;
                    } else if (socialImportContactsViewModelH1.getContactsPageData() == null) {
                        socialImportContactsViewModelH1.loadListOfContacts(z11);
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA10);
        }
        p308oi.a aVar5 = (p308oi.a) objA10;
        interfaceC6988n.J();
        interfaceC6988n.P(-370441217);
        final InterfaceC7000t0 interfaceC7000t10 = interfaceC7000t0;
        boolean zO4 = interfaceC6988n.O(interfaceC7000t10) | interfaceC6988n.C(context) | interfaceC6988n.C(followFriendsStepFragment) | interfaceC6988n.O(interfaceC7000t0F);
        Object objA11 = interfaceC6988n.A();
        if (zO4 || objA11 == obj3) {
            objA11 = new p308oi.l() { // from class: com.apple.android.music.social.fragments.onboarding.c
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.l
                public final Object invoke(Object obj6) {
                    SocialProfileStatus socialProfileStatus;
                    String str9;
                    p013ab.a.C0333a contact = (p013ab.a.C0333a) obj6;
                    kotlin.jvm.internal.l.g(contact, "contact");
                    SocialProfileStatus socialProfileStatus2 = SocialProfileStatus.PROFILE_NONE;
                    Context context3 = context;
                    SocialProfileStatus socialProfileStatus3 = contact.f28936g;
                    if (socialProfileStatus3 == socialProfileStatus2) {
                        String str10 = (String) interfaceC7000t10.getValue();
                        if (str10 != null) {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType(AppleHeaderName.ContentTypePlainText);
                            intent.putExtra("android.intent.extra.TEXT", str10);
                            context3.startActivity(Intent.createChooser(intent, null));
                        }
                    } else {
                        FollowFriendsStepFragment followFriendsStepFragment2 = followFriendsStepFragment;
                        SocialImportContactsViewModel socialImportContactsViewModelH1 = followFriendsStepFragment2.h1();
                        Map map2 = (Map) interfaceC7000t0F.getValue();
                        kotlin.jvm.internal.l.f(map2, "SheetContent$lambda$15(...)");
                        if (socialProfileStatus3 != socialProfileStatus2) {
                            String str11 = contact.f28931b;
                            SocialProfileStatus socialProfileStatus4 = (SocialProfileStatus) map2.get(str11);
                            if (socialProfileStatus4 != null) {
                                socialProfileStatus3 = socialProfileStatus4;
                            }
                            int[] iArr = g.f50193a;
                            if (iArr[socialProfileStatus3.ordinal()] == 1) {
                                socialProfileStatus = contact.f28937h ? SocialProfileStatus.PROFILE_FOLLOW_REQUESTED : SocialProfileStatus.PROFILE_FOLLOWING;
                            } else {
                                socialProfileStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
                            }
                            followFriendsStepFragment2.h1().getStatusOverrides().setValue(H.w(map2, new Pair(str11, socialProfileStatus)));
                            Unit unit2 = Unit.f62964a;
                            if (socialProfileStatus != SocialProfileStatus.PROFILE_NOT_FOLLOWING) {
                                socialImportContactsViewModelH1.followContact(str11);
                            } else if (socialProfileStatus3 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                                socialImportContactsViewModelH1.cancelContactFollowRequest(str11);
                            } else {
                                socialImportContactsViewModelH1.unfollowContact(str11);
                            }
                            int i10 = iArr[socialProfileStatus.ordinal()];
                            if (i10 != 1) {
                                str9 = i10 != 2 ? "follow" : "removeFollowRequest";
                            } else {
                                str9 = "unfollow";
                            }
                            com.apple.android.music.metrics.b.t(context3, ClickEvent.ClickTargetType.socialOnBoardingFriendsFinder, ClickEvent.ClickActionType.NAVIGATE, null, null, null, H.r(new Pair("action", str9)));
                        }
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA11);
        }
        interfaceC6988n.J();
        L.e(z10, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, list, aVar3, aVar4, aVar5, (p308oi.l) objA11, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageId() {
        return "socialOnboardingFollowFriends";
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageType() {
        return "Picker";
    }

    public final SocialImportContactsViewModel h1() {
        return (SocialImportContactsViewModel) this.f50134e.getValue();
    }

    public final boolean i1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("is.fragment.standalone", false);
    }

    @Override // Yb.e, com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (!i1() && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.FadeInOutDialogAnimation);
        }
        return dialogOnCreateDialog;
    }
}
