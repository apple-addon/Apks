package p487Xa;

import ai.C8541r;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.storeapi.model.UserProfile;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;
import p994zb.C25789q;

/* JADX INFO: renamed from: Xa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2", m24904f = "SocialHelperExt.kt", m24905l = {93, 102, 108}, m24906m = "invokeSuspend")
public final class C7758g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public UserProfile f26463a;

    /* JADX INFO: renamed from: b */
    public CollectionItemView f26464b;

    /* JADX INFO: renamed from: c */
    public int f26465c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ CollectionItemView f26466d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ WeakReference<ActivityC9033t> f26467e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ WeakReference<C11931r> f26468f;

    /* JADX INFO: renamed from: Xa.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2$2", m24904f = "SocialHelperExt.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WeakReference<ActivityC9033t> f26469a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ WeakReference<C11931r> f26470b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CollectionItemView f26471c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ UserProfile f26472d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<ActivityC9033t> weakReference, WeakReference<C11931r> weakReference2, CollectionItemView collectionItemView, UserProfile userProfile, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26469a = weakReference;
            this.f26470b = weakReference2;
            this.f26471c = collectionItemView;
            this.f26472d = userProfile;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26469a, this.f26470b, this.f26471c, this.f26472d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ActivityC9033t activityC9033t = this.f26469a.get();
            C11931r c11931r = this.f26470b.get();
            if (activityC9033t != null && c11931r != null && !activityC9033t.isFinishing() && !activityC9033t.isDestroyed()) {
                ActionSheetDialogFragment.C11604a c11604a = new ActionSheetDialogFragment.C11604a(this.f26471c);
                UserProfile userProfile = this.f26472d;
                c11604a.f41942d = userProfile != null ? userProfile.getIsPrivate() : false;
                ActionSheetDialogFragment actionSheetDialogFragmentM15886d1 = ActionSheetDialogFragment.m15886d1(c11604a);
                actionSheetDialogFragmentM15886d1.f41929c = c11931r;
                actionSheetDialogFragmentM15886d1.show(activityC9033t.m12337M(), "actionsheet");
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7758g(CollectionItemView collectionItemView, WeakReference<ActivityC9033t> weakReference, WeakReference<C11931r> weakReference2, Continuation<? super C7758g> continuation) {
        super(2, continuation);
        this.f26466d = collectionItemView;
        this.f26467e = weakReference;
        this.f26468f = weakReference2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7758g(this.f26466d, this.f26467e, this.f26468f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7758g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r14 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (p292Nj.C4101g.m6224f(r14, r6, r13) == r0) goto L31;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserProfile userProfile;
        CollectionItemView collectionItemView;
        String id2;
        UserProfile userProfile2;
        Enum enumM10243a;
        UserProfile userProfile3;
        SocialProfileStatus socialProfileStatus;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26465c;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                collectionItemView = this.f26464b;
                userProfile3 = this.f26463a;
                C8541r.m11034b(obj);
                socialProfileStatus = (SocialProfileStatus) obj;
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
                }
                userProfile2 = userProfile3;
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538e = C6890q.f23247a;
                a aVar = new a(this.f26467e, this.f26468f, this.f26466d, userProfile2, null);
                this.f26463a = null;
                this.f26464b = null;
                this.f26465c = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C7759h.f26476d = null;
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        long jDsid = C0767v.m1394e().m26791a().dsid();
        userProfile = C0767v.m1394e().m26797i().userProfile(jDsid);
        if (userProfile == null) {
            C0767v.m1394e();
            this.f26465c = 1;
            obj = C25789q.m32202a(jDsid, this);
        } else {
            C7768q.m10244a(userProfile);
            collectionItemView = this.f26466d;
            id2 = collectionItemView.getId();
            if (id2 != null) {
                C7767p c7767p = C7767p.f26509a;
                this.f26463a = userProfile;
                this.f26464b = collectionItemView;
                this.f26465c = 2;
                enumM10243a = c7767p.m10243a(id2, this);
                if (enumM10243a != enumC18475a) {
                    userProfile3 = userProfile;
                    obj = enumM10243a;
                    socialProfileStatus = (SocialProfileStatus) obj;
                    if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                        collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
                    }
                    userProfile2 = userProfile3;
                    C7858c c7858c2 = C4087Y.f13770a;
                    AbstractC4538e abstractC4538e2 = C6890q.f23247a;
                    a aVar2 = new a(this.f26467e, this.f26468f, this.f26466d, userProfile2, null);
                    this.f26463a = null;
                    this.f26464b = null;
                    this.f26465c = 3;
                }
            } else {
                userProfile2 = userProfile;
                C7858c c7858c3 = C4087Y.f13770a;
                AbstractC4538e abstractC4538e3 = C6890q.f23247a;
                a aVar3 = new a(this.f26467e, this.f26468f, this.f26466d, userProfile2, null);
                this.f26463a = null;
                this.f26464b = null;
                this.f26465c = 3;
            }
        }
        return enumC18475a;
        userProfile = (UserProfile) obj;
        C7768q.m10244a(userProfile);
        collectionItemView = this.f26466d;
        id2 = collectionItemView.getId();
        if (id2 != null) {
            C7767p c7767p2 = C7767p.f26509a;
            this.f26463a = userProfile;
            this.f26464b = collectionItemView;
            this.f26465c = 2;
            enumM10243a = c7767p2.m10243a(id2, this);
            if (enumM10243a != enumC18475a) {
                userProfile3 = userProfile;
                obj = enumM10243a;
                socialProfileStatus = (SocialProfileStatus) obj;
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
                }
                userProfile2 = userProfile3;
                C7858c c7858c4 = C4087Y.f13770a;
                AbstractC4538e abstractC4538e4 = C6890q.f23247a;
                a aVar4 = new a(this.f26467e, this.f26468f, this.f26466d, userProfile2, null);
                this.f26463a = null;
                this.f26464b = null;
                this.f26465c = 3;
            }
        } else {
            userProfile2 = userProfile;
            C7858c c7858c5 = C4087Y.f13770a;
            AbstractC4538e abstractC4538e5 = C6890q.f23247a;
            a aVar5 = new a(this.f26467e, this.f26468f, this.f26466d, userProfile2, null);
            this.f26463a = null;
            this.f26464b = null;
            this.f26465c = 3;
        }
        return enumC18475a;
    }
}
