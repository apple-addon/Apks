package com.apple.android.music.settings.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p195J3.C2454F;
import p199J7.C2850b;
import p244Lb.C3486b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p346Qa.C4775a;
import p346Qa.C4776b;
import p347Qb.C4777a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p387S9.C5761d;
import p387S9.C5762e;
import p484X6.C7680e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001f\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c018F¢\u0006\u0006\u001a\u0004\b5\u00103R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f018F¢\u0006\u0006\u001a\u0004\b7\u00103¨\u0006:"}, m26487d2 = {"Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "", "loadSocialProfile", "()V", "getCommerceOffers", "getLinkedApps", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "", "LS9/e;", "_musicSDKAccessList", "", "_isUserEligibleFreeTrial", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "socialProfileApi$delegate", "getSocialProfileApi", "socialProfileApi", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getMusicSDKAccessList", "musicSDKAccessList", "isUserEligibleFreeTrial", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "AccountSettingsViewModel";
    private final MutableLiveData<Boolean> _isUserEligibleFreeTrial;
    private final MutableLiveData<List<C5762e>> _musicSDKAccessList;
    private final MutableLiveData<C11590T0<PersonalSocialProfile>> _userProfileResult;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private SocialProfile socialProfile;

    /* JADX INFO: renamed from: socialProfileApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k socialProfileApi;
    private static final Gson gson = new Gson();

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getCommerceOffers$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {101}, m24906m = "invokeSuspend")
    public static final class C14815b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50596a;

        public C14815b(Continuation<? super C14815b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14815b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14815b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            UserInfo userInfo;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50596a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    C2850b.f9349c = C15564i.m19439v(AppleMusicApplication.C10541a.m15193a());
                    synchronized (C19965G.f64588a.mo26494b(C2850b.class)) {
                        try {
                            if (C2850b.f9350d == null) {
                                C2850b.f9350d = new C2850b(contextM15193a);
                            }
                            Unit unit = Unit.f64582a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C2850b c2850b = C2850b.f9350d;
                    if (c2850b == null) {
                        C19981l.m26531m("INSTANCE");
                        throw null;
                    }
                    this.f50596a = 1;
                    obj = c2850b.getOffers(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) obj;
                ExtensionsKt.m19318x(AccountSettingsViewModel.this._isUserEligibleFreeTrial, Boolean.valueOf((commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null) ? false : userInfo.isEligibleForFreeTrial()));
            } catch (IOException unused) {
                String unused2 = AccountSettingsViewModel.TAG;
                ExtensionsKt.m19318x(AccountSettingsViewModel.this._isUserEligibleFreeTrial, Boolean.FALSE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14816c extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getLinkedApps$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {C13449BR.displayTextTitle}, m24906m = "invokeSuspend")
    public static final class C14817d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50598a;

        public C14817d(Continuation<? super C14817d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14817d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14817d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50598a;
            AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = accountSettingsViewModel.getMediaApi();
                this.f50598a = 1;
                obj = mediaApi.mo30567E(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C5761d c5761d = (C5761d) obj;
            List<C5762e> list = c5761d != null ? c5761d.f19445c : null;
            Integer num = list != null ? new Integer(list.size()) : null;
            if (num != null && num.intValue() > 0) {
                ExtensionsKt.m19318x(accountSettingsViewModel._musicSDKAccessList, list);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14818e extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AccountSettingsViewModel f50600a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14818e(AccountSettingsViewModel accountSettingsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50600a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
            ExtensionsKt.m19318x(this.f50600a._userProfileResult, new C11590T0(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$loadSocialProfile$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {84}, m24906m = "invokeSuspend")
    public static final class C14819f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50601a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50602b;

        public C14819f(Continuation<? super C14819f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14819f c14819f = AccountSettingsViewModel.this.new C14819f(continuation);
            c14819f.f50602b = obj;
            return c14819f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14819f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50601a;
            AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50602b;
                String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
                InterfaceC24474a socialProfileApi = accountSettingsViewModel.getSocialProfileApi();
                C4777a.f15977a.getClass();
                boolean zM7056j = C4777a.m7056j();
                this.f50602b = interfaceC4052G;
                this.f50601a = 1;
                obj = socialProfileApi.mo30583M(strStoreFrontLanguageOrDefault, zM7056j, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
            if (personalSocialProfile != null) {
                ExtensionsKt.m19318x(accountSettingsViewModel._userProfileResult, new C11590T0(EnumC11592U0.SUCCESS, personalSocialProfile, null));
            } else {
                Exception exc = new Exception("loadSocialProfile: User Social profile not found. Response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null));
                String unused = AccountSettingsViewModel.TAG;
                exc.getMessage();
                ExtensionsKt.m19318x(accountSettingsViewModel._userProfileResult, new C11590T0(EnumC11592U0.FAIL, null, exc));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {142}, m24906m = "revokeAppPermissions")
    public static final class C14820g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50604a;

        /* JADX INFO: renamed from: c */
        public int f50606c;

        public C14820g(Continuation<? super C14820g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50604a = obj;
            this.f50606c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.revokeAppPermissions(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {127, 130}, m24906m = "invokeSuspend")
    public static final class C14821h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50607a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f50608b;

        /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC21222a<Unit> f50609a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50609a = interfaceC21222a;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f50609a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4589a c4589a, Continuation<? super Unit> continuation) {
                return ((a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f50609a.invoke();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C4589a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4879n0 f50610a;

            /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f50611a;

                /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26180a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f50612a;

                    /* JADX INFO: renamed from: b */
                    public int f50613b;

                    public C26180a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f50612a = obj;
                        this.f50613b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f50611a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26180a c26180a;
                    if (continuation instanceof C26180a) {
                        c26180a = (C26180a) continuation;
                        int i10 = c26180a.f50613b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26180a.f50613b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26180a = new C26180a(continuation);
                        }
                    } else {
                        c26180a = new C26180a(continuation);
                    }
                    Object obj2 = c26180a.f50612a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26180a.f50613b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (((C4589a) obj).f15516a == EnumC15618e.ACCOUNT_CHANGE) {
                            c26180a.f50613b = 1;
                            if (this.f50611a.emit(obj, c26180a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4879n0 interfaceC4879n0) {
                this.f50610a = interfaceC4879n0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f50610a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14821h(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C14821h> continuation) {
            super(2, continuation);
            this.f50608b = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14821h(this.f50608b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14821h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (com.apple.android.music.library3.C12947Q0.m16681k(r1, r6, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50607a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7680e c7680e = C7680e.f26212a;
                this.f50607a = 1;
                if (c7680e.m10215d(this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            C4594f.f15522a.getClass();
            b bVar = new b(C4594f.f15531j);
            a aVar = new a(this.f50608b, null);
            this.f50607a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this._userProfileResult = new MutableLiveData<>();
        this._musicSDKAccessList = new MutableLiveData<>();
        this._isUserEligibleFreeTrial = new MutableLiveData<>(Boolean.FALSE);
        this.mediaApi = C8535l.m11031b(new C4775a(0));
        this.socialProfileApi = C8535l.m11031b(new C4776b(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getSocialProfileApi() {
        return (InterfaceC24474a) this.socialProfileApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a socialProfileApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    public final void getCommerceOffers() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14815b(null), 2);
    }

    public final void getLinkedApps() {
        C14816c c14816c = new C14816c(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14816c), null, new C14817d(null), 2);
    }

    public final AbstractC9138H<List<C5762e>> getMusicSDKAccessList() {
        return this._musicSDKAccessList;
    }

    public final UserProfile getProfile() {
        return C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
    }

    public final SocialProfile getSocialProfile() {
        return this.socialProfile;
    }

    public final AbstractC9138H<C11590T0<PersonalSocialProfile>> getUserProfileResult() {
        return this._userProfileResult;
    }

    public final AbstractC9138H<Boolean> isUserEligibleFreeTrial() {
        return this._isUserEligibleFreeTrial;
    }

    public final void loadSocialProfile() {
        C14818e c14818e = new C14818e(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14818e), null, new C14819f(null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object revokeAppPermissions(String str, Continuation<? super BaseResponse> continuation) {
        C14820g c14820g;
        if (continuation instanceof C14820g) {
            c14820g = (C14820g) continuation;
            int i10 = c14820g.f50606c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14820g.f50606c = i10 - Integer.MIN_VALUE;
            } else {
                c14820g = new C14820g(continuation);
            }
        } else {
            c14820g = new C14820g(continuation);
        }
        Object objM5408a = c14820g.f50604a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14820g.f50606c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM5408a);
                C0767v.m1394e();
                c14820g.f50606c = 1;
                objM5408a = C3486b.m5408a(str, c14820g);
                if (objM5408a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM5408a);
            }
            return (BaseResponse) gson.fromJson((String) objM5408a, BaseResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void setSocialProfile(SocialProfile socialProfile) {
        this.socialProfile = socialProfile;
    }

    public final void signOut(InterfaceC21222a<Unit> onSignOut) {
        C19981l.m26525g(onSignOut, "onSignOut");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14821h(onSignOut, null), 3);
    }
}
