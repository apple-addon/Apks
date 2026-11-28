package com.apple.android.music.amplify;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.commerce.model.RedeemActionType;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.StoreListener;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import p020ai.n;
import p020ai.r;
import p129fi.a;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0016R#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b8\u00109*\u0004\b:\u0010;R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100078F¢\u0006\u0006\u001a\u0004\b=\u00109R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102078F¢\u0006\u0006\u001a\u0004\b?\u00109R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104078F¢\u0006\u0006\u001a\u0004\bA\u00109R!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001c078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bC\u00109*\u0004\bD\u0010;¨\u0006H"}, d2 = {"Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "code", "", "redeemCode", "(Ljava/lang/String;)V", "getRedeemCodeDetails", "postRedeemCodeDetails", "()V", "resumeRedeemFlow", "redeemCodeSrv", TtmlNode.TAG_BODY, "redeemCodeWithBody", "redeemCodeSrv_New", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "responseMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "MZFreeProductCodeAlreadyClaimed", "I", "MZFreeProductCodeMaximumReached", "MZFreeProductCodeNoSuchExplanation", "", "dismissOnError", "Z", "getDismissOnError", "()Z", "setDismissOnError", "(Z)V", "retryRedeem", "getRetryRedeem", "()I", "setRetryRedeem", "(I)V", "flowInterrupted", "getFlowInterrupted", "setFlowInterrupted", "hasNavigatedToGoslo", "getHasNavigatedToGoslo", "setHasNavigatedToGoslo", "codeToUse", "Ljava/lang/String;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "_codeDetailsResponseLiveData", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "_redeemCodeSrvResponseLiveData", "", "_redeemCodeSrvErrorResponseLiveData", "loadingMutableLiveData", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "getResponseLiveData$delegate", "(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;", "responseLiveData", "getCodeDetailsResponseLiveData", "codeDetailsResponseLiveData", "getRedeemCodeSrvResponseLiveData", "redeemCodeSrvResponseLiveData", "getRedeemCodeSrvErrorResponseLiveData", "redeemCodeSrvErrorResponseLiveData", "getLoadingLiveData", "getLoadingLiveData$delegate", "loadingLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1", f = "AmplifyLoadingViewModel.kt", l = {112}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AmplifyLoadingViewModel f38300c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1$1$1$1", f = "AmplifyLoadingViewModel.kt", l = {122}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f38301a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f38302b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f38302b = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f38302b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f38301a;
                if (i10 == 0) {
                    r.b(obj);
                    Qb.a aVar2 = Qb.a.f15781a;
                    this.f38301a = 1;
                    String str = this.f38302b;
                    aVar2.getClass();
                    if (Qb.a.l(str, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0461b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38303a;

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
                f38303a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38299b = str;
            this.f38300c = amplifyLoadingViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f38299b, this.f38300c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38298a;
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
                J7.b bVar2 = J7.b.f9238d;
                if (bVar2 == null) {
                    l.m("INSTANCE");
                    throw null;
                }
                String str = this.f38299b;
                this.f38298a = 1;
                bVar = this;
                obj = CommerceApi.DefaultImpls.getRedeemCodeDetails$default(bVar2, str, false, bVar, 2, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                bVar = this;
            }
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = (RedeemCodeDetailsResponse) obj;
            if (redeemCodeDetailsResponse != null) {
                AmplifyLoadingViewModel amplifyLoadingViewModel = bVar.f38300c;
                String str2 = bVar.f38299b;
                String unused = AmplifyLoadingViewModel.TAG;
                int i11 = C0461b.f38303a[redeemCodeDetailsResponse.getRedeemActionType().ordinal()];
                if (i11 == 1) {
                    String unused2 = AmplifyLoadingViewModel.TAG;
                    redeemCodeDetailsResponse.getBuyParams();
                    String buyParams = redeemCodeDetailsResponse.getBuyParams();
                    if (buyParams != null) {
                        C1699g.c(c0.a(amplifyLoadingViewModel), null, null, new a(buyParams, null), 3);
                    }
                } else {
                    if (i11 != 2) {
                        throw new n();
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
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$postRedeemCodeDetails$1$1", f = "AmplifyLoadingViewModel.kt", l = {BR.forceLyricsButtonEnabled}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AmplifyLoadingViewModel f38306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38305b = str;
            this.f38306c = amplifyLoadingViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f38305b, this.f38306c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f38304a;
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
                String str = this.f38305b;
                this.f38304a = 1;
                obj = bVar.getRedeemCodeDetails(str, false, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.f38306c._codeDetailsResponseLiveData.postValue((RedeemCodeDetailsResponse) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCode$1", f = "AmplifyLoadingViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AmplifyLoadingViewModel f38309c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, AmplifyLoadingViewModel amplifyLoadingViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f38308b = str;
            this.f38309c = amplifyLoadingViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f38308b, this.f38309c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f38307a;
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
                String str = this.f38308b;
                this.f38307a = 1;
                obj = bVar.redeemOffer(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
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
            this.f38309c.loadingMutableLiveData.postValue(Boolean.FALSE);
            if (iAPRedeemCodeResponse != null) {
                this.f38309c.responseMutableLiveData.postValue(iAPRedeemCodeResponse);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCodeSrv_New$1$3", f = "AmplifyLoadingViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {
        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Dh.e<RedeemCodeResponse> {
        public f() {
        }

        @Override // Dh.e
        public final void accept(RedeemCodeResponse redeemCodeResponse) {
            RedeemCodeResponse redeemCodeResponse2 = redeemCodeResponse;
            l.g(redeemCodeResponse2, "redeemCodeResponse");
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
        l.g(application, "application");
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
                boolean z11 = l.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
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
                long jDsid = v.e().a().dsid();
                int length2 = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = l.h(str.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                boolean z11 = l.h(code.charAt(!z10 ? i10 : length), 32) <= 0;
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
                long jDsid = v.e().a().dsid();
                int length2 = code.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = l.h(code.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                map.put("guid", C5335f0.z().a().a());
                map.put("dsPersonId", String.valueOf(jDsid));
                map.put("response-content-type", "application\\/json");
            } catch (JSONException unused) {
            }
            redeemCodeWithBody(map.toString());
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new e(2, null), 2);
        }
    }

    @SuppressLint({"CheckResult"})
    private final void redeemCodeWithBody(String body) {
        v.e().a().isLoggedIn();
        if (body == null || body.length() == 0) {
            return;
        }
        new Mh.a(new p009a7.l(body)).i(p502yh.a.a()).j(new f(), new p009a7.a(this, 0, body));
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
        if (th2 instanceof g) {
            Thread.currentThread().getName();
            Objects.toString(th2);
            g gVar = (g) th2;
            if (gVar.f76212a == 405 && (i10 = amplifyLoadingViewModel.retryRedeem) < 2) {
                amplifyLoadingViewModel.retryRedeem = i10 + 1;
                amplifyLoadingViewModel.redeemCodeWithBody(str);
            } else if (gVar != null) {
                int i11 = amplifyLoadingViewModel.MZFreeProductCodeAlreadyClaimed;
                Integer num3 = gVar.f76213b;
                if (num3 != null && num3.intValue() == i11) {
                    amplifyLoadingViewModel.dismissOnError = true;
                } else if (gVar != null) {
                    int i12 = amplifyLoadingViewModel.MZFreeProductCodeMaximumReached;
                    num2 = gVar.f76213b;
                    if (num2 != null && num2.intValue() == i12) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    } else if (gVar != null) {
                        int i13 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                        num = gVar.f76213b;
                        if (num != null && num.intValue() == i13) {
                            amplifyLoadingViewModel.dismissOnError = true;
                        }
                    }
                } else if (gVar != null) {
                    int i14 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                    num = gVar.f76213b;
                    if (num != null) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    }
                }
            } else if (gVar != null) {
                int i15 = amplifyLoadingViewModel.MZFreeProductCodeMaximumReached;
                num2 = gVar.f76213b;
                if (num2 != null) {
                    amplifyLoadingViewModel.dismissOnError = true;
                } else if (gVar != null) {
                    int i16 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                    num = gVar.f76213b;
                    if (num != null) {
                        amplifyLoadingViewModel.dismissOnError = true;
                    }
                }
            } else if (gVar != null) {
                int i17 = amplifyLoadingViewModel.MZFreeProductCodeNoSuchExplanation;
                num = gVar.f76213b;
                if (num != null) {
                    amplifyLoadingViewModel.dismissOnError = true;
                }
            }
        }
        amplifyLoadingViewModel.flowInterrupted = true;
        amplifyLoadingViewModel._redeemCodeSrvErrorResponseLiveData.postValue(th2);
    }

    public final H<RedeemCodeDetailsResponse> getCodeDetailsResponseLiveData() {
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

    public final H<Boolean> getLoadingLiveData() {
        return this.loadingMutableLiveData;
    }

    public final void getRedeemCodeDetails(String code) {
        if (code == null || code.length() == 0) {
            return;
        }
        v.e().a().isLoggedIn();
        if (!v.e().a().isLoggedIn()) {
            StoreListener.c(new StoreListener.c(null));
            return;
        }
        this.loadingMutableLiveData.postValue(Boolean.TRUE);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new b(code, this, null), 2);
    }

    public final H<Throwable> getRedeemCodeSrvErrorResponseLiveData() {
        return this._redeemCodeSrvErrorResponseLiveData;
    }

    public final H<RedeemCodeResponse> getRedeemCodeSrvResponseLiveData() {
        return this._redeemCodeSrvResponseLiveData;
    }

    public final H<IAPRedeemCodeResponse> getResponseLiveData() {
        return this.responseMutableLiveData;
    }

    public final int getRetryRedeem() {
        return this.retryRedeem;
    }

    public final void postRedeemCodeDetails() {
        String str = this.codeToUse;
        if (str != null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new c(str, this, null), 2);
        }
    }

    public final void redeemCode(String code) {
        l.g(code, "code");
        v.e().a().isLoggedIn();
        if (v.e().a().isLoggedIn()) {
            this.hasNavigatedToGoslo = false;
            this.loadingMutableLiveData.postValue(Boolean.TRUE);
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new d(code, this, null), 2);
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
