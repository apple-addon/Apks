package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.social.ContactsPageData;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$2$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FollowFriendsStepFragment f50180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<ContactsPageData> f50183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50185f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50186a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50186a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FollowFriendsStepFragment followFriendsStepFragment, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4, Continuation continuation) {
        super(2, continuation);
        this.f50180a = followFriendsStepFragment;
        this.f50181b = interfaceC7000t0;
        this.f50182c = interfaceC7000t1;
        this.f50183d = interfaceC7000t2;
        this.f50184e = interfaceC7000t3;
        this.f50185f = interfaceC7000t4;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f50180a, this.f50181b, this.f50182c, this.f50183d, this.f50184e, this.f50185f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ContactsPageData contactsPageData;
        ContactsPageData contactsPageData2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC7000t0 interfaceC7000t0 = this.f50181b;
        T0 t9 = (T0) interfaceC7000t0.getValue();
        List<SocialProfile> contactsToInvite = null;
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50186a[u9.ordinal()];
        if (i10 != -1) {
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f50182c;
            boolean z10 = true;
            if (i10 == 1) {
                FollowFriendsStepFragment.g1(interfaceC7000t1, true);
            } else if (i10 != 2) {
                FollowFriendsStepFragment.g1(interfaceC7000t1, false);
                this.f50185f.setValue(Boolean.TRUE);
            } else {
                this.f50180a.e1();
                FollowFriendsStepFragment.g1(interfaceC7000t1, false);
                T0 t10 = (T0) interfaceC7000t0.getValue();
                this.f50183d.setValue(t10 != null ? (ContactsPageData) t10.f40704c : null);
                T0 t11 = (T0) interfaceC7000t0.getValue();
                List<SocialProfile> contactsToFollow = (t11 == null || (contactsPageData2 = (ContactsPageData) t11.f40704c) == null) ? null : contactsPageData2.getContactsToFollow();
                if (contactsToFollow == null || contactsToFollow.isEmpty()) {
                    T0 t12 = (T0) interfaceC7000t0.getValue();
                    if (t12 != null && (contactsPageData = (ContactsPageData) t12.f40704c) != null) {
                        contactsToInvite = contactsPageData.getContactsToInvite();
                    }
                    List<SocialProfile> list = contactsToInvite;
                    if (list != null && !list.isEmpty()) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                this.f50184e.setValue(Boolean.valueOf(z10));
            }
        }
        return Unit.f62964a;
    }
}
