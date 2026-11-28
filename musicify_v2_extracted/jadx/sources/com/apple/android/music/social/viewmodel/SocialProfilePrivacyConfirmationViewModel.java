package com.apple.android.music.social.viewmodel;

import Ba.C0966i;
import C3.C0984b;
import D1.v;
import F7.C1131j;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p150gi.i;
import p308oi.p;
import p516zb.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u001e8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadUserProfile", "()V", "", "isDiscoverable", PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, "updateUserPrivacyPreference", "(ZZ)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "cachedUserProfile", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "_updatePrivacyResult", "LNj/r0;", "loadProfileJob", "LNj/r0;", "updatePrivacyJob", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updatePrivacyErrorHandler", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getUpdatePrivacyResult", "updatePrivacyResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfilePrivacyConfirmationViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<T0<Unit>> _updatePrivacyResult;
    private final MutableLiveData<T0<UserProfile>> _userProfileResult;
    private volatile UserProfile cachedUserProfile;
    private InterfaceC1721r0 loadProfileJob;
    private final D updatePrivacyErrorHandler;
    private InterfaceC1721r0 updatePrivacyJob;
    private final D userProfileErrorHandler;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$loadUserProfile$1", f = "SocialProfilePrivacyConfirmationViewModel.kt", l = {104}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50412b;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = SocialProfilePrivacyConfirmationViewModel.this.new a(continuation);
            aVar.f50412b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50411a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = SocialProfilePrivacyConfirmationViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50412b;
                l.g(g11, "<this>");
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(U0.LOADING, null, null));
                AccountStoreInterface accountStoreInterfaceA = v.e().a();
                if (accountStoreInterfaceA == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("AccountStore is null");
                    C0984b.i(g11, new C1131j(illegalStateException, 9));
                    socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(U0.FAIL, null, illegalStateException));
                    return Unit.f62964a;
                }
                long jDsid = accountStoreInterfaceA.dsid();
                if (jDsid == 0) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Invalid DSID");
                    C0984b.i(g11, new C0966i(illegalStateException2, 7));
                    socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(U0.FAIL, null, illegalStateException2));
                    return Unit.f62964a;
                }
                this.f50412b = g11;
                this.f50411a = 1;
                Object objA = q.a(jDsid, this);
                if (objA == aVar) {
                    return aVar;
                }
                obj = objA;
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50412b;
                r.b(obj);
            }
            UserProfile userProfile = (UserProfile) obj;
            Xa.q.a(userProfile);
            if (userProfile != null) {
                socialProfilePrivacyConfirmationViewModel.cachedUserProfile = userProfile;
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(U0.SUCCESS, userProfile, null));
            } else {
                socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(U0.FAIL, null, new IllegalStateException("User profile is null")));
            }
            l.g(g10, "<this>");
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfilePrivacyConfirmationViewModel f50414a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50414a = socialProfilePrivacyConfirmationViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            f fVar = f.f50422a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = this.f50414a;
            C0984b.i(socialProfilePrivacyConfirmationViewModel, fVar);
            socialProfilePrivacyConfirmationViewModel._userProfileResult.postValue(new T0(socialProfilePrivacyConfirmationViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfilePrivacyConfirmationViewModel f50415a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50415a = socialProfilePrivacyConfirmationViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            d dVar = d.f50416a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = this.f50415a;
            C0984b.i(socialProfilePrivacyConfirmationViewModel, dVar);
            socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new T0(socialProfilePrivacyConfirmationViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f50416a = new d();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating privacy preference: ";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$updateUserPrivacyPreference$1", f = "SocialProfilePrivacyConfirmationViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50418b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f50420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50421e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, boolean z11, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f50420d = z10;
            this.f50421e = z11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = SocialProfilePrivacyConfirmationViewModel.this.new e(this.f50420d, this.f50421e, continuation);
            eVar.f50418b = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50417a;
            SocialProfilePrivacyConfirmationViewModel socialProfilePrivacyConfirmationViewModel = SocialProfilePrivacyConfirmationViewModel.this;
            boolean z10 = this.f50421e;
            boolean z11 = this.f50420d;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50418b;
                l.g(g11, "<this>");
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new T0(U0.LOADING, null, null));
                Xa.q qVar = Xa.q.f26161a;
                Map mapS = H.s(new Pair(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, Boolean.valueOf(z11)), new Pair(PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, Boolean.valueOf(z10)));
                this.f50418b = g11;
                this.f50417a = 1;
                qVar.getClass();
                Object objD = Xa.q.d(mapS, this);
                if (objD == aVar) {
                    return aVar;
                }
                obj = objD;
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50418b;
                r.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            UserProfile userProfile = socialProfilePrivacyConfirmationViewModel.cachedUserProfile;
            if (userProfile != null) {
                userProfile.setDiscoverableByContact(z11);
                userProfile.setContactsCheckAllowed(z10);
                Xa.q.a(userProfile);
            }
            if (zBooleanValue) {
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new T0(U0.SUCCESS, Unit.f62964a, null));
            } else {
                socialProfilePrivacyConfirmationViewModel._updatePrivacyResult.postValue(new T0(U0.FAIL, null, new IllegalStateException("updateSocialProfile returned null")));
            }
            l.g(g10, "<this>");
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f50422a = new f();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching user profile: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfilePrivacyConfirmationViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this._userProfileResult = new MutableLiveData<>();
        this._updatePrivacyResult = new MutableLiveData<>();
        this.userProfileErrorHandler = new b(this);
        this.updatePrivacyErrorHandler = new c(this);
    }

    public final androidx.lifecycle.H<T0<Unit>> getUpdatePrivacyResult() {
        return this._updatePrivacyResult;
    }

    public final androidx.lifecycle.H<T0<UserProfile>> getUserProfileResult() {
        return this._userProfileResult;
    }

    public final void loadUserProfile() {
        InterfaceC1721r0 interfaceC1721r0 = this.loadProfileJob;
        if ((interfaceC1721r0 == null || !interfaceC1721r0.isActive()) && this.cachedUserProfile == null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            this.loadProfileJob = C1699g.c(aVarA, Xj.b.f26480b.plus(this.userProfileErrorHandler), null, new a(null), 2);
        }
    }

    public final void updateUserPrivacyPreference(boolean isDiscoverable, boolean isContactCheckAllowed) {
        InterfaceC1721r0 interfaceC1721r0 = this.updatePrivacyJob;
        if (interfaceC1721r0 == null || !interfaceC1721r0.isActive()) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            this.updatePrivacyJob = C1699g.c(aVarA, Xj.b.f26480b.plus(this.updatePrivacyErrorHandler), null, new e(isDiscoverable, isContactCheckAllowed, null), 2);
        }
    }
}
