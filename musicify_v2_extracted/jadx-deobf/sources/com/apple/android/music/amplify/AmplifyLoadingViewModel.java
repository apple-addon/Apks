package com.apple.android.music.amplify;

import ai.C8537n;
import ai.C8541r;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.commerce.model.RedeemActionType;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreListener;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import org.json.JSONException;
import org.json.JSONObject;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p199J7.C2850b;
import p270Mh.C3747a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p546a7.C8428a;
import p546a7.C8439l;
import p803oi.InterfaceC21237p;
import p883tb.C23314g;
import p890u3.C23408a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0016R#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b8\u00109*\u0004\b:\u0010;R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100078F¢\u0006\u0006\u001a\u0004\b=\u00109R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102078F¢\u0006\u0006\u001a\u0004\b?\u00109R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104078F¢\u0006\u0006\u001a\u0004\bA\u00109R!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001c078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bC\u00109*\u0004\bD\u0010;¨\u0006H"}, m26487d2 = {"Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "code", "", "redeemCode", "(Ljava/lang/String;)V", "getRedeemCodeDetails", "postRedeemCodeDetails", "()V", "resumeRedeemFlow", "redeemCodeSrv", TtmlNode.TAG_BODY, "redeemCodeWithBody", "redeemCodeSrv_New", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "responseMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "MZFreeProductCodeAlreadyClaimed", "I", "MZFreeProductCodeMaximumReached", "MZFreeProductCodeNoSuchExplanation", "", "dismissOnError", "Z", "getDismissOnError", "()Z", "setDismissOnError", "(Z)V", "retryRedeem", "getRetryRedeem", "()I", "setRetryRedeem", "(I)V", "flowInterrupted", "getFlowInterrupted", "setFlowInterrupted", "hasNavigatedToGoslo", "getHasNavigatedToGoslo", "setHasNavigatedToGoslo", "codeToUse", "Ljava/lang/String;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "_codeDetailsResponseLiveData", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "_redeemCodeSrvResponseLiveData", "", "_redeemCodeSrvErrorResponseLiveData", "loadingMutableLiveData", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "getResponseLiveData$delegate", "(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;", "responseLiveData", "getCodeDetailsResponseLiveData", "codeDetailsResponseLiveData", "getRedeemCodeSrvResponseLiveData", "redeemCodeSrvResponseLiveData", "getRedeemCodeSrvErrorResponseLiveData", "redeemCodeSrvErrorResponseLiveData", "getLoadingLiveData", "getLoadingLiveData$delegate", "loadingLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmplifyLoadingViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "AmplifyLoadingViewModel";
    private final int MZFreeProductCodeAlreadyClaimed;
    private final int MZFreeProductCodeMaximumReached;
    private final int MZFreeProductCodeNoSuchExplanation;
    private final MutableLiveData<RedeemCodeDetailsResponse> _codeDetailsResponseLiveData;
    private final MutableLiveData<Throwable> _redeemCodeSrvErrorResponseLiveData;
    private final MutableLiveData<RedeemCodeResponse> _redeemCodeSrvResponseLiveData;
    private String codeToUse;
    private boolean dismissOnError;
    private boolean flowInterrupted;
    private boolean hasNavigatedToGoslo;
    private final MutableLiveData<Boolean> loadingMutableLiveData;
    private final MutableLiveData<IAPRedeemCodeResponse> responseMutableLiveData;
    private int retryRedeem;

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1", m24904f = "AmplifyLoadingViewModel.kt", m24905l = {112}, m24906m = "invokeSuspend")
    public static final class C10614b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39462a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39463b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AmplifyLoadingViewModel f39464c;

        /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1$1$1$1", m24904f = "AmplifyLoadingViewModel.kt", m24905l = {122}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f39465a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f39466b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39466b = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f39466b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f39465a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4777a c4777a = C4777a.f15977a;
                    this.f39465a = 1;
                    String str = this.f39466b;
                    c4777a.getClass();
                    if (C4777a.m7058l(str, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$b$b */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f39467a;

            static {
                int[] iArr = new int[RedeemActionType.values().length];
                try {
                    iArr[RedeemActionType.BUY_PRODUCT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RedeemActionType.REDEEM_CODE_SRV.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f39467a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10614b(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super C10614b> continuation) {
            super(2, continuation);
            this.f39463b = str;
            this.f39464c = amplifyLoadingViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10614b(this.f39463b, this.f39464c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10614b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C10614b c10614b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39462a;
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
                String str = this.f39463b;
                this.f39462a = 1;
                c10614b = this;
                obj = CommerceApi.DefaultImpls.getRedeemCodeDetails$default(c2850b, str, false, c10614b, 2, null);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                c10614b = this;
            }
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = (RedeemCodeDetailsResponse) obj;
            if (redeemCodeDetailsResponse != null) {
                AmplifyLoadingViewModel amplifyLoadingViewModel = c10614b.f39464c;
                String str2 = c10614b.f39463b;
                String unused = AmplifyLoadingViewModel.TAG;
                int i11 = b.f39467a[redeemCodeDetailsResponse.getRedeemActionType().ordinal()];
                if (i11 == 1) {
                    String unused2 = AmplifyLoadingViewModel.TAG;
                    redeemCodeDetailsResponse.getBuyParams();
                    String buyParams = redeemCodeDetailsResponse.getBuyParams();
                    if (buyParams != null) {
                        C4101g.m6221c(C9161c0.m12808a(amplifyLoadingViewModel), null, null, new a(buyParams, null), 3);
                    }
                } else {
                    if (i11 != 2) {
                        throw new C8537n();
                    }
                    String unused3 = AmplifyLoadingViewModel.TAG;
                    redeemCodeDetailsResponse.getBuyParams();
                    String code = redeemCodeDetailsResponse.getCode();
                    if (code != null) {
                        str2 = code;
                    }
                    amplifyLoadingViewModel.codeToUse = str2;
                    amplifyLoadingViewModel.redeemCodeSrv(amplifyLoadingViewModel.codeToUse);
                }
            }
            String unused4 = AmplifyLoadingViewModel.TAG;
            if (redeemCodeDetailsResponse != null) {
                redeemCodeDetailsResponse.getBuyParams();
            }
            RedeemActionType redeemActionType = redeemCodeDetailsResponse != null ? redeemCodeDetailsResponse.getRedeemActionType() : null;
            if (redeemCodeDetailsResponse != null) {
                redeemCodeDetailsResponse.getHasError();
            }
            Objects.toString(redeemCodeDetailsResponse);
            Objects.toString(redeemActionType);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$postRedeemCodeDetails$1$1", m24904f = "AmplifyLoadingViewModel.kt", m24905l = {C13449BR.forceLyricsButtonEnabled}, m24906m = "invokeSuspend")
    public static final class C10615c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39468a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39469b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AmplifyLoadingViewModel f39470c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10615c(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super C10615c> continuation) {
            super(2, continuation);
            this.f39469b = str;
            this.f39470c = amplifyLoadingViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10615c(this.f39469b, this.f39470c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10615c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39468a;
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
                String str = this.f39469b;
                this.f39468a = 1;
                obj = c2850b.getRedeemCodeDetails(str, false, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f39470c._codeDetailsResponseLiveData.postValue((RedeemCodeDetailsResponse) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCode$1", m24904f = "AmplifyLoadingViewModel.kt", m24905l = {87}, m24906m = "invokeSuspend")
    public static final class C10616d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39471a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39472b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AmplifyLoadingViewModel f39473c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10616d(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super C10616d> continuation) {
            super(2, continuation);
            this.f39472b = str;
            this.f39473c = amplifyLoadingViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10616d(this.f39472b, this.f39473c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10616d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39471a;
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
                String str = this.f39472b;
                this.f39471a = 1;
                obj = c2850b.redeemOffer(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            IAPRedeemCodeResponse iAPRedeemCodeResponse = (IAPRedeemCodeResponse) obj;
            String unused = AmplifyLoadingViewModel.TAG;
            if (iAPRedeemCodeResponse != null) {
                iAPRedeemCodeResponse.getExternalOfferId();
            }
            if (iAPRedeemCodeResponse != null) {
                iAPRedeemCodeResponse.getSkuId();
            }
            if (iAPRedeemCodeResponse != null) {
                iAPRedeemCodeResponse.getError();
            }
            Objects.toString(iAPRedeemCodeResponse);
            this.f39473c.loadingMutableLiveData.postValue(Boolean.FALSE);
            if (iAPRedeemCodeResponse != null) {
                this.f39473c.responseMutableLiveData.postValue(iAPRedeemCodeResponse);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCodeSrv_New$1$3", m24904f = "AmplifyLoadingViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10617e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C10617e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10617e(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10617e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10618f implements InterfaceC0873e<RedeemCodeResponse> {
        public C10618f() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(RedeemCodeResponse redeemCodeResponse) {
            RedeemCodeResponse redeemCodeResponse2 = redeemCodeResponse;
            C19981l.m26525g(redeemCodeResponse2, "redeemCodeResponse");
            String unused = AmplifyLoadingViewModel.TAG;
            redeemCodeResponse2.toString();
            AmplifyLoadingViewModel amplifyLoadingViewModel = AmplifyLoadingViewModel.this;
            amplifyLoadingViewModel._redeemCodeSrvResponseLiveData.postValue(redeemCodeResponse2);
            amplifyLoadingViewModel.setFlowInterrupted(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmplifyLoadingViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.responseMutableLiveData = new MutableLiveData<>();
        this.MZFreeProductCodeAlreadyClaimed = 9503;
        this.MZFreeProductCodeMaximumReached = 9510;
        this.MZFreeProductCodeNoSuchExplanation = 9502;
        this._codeDetailsResponseLiveData = new MutableLiveData<>();
        this._redeemCodeSrvResponseLiveData = new MutableLiveData<>();
        this._redeemCodeSrvErrorResponseLiveData = new MutableLiveData<>();
        this.loadingMutableLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void redeemCodeSrv(String code) {
        String str = this.codeToUse;
        if (str != null) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = C19981l.m26526h(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                long jDsid = C0767v.m1394e().m26791a().dsid();
                int length2 = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = C19981l.m26526h(str.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                jSONObject.put("code", str.subSequence(i11, length2 + 1).toString());
                jSONObject.put("dsPersonId", jDsid);
            } catch (JSONException unused) {
            }
            redeemCodeWithBody(jSONObject.toString());
        }
    }

    private final void redeemCodeSrv_New(String code) {
        if (code != null) {
            int length = code.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = C19981l.m26526h(code.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (code.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            HashMap map = new HashMap();
            try {
                long jDsid = C0767v.m1394e().m26791a().dsid();
                int length2 = code.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = C19981l.m26526h(code.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                map.put("code", code.subSequence(i11, length2 + 1).toString());
                map.put("guid", C20236f0.m26744z().m6894a().m16345a());
                map.put("dsPersonId", String.valueOf(jDsid));
                map.put("response-content-type", "application\\/json");
            } catch (JSONException unused) {
            }
            redeemCodeWithBody(map.toString());
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C10617e(2, null), 2);
        }
    }

    @SuppressLint({"CheckResult"})
    private final void redeemCodeWithBody(String body) {
        C0767v.m1394e().m26791a().isLoggedIn();
        if (body == null || body.length() == 0) {
            return;
        }
        new C3747a(new C8439l(body)).m32294i(C25431a.m31570a()).m32295j(new C10618f(), new C8428a(this, 0, body));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    public static final void redeemCodeWithBody$lambda$5(AmplifyLoadingViewModel amplifyLoadingViewModel, String str, Throwable th2) {
        Integer num;
        Integer num2;
        int i10;
        Thread.currentThread().getName();
        Objects.toString(th2);
        if (th2 instanceof C23314g) {
            Thread.currentThread().getName();
            Objects.toString(th2);
            C23314g c23314g = (C23314g) th2;
            if (c23314g.f77957a == 405 && (i10 = amplifyLoadingViewModel.retryRedeem) < 2) {
                amplifyLoadingViewModel.retryRedeem = i10 + 1;
                amplifyLoadingViewModel.redeemCodeWithBody(str);
            } else if (c23314g != null) {
                int i11 = amplifyLoadingViewModel.MZFreeProductCodeAlreadyClaimed;
                Integer num3 = c23314g.f77958b;
                if (num3 != null && num3.intValue() == i11) {
                    amplifyLoadingViewModel.dismissOnError = true;
                } else if (c23314g != null) {
                    int i12 = amplifyLoadingViewModel.MZFreeProductCodeMaximumReached;
                    num2 = c23314g.f77958b;
                    if (num2 != null && num2.intValue() == i12) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    } else if (c23314g != null) {
                        int i13 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                        num = c23314g.f77958b;
                        if (num != null && num.intValue() == i13) {
                            amplifyLoadingViewModel.dismissOnError = true;
                        }
                    }
                } else if (c23314g != null) {
                    int i14 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                    num = c23314g.f77958b;
                    if (num != null) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    }
                }
            } else if (c23314g != null) {
                int i15 = amplifyLoadingViewModel.MZFreeProductCodeMaximumReached;
                num2 = c23314g.f77958b;
                if (num2 != null) {
                    amplifyLoadingViewModel.dismissOnError = true;
                } else if (c23314g != null) {
                    int i16 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                    num = c23314g.f77958b;
                    if (num != null) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    }
                }
            } else if (c23314g != null) {
                int i17 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                num = c23314g.f77958b;
                if (num != null) {
                    amplifyLoadingViewModel.dismissOnError = true;
                }
            }
        }
        amplifyLoadingViewModel.flowInterrupted = true;
        amplifyLoadingViewModel._redeemCodeSrvErrorResponseLiveData.postValue(th2);
    }

    public final AbstractC9138H<RedeemCodeDetailsResponse> getCodeDetailsResponseLiveData() {
        return this._codeDetailsResponseLiveData;
    }

    public final boolean getDismissOnError() {
        return this.dismissOnError;
    }

    public final boolean getFlowInterrupted() {
        return this.flowInterrupted;
    }

    public final boolean getHasNavigatedToGoslo() {
        return this.hasNavigatedToGoslo;
    }

    public final AbstractC9138H<Boolean> getLoadingLiveData() {
        return this.loadingMutableLiveData;
    }

    public final void getRedeemCodeDetails(String code) {
        if (code == null || code.length() == 0) {
            return;
        }
        C0767v.m1394e().m26791a().isLoggedIn();
        if (!C0767v.m1394e().m26791a().isLoggedIn()) {
            StoreListener.m19379c(new StoreListener.C15523c(null));
            return;
        }
        this.loadingMutableLiveData.postValue(Boolean.TRUE);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C10614b(code, this, null), 2);
    }

    public final AbstractC9138H<Throwable> getRedeemCodeSrvErrorResponseLiveData() {
        return this._redeemCodeSrvErrorResponseLiveData;
    }

    public final AbstractC9138H<RedeemCodeResponse> getRedeemCodeSrvResponseLiveData() {
        return this._redeemCodeSrvResponseLiveData;
    }

    public final AbstractC9138H<IAPRedeemCodeResponse> getResponseLiveData() {
        return this.responseMutableLiveData;
    }

    public final int getRetryRedeem() {
        return this.retryRedeem;
    }

    public final void postRedeemCodeDetails() {
        String str = this.codeToUse;
        if (str != null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C10615c(str, this, null), 2);
        }
    }

    public final void redeemCode(String code) {
        C19981l.m26525g(code, "code");
        C0767v.m1394e().m26791a().isLoggedIn();
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            this.hasNavigatedToGoslo = false;
            this.loadingMutableLiveData.postValue(Boolean.TRUE);
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C10616d(code, this, null), 2);
        }
    }

    public final void resumeRedeemFlow() {
        String str = this.codeToUse;
        if (str != null) {
            redeemCodeSrv(str);
        }
    }

    public final void setDismissOnError(boolean z10) {
        this.dismissOnError = z10;
    }

    public final void setFlowInterrupted(boolean z10) {
        this.flowInterrupted = z10;
    }

    public final void setHasNavigatedToGoslo(boolean z10) {
        this.hasNavigatedToGoslo = z10;
    }

    public final void setRetryRedeem(int i10) {
        this.retryRedeem = i10;
    }
}
