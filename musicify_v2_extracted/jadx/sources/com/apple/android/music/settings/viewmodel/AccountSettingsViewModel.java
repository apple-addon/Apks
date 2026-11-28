package com.apple.android.music.settings.viewmodel;

import D1.v;
import J3.F;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.k;
import p020ai.r;
import p042bi.n;
import p129fi.a;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001f\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c018F¢\u0006\u0006\u001a\u0004\b5\u00103R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f018F¢\u0006\u0006\u001a\u0004\b7\u00103¨\u0006:"}, d2 = {"Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "", "loadSocialProfile", "()V", "getCommerceOffers", "getLinkedApps", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "", "LS9/e;", "_musicSDKAccessList", "", "_isUserEligibleFreeTrial", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "socialProfileApi$delegate", "getSocialProfileApi", "socialProfileApi", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getMusicSDKAccessList", "musicSDKAccessList", "isUserEligibleFreeTrial", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "AccountSettingsViewModel";
    private final MutableLiveData<Boolean> _isUserEligibleFreeTrial;
    private final MutableLiveData<List<S9.e>> _musicSDKAccessList;
    private final MutableLiveData<T0<PersonalSocialProfile>> _userProfileResult;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi;
    private SocialProfile socialProfile;

    /* JADX INFO: renamed from: socialProfileApi$delegate, reason: from kotlin metadata */
    private final k socialProfileApi;
    private static final Gson gson = new Gson();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getCommerceOffers$1", f = "AccountSettingsViewModel.kt", l = {101}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49228a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            UserInfo userInfo;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f49228a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    J7.b.f9237c = C4153i.v(AppleMusicApplication.a.a());
                    synchronized (kotlin.jvm.internal.G.f62970a.b(J7.b.class)) {
                        try {
                            if (J7.b.f9238d == null) {
                                J7.b.f9238d = new J7.b(contextA);
                            }
                            Unit unit = Unit.f62964a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    J7.b bVar = J7.b.f9238d;
                    if (bVar == null) {
                        l.m("INSTANCE");
                        throw null;
                    }
                    this.f49228a = 1;
                    obj = bVar.getOffers(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) obj;
                ExtensionsKt.x(AccountSettingsViewModel.this._isUserEligibleFreeTrial, Boolean.valueOf((commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null) ? false : userInfo.isEligibleForFreeTrial()));
            } catch (IOException unused) {
                String unused2 = AccountSettingsViewModel.TAG;
                ExtensionsKt.x(AccountSettingsViewModel.this._isUserEligibleFreeTrial, Boolean.FALSE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getLinkedApps$1", f = "AccountSettingsViewModel.kt", l = {BR.displayTextTitle}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49230a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f49230a;
            AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = accountSettingsViewModel.getMediaApi();
                this.f49230a = 1;
                obj = mediaApi.E(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            S9.d dVar = (S9.d) obj;
            List<S9.e> list = dVar != null ? dVar.f19198c : null;
            Integer num = list != null ? new Integer(list.size()) : null;
            if (num != null && num.intValue() > 0) {
                ExtensionsKt.x(accountSettingsViewModel._musicSDKAccessList, list);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccountSettingsViewModel f49232a;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(AccountSettingsViewModel accountSettingsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f49232a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
            ExtensionsKt.x(this.f49232a._userProfileResult, new T0(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$loadSocialProfile$1", f = "AccountSettingsViewModel.kt", l = {84}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49234b;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = AccountSettingsViewModel.this.new f(continuation);
            fVar.f49234b = obj;
            return fVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f49233a;
            AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f49234b;
                String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
                InterfaceC6589a socialProfileApi = accountSettingsViewModel.getSocialProfileApi();
                Qb.a.f15781a.getClass();
                boolean zJ = Qb.a.j();
                this.f49234b = g10;
                this.f49233a = 1;
                obj = socialProfileApi.M(strStoreFrontLanguageOrDefault, zJ, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data);
            PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
            if (personalSocialProfile != null) {
                ExtensionsKt.x(accountSettingsViewModel._userProfileResult, new T0(U0.SUCCESS, personalSocialProfile, null));
            } else {
                Exception exc = new Exception("loadSocialProfile: User Social profile not found. Response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null));
                String unused = AccountSettingsViewModel.TAG;
                exc.getMessage();
                ExtensionsKt.x(accountSettingsViewModel._userProfileResult, new T0(U0.FAIL, null, exc));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {142}, m = "revokeAppPermissions")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49236a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49238c;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49236a = obj;
            this.f49238c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.revokeAppPermissions(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1", f = "AccountSettingsViewModel.kt", l = {127, 130}, m = "invokeSuspend")
    public static final class h extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f49240b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$2", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements p<P9.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<Unit> f49241a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p308oi.a<Unit> aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49241a = aVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49241a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(P9.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                this.f49241a.invoke();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n0 f49242a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f49243a;

                /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsViewModel.kt", l = {50}, m = "emit")
                public static final class C0574a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f49244a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49245b;

                    public C0574a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f49244a = obj;
                        this.f49245b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f49243a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0574a c0574a;
                    if (continuation instanceof C0574a) {
                        c0574a = (C0574a) continuation;
                        int i10 = c0574a.f49245b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0574a.f49245b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0574a = new C0574a(continuation);
                        }
                    } else {
                        c0574a = new C0574a(continuation);
                    }
                    Object obj2 = c0574a.f49244a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0574a.f49245b;
                    if (i11 == 0) {
                        r.b(obj2);
                        if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE) {
                            c0574a.f49245b = 1;
                            if (this.f49243a.emit(obj, c0574a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(n0 n0Var) {
                this.f49242a = n0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f49242a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p308oi.a<Unit> aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f49240b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f49240b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (com.apple.android.music.library3.Q0.k(r1, r6, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49239a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L47
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                X6.e r6 = X6.e.f25863a
                r5.f49239a = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L2a
                goto L46
            L2a:
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b
                r1.<init>(r6)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a r6 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a
                oi.a<kotlin.Unit> r3 = r5.f49240b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f49239a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this._userProfileResult = new MutableLiveData<>();
        this._musicSDKAccessList = new MutableLiveData<>();
        this._isUserEligibleFreeTrial = new MutableLiveData<>(Boolean.FALSE);
        this.mediaApi = p020ai.l.b(new Qa.a(0));
        this.socialProfileApi = p020ai.l.b(new Qa.b(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getSocialProfileApi() {
        return (InterfaceC6589a) this.socialProfileApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a socialProfileApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    public final void getCommerceOffers() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new b(null), 2);
    }

    public final void getLinkedApps() {
        c cVar = new c(D.a.f13561a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar2 = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(cVar), null, new d(null), 2);
    }

    public final H<List<S9.e>> getMusicSDKAccessList() {
        return this._musicSDKAccessList;
    }

    public final UserProfile getProfile() {
        return v.e().i().userProfile(F.b());
    }

    public final SocialProfile getSocialProfile() {
        return this.socialProfile;
    }

    public final H<T0<PersonalSocialProfile>> getUserProfileResult() {
        return this._userProfileResult;
    }

    public final H<Boolean> isUserEligibleFreeTrial() {
        return this._isUserEligibleFreeTrial;
    }

    public final void loadSocialProfile() {
        e eVar = new e(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(eVar), null, new f(null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object revokeAppPermissions(String str, Continuation<? super BaseResponse> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f49238c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f49238c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objA = gVar.f49236a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = gVar.f49238c;
        try {
            if (i11 == 0) {
                r.b(objA);
                v.e();
                gVar.f49238c = 1;
                objA = Lb.b.a(str, gVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objA);
            }
            return (BaseResponse) gson.fromJson((String) objA, BaseResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void setSocialProfile(SocialProfile socialProfile) {
        this.socialProfile = socialProfile;
    }

    public final void signOut(p308oi.a<Unit> onSignOut) {
        l.g(onSignOut, "onSignOut");
        C1699g.c(c0.a(this), null, null, new h(onSignOut, null), 3);
    }
}
