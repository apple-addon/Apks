package Xa;

import Nj.G;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.storeapi.model.UserProfile;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2", f = "SocialHelperExt.kt", l = {93, 102, 108}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UserProfile f26114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CollectionItemView f26115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f26117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference<ActivityC2871t> f26118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference<com.apple.android.music.common.r> f26119f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2$2", f = "SocialHelperExt.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WeakReference<ActivityC2871t> f26120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WeakReference<com.apple.android.music.common.r> f26121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f26122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UserProfile f26123d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<ActivityC2871t> weakReference, WeakReference<com.apple.android.music.common.r> weakReference2, CollectionItemView collectionItemView, UserProfile userProfile, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26120a = weakReference;
            this.f26121b = weakReference2;
            this.f26122c = collectionItemView;
            this.f26123d = userProfile;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26120a, this.f26121b, this.f26122c, this.f26123d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            ActivityC2871t activityC2871t = this.f26120a.get();
            com.apple.android.music.common.r rVar = this.f26121b.get();
            if (activityC2871t != null && rVar != null && !activityC2871t.isFinishing() && !activityC2871t.isDestroyed()) {
                ActionSheetDialogFragment.a aVar2 = new ActionSheetDialogFragment.a(this.f26122c);
                UserProfile userProfile = this.f26123d;
                aVar2.f40752d = userProfile != null ? userProfile.getIsPrivate() : false;
                ActionSheetDialogFragment actionSheetDialogFragmentD1 = ActionSheetDialogFragment.d1(aVar2);
                actionSheetDialogFragmentD1.f40740c = rVar;
                actionSheetDialogFragmentD1.show(activityC2871t.M(), "actionsheet");
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CollectionItemView collectionItemView, WeakReference<ActivityC2871t> weakReference, WeakReference<com.apple.android.music.common.r> weakReference2, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f26117d = collectionItemView;
        this.f26118e = weakReference;
        this.f26119f = weakReference2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f26117d, this.f26118e, this.f26119f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r14 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (Nj.C1699g.f(r14, r6, r13) == r0) goto L31;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f26116c
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            p020ai.r.b(r14)
            goto L9a
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1d:
            com.apple.android.music.model.CollectionItemView r1 = r13.f26115b
            com.apple.android.music.storeapi.model.UserProfile r3 = r13.f26114a
            p020ai.r.b(r14)
            goto L71
        L25:
            p020ai.r.b(r14)
            goto L52
        L29:
            p020ai.r.b(r14)
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r14 = r14.a()
            long r6 = r14.dsid()
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r14 = r14.i()
            com.apple.android.music.storeapi.model.UserProfile r14 = r14.userProfile(r6)
            if (r14 != 0) goto L54
            D1.v.e()
            r13.f26116c = r4
            java.lang.Object r14 = p516zb.q.a(r6, r13)
            if (r14 != r0) goto L52
            goto L99
        L52:
            com.apple.android.music.storeapi.model.UserProfile r14 = (com.apple.android.music.storeapi.model.UserProfile) r14
        L54:
            Xa.q.a(r14)
            com.apple.android.music.model.CollectionItemView r1 = r13.f26117d
            java.lang.String r4 = r1.getId()
            if (r4 == 0) goto L7c
            Xa.p r6 = Xa.p.f26160a
            r13.f26114a = r14
            r13.f26115b = r1
            r13.f26116c = r3
            java.lang.Enum r3 = r6.a(r4, r13)
            if (r3 != r0) goto L6e
            goto L99
        L6e:
            r12 = r3
            r3 = r14
            r14 = r12
        L71:
            com.apple.android.music.model.SocialProfileStatus r14 = (com.apple.android.music.model.SocialProfileStatus) r14
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            if (r14 == r4) goto L7a
            r1.setSocialProfileFollowStatus(r14)
        L7a:
            r10 = r3
            goto L7d
        L7c:
            r10 = r14
        L7d:
            Xj.c r14 = Nj.Y.f13596a
            Oj.e r14 = Uj.q.f22955a
            Xa.g$a r6 = new Xa.g$a
            java.lang.ref.WeakReference<androidx.fragment.app.t> r7 = r13.f26118e
            java.lang.ref.WeakReference<com.apple.android.music.common.r> r8 = r13.f26119f
            com.apple.android.music.model.CollectionItemView r9 = r13.f26117d
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r13.f26114a = r5
            r13.f26115b = r5
            r13.f26116c = r2
            java.lang.Object r13 = Nj.C1699g.f(r14, r6, r13)
            if (r13 != r0) goto L9a
        L99:
            return r0
        L9a:
            Xa.h.f26127d = r5
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: Xa.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
