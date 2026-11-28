package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p047C3.C0514b;
import p067D1.C0767v;
import p116F7.C1327j;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadUserProfile", "()V", "", "isDiscoverable", PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, "updateUserPrivacyPreference", "(ZZ)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "cachedUserProfile", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "_updatePrivacyResult", "LNj/r0;", "loadProfileJob", "LNj/r0;", "updatePrivacyJob", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updatePrivacyErrorHandler", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getUpdatePrivacyResult", "updatePrivacyResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfilePrivacyConfirmationViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<C11590T0<Unit>> _updatePrivacyResult;
    private final MutableLiveData<C11590T0<UserProfile>> _userProfileResult;
    private volatile UserProfile cachedUserProfile;
    private InterfaceC4124r0 loadProfileJob;
    private final InterfaceC4046D updatePrivacyErrorHandler;
    private InterfaceC4124r0 updatePrivacyJob;
    private final InterfaceC4046D userProfileErrorHandler;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$loadUserProfile$1", m24904f = "SocialProfilePrivacyConfirmationViewModel.kt", m24905l = {104}, m24906m = "invokeSuspend")
    public static final class C15263a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51782a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51783b;

        public C15263a(Continuation<? super C15263a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15263a c15263a = SocialProfilePrivacyConfirmationViewModel.this.new C15263a(continuation);
            c15263a.f51783b = obj;
            return c15263a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15263a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51782a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = SocialProfilePrivacyConfirmationViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51783b;
                C19981l.m26525g(interfaceC4052G2, "<this>");
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                AccountStoreInterface accountStoreInterfaceM26791a = C0767v.m1394e().m26791a();
                if (accountStoreInterfaceM26791a == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("AccountStore is null");
                    C0514b.m950i(interfaceC4052G2, new C1327j(illegalStateException, 9));
                    socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, illegalStateException));
                    return Unit.f64582a;
                }
                long jDsid = accountStoreInterfaceM26791a.dsid();
                if (jDsid == 0) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Invalid DSID");
                    C0514b.m950i(interfaceC4052G2, new C0319i(illegalStateException2, 7));
                    socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, illegalStateException2));
                    return Unit.f64582a;
                }
                this.f51783b = interfaceC4052G2;
                this.f51782a = 1;
                Object objM32202a = C25789q.m32202a(jDsid, this);
                if (objM32202a == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM32202a;
                interfaceC4052G = interfaceC4052G2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51783b;
                C8541r.m11034b(obj);
            }
            UserProfile userProfile = (UserProfile) obj;
            C7768q.m10244a(userProfile);
            if (userProfile != null) {
                socialProfilePrivacyConfirmationViewModel.cachedUserProfile = userProfile;
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, userProfile, null));
            } else {
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("User profile is null")));
            }
            C19981l.m26525g(interfaceC4052G, "<this>");
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15264b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfilePrivacyConfirmationViewModel f51785a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15264b(SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51785a = socialProfilePrivacyConfirmationViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15268f c15268f = C15268f.f51793a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = this.f51785a;
            C0514b.m950i(socialProfilePrivacyConfirmationViewModel, c15268f);
            socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new C11590T0(socialProfilePrivacyConfirmationViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15265c extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfilePrivacyConfirmationViewModel f51786a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15265c(SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51786a = socialProfilePrivacyConfirmationViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15266d c15266d = C15266d.f51787a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = this.f51786a;
            C0514b.m950i(socialProfilePrivacyConfirmationViewModel, c15266d);
            socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new C11590T0(socialProfilePrivacyConfirmationViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15266d implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15266d f51787a = new C15266d();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating privacy preference: ";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$updateUserPrivacyPreference$1", m24904f = "SocialProfilePrivacyConfirmationViewModel.kt", m24905l = {142}, m24906m = "invokeSuspend")
    public static final class C15267e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51788a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51789b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f51791d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f51792e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15267e(boolean z10, boolean z11, Continuation<? super C15267e> continuation) {
            super(2, continuation);
            this.f51791d = z10;
            this.f51792e = z11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15267e c15267e = SocialProfilePrivacyConfirmationViewModel.this.new C15267e(this.f51791d, this.f51792e, continuation);
            c15267e.f51789b = obj;
            return c15267e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15267e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51788a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = SocialProfilePrivacyConfirmationViewModel.this;
            boolean z10 = this.f51792e;
            boolean z11 = this.f51791d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51789b;
                C19981l.m26525g(interfaceC4052G2, "<this>");
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                C7768q c7768q = C7768q.f26510a;
                Map mapM14324s = C10056H.m14324s(new Pair(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, Boolean.valueOf(z11)), new Pair(PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, Boolean.valueOf(z10)));
                this.f51789b = interfaceC4052G2;
                this.f51788a = 1;
                c7768q.getClass();
                Object objM10245d = C7768q.m10245d(mapM14324s, this);
                if (objM10245d == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM10245d;
                interfaceC4052G = interfaceC4052G2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51789b;
                C8541r.m11034b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            UserProfile userProfile = socialProfilePrivacyConfirmationViewModel.cachedUserProfile;
            if (userProfile != null) {
                userProfile.setDiscoverableByContact(z11);
                userProfile.setContactsCheckAllowed(z10);
                C7768q.m10244a(userProfile);
            }
            if (zBooleanValue) {
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, Unit.f64582a, null));
            } else {
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("updateSocialProfile returned null")));
            }
            C19981l.m26525g(interfaceC4052G, "<this>");
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15268f implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15268f f51793a = new C15268f();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching user profile: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfilePrivacyConfirmationViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this._userProfileResult = new MutableLiveData<>();
        this._updatePrivacyResult = new MutableLiveData<>();
        this.userProfileErrorHandler = new C15264b(this);
        this.updatePrivacyErrorHandler = new C15265c(this);
    }

    public final AbstractC9138H<C11590T0<Unit>> getUpdatePrivacyResult() {
        return this._updatePrivacyResult;
    }

    public final AbstractC9138H<C11590T0<UserProfile>> getUserProfileResult() {
        return this._userProfileResult;
    }

    public final void loadUserProfile() {
        InterfaceC4124r0 interfaceC4124r0 = this.loadProfileJob;
        if ((interfaceC4124r0 == null || !interfaceC4124r0.isActive()) && this.cachedUserProfile == null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            this.loadProfileJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.userProfileErrorHandler), null, new C15263a(null), 2);
        }
    }

    public final void updateUserPrivacyPreference(boolean isDiscoverable, boolean isContactCheckAllowed) {
        InterfaceC4124r0 interfaceC4124r0 = this.updatePrivacyJob;
        if (interfaceC4124r0 == null || !interfaceC4124r0.isActive()) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            this.updatePrivacyJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.updatePrivacyErrorHandler), null, new C15267e(isDiscoverable, isContactCheckAllowed, null), 2);
        }
    }
}
