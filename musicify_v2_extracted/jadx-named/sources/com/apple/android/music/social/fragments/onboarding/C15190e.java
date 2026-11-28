package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.social.ContactsPageData;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$2$1", m24904f = "FollowFriendsStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15190e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FollowFriendsStepFragment f51551a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51552b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51553c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<ContactsPageData> f51554d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51555e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51556f;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51557a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51557a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15190e(FollowFriendsStepFragment followFriendsStepFragment, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4, Continuation continuation) {
        super(2, continuation);
        this.f51551a = followFriendsStepFragment;
        this.f51552b = interfaceC25623t0;
        this.f51553c = interfaceC25623t1;
        this.f51554d = interfaceC25623t2;
        this.f51555e = interfaceC25623t3;
        this.f51556f = interfaceC25623t4;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15190e(this.f51551a, this.f51552b, this.f51553c, this.f51554d, this.f51555e, this.f51556f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15190e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ContactsPageData contactsPageData;
        ContactsPageData contactsPageData2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51552b;
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0.getValue();
        List<SocialProfile> contactsToInvite = null;
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51557a[enumC11592U0.ordinal()];
        if (i10 != -1) {
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f51553c;
            boolean z10 = true;
            if (i10 == 1) {
                FollowFriendsStepFragment.m19146g1(interfaceC25623t1, true);
            } else if (i10 != 2) {
                FollowFriendsStepFragment.m19146g1(interfaceC25623t1, false);
                this.f51556f.setValue(Boolean.TRUE);
            } else {
                this.f51551a.m10419e1();
                FollowFriendsStepFragment.m19146g1(interfaceC25623t1, false);
                C11590T0 c11590t1 = (C11590T0) interfaceC25623t0.getValue();
                this.f51554d.setValue(c11590t1 != null ? (ContactsPageData) c11590t1.f41892c : null);
                C11590T0 c11590t2 = (C11590T0) interfaceC25623t0.getValue();
                List<SocialProfile> contactsToFollow = (c11590t2 == null || (contactsPageData2 = (ContactsPageData) c11590t2.f41892c) == null) ? null : contactsPageData2.getContactsToFollow();
                if (contactsToFollow == null || contactsToFollow.isEmpty()) {
                    C11590T0 c11590t3 = (C11590T0) interfaceC25623t0.getValue();
                    if (c11590t3 != null && (contactsPageData = (ContactsPageData) c11590t3.f41892c) != null) {
                        contactsToInvite = contactsPageData.getContactsToInvite();
                    }
                    List<SocialProfile> list = contactsToInvite;
                    if (list != null && !list.isEmpty()) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                this.f51555e.setValue(Boolean.valueOf(z10));
            }
        }
        return Unit.f64582a;
    }
}
