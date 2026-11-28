package p347Qb;

import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.model.subscription.SubscriptionStatusCache;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15511N0;
import com.apple.android.music.utils.C15513O0;
import com.apple.android.music.utils.C15597y;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p108F.C1199a;
import p137G7.C1573a;
import p150H.C1787a;
import p178I7.C2314a;
import p178I7.C2315b;
import p282N8.C3938j;
import p284Nb.C3967h;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4315j;
import p324P9.C4589a;
import p324P9.C4594f;
import p324P9.C4597i;
import p484X6.C7680e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p658gc.C18715d;
import p712ja.C19418a1;
import p712ja.C19421b1;
import p753lh.C20390b;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Qb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4777a {

    /* JADX INFO: renamed from: a */
    public static final C4777a f15977a = new C4777a();

    /* JADX INFO: renamed from: b */
    public static final String f15978b = C4777a.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static boolean f15979c;

    /* JADX INFO: renamed from: d */
    public static C4059J0 f15980d;

    /* JADX INFO: renamed from: e */
    public static C4059J0 f15981e;

    /* JADX INFO: renamed from: f */
    public static int f15982f;

    /* JADX INFO: renamed from: g */
    public static long f15983g;

    /* JADX INFO: renamed from: h */
    public static SubscriptionStatus f15984h;

    /* JADX INFO: renamed from: Qb.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15985a;

        static {
            int[] iArr = new int[MusicStatus.values().length];
            try {
                iArr[MusicStatus.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MusicStatus.UNLINKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MusicStatus.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MusicStatus.GLIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15985a = iArr;
        }
    }

    /* JADX INFO: renamed from: Qb.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkIfUserIsCIPEligible$1", m24904f = "SubscriptionCoordinator.kt", m24905l = {751}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f15986a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MarketingItems marketingItems;
            Attributes attributes;
            Map<String, Offer> offers;
            Offer offer;
            MediaApiResponse marketingItemsResults;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f15986a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Pair pair = new Pair("platform", "android");
                    Pair pair2 = new Pair("placement", "musicListenNowUpsell");
                    Pair pair3 = new Pair("serviceType", "music");
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, pair2, pair3, new Pair("appPackage", AppleMusicApplication.C10541a.m15193a().getPackageName()));
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    this.f15986a = 1;
                    obj = mediaApi.mo30577J(linkedHashMapM14325t, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                MediaApiEngagementResponse mediaApiEngagementResponse = (MediaApiEngagementResponse) obj;
                String productCode = null;
                if (mediaApiEngagementResponse == null || (marketingItemsResults = mediaApiEngagementResponse.getMarketingItemsResults()) == null || (data = marketingItemsResults.getData()) == null) {
                    marketingItems = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (MediaEntity mediaEntity : data) {
                        if (mediaEntity instanceof MarketingItems) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    marketingItems = (MarketingItems) C10083v.m14448d0(arrayList);
                }
                if (marketingItems != null && (attributes = marketingItems.getAttributes()) != null && (offers = attributes.getOffers()) != null && (offer = offers.get(OfferKt.LINK_OFFER)) != null) {
                    productCode = offer.getProductCode();
                }
                C4777a c4777a = C4777a.f15977a;
                if (marketingItems != null) {
                    marketingItems.getId();
                }
                C19418a1.m25771l(productCode);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                C4777a c4777a2 = C4777a.f15977a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Qb.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkSubscriptionStatus$2", m24904f = "SubscriptionCoordinator.kt", m24905l = {C13449BR.seekable, C13449BR.stationTitle, C13449BR.titleExistsInImage, C13449BR.widthPercent, 465, 466}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super SubscriptionStatus>, Object> {

        /* JADX INFO: renamed from: a */
        public SubscriptionStatus f15987a;

        /* JADX INFO: renamed from: b */
        public MusicStatus f15988b;

        /* JADX INFO: renamed from: c */
        public MusicReason f15989c;

        /* JADX INFO: renamed from: d */
        public SubscriptionStatusAccount f15990d;

        /* JADX INFO: renamed from: e */
        public int f15991e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f15992f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f15993g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f15994h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, boolean z11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15993g = z10;
            this.f15994h = z11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f15993g, this.f15994h, continuation);
            cVar.f15992f = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super SubscriptionStatus> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0219  */
        /* JADX WARN: Code duplicated, block: B:102:0x021b  */
        /* JADX WARN: Code duplicated, block: B:105:0x0222 A[Catch: all -> 0x0238, TRY_ENTER, TryCatch #0 {all -> 0x0238, blocks: (B:105:0x0222, B:107:0x0232, B:110:0x023b, B:111:0x023e), top: B:205:0x0220 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0232 A[Catch: all -> 0x0238, TryCatch #0 {all -> 0x0238, blocks: (B:105:0x0222, B:107:0x0232, B:110:0x023b, B:111:0x023e), top: B:205:0x0220 }] */
        /* JADX WARN: Code duplicated, block: B:111:0x023e A[Catch: all -> 0x0238, TRY_LEAVE, TryCatch #0 {all -> 0x0238, blocks: (B:105:0x0222, B:107:0x0232, B:110:0x023b, B:111:0x023e), top: B:205:0x0220 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x0245  */
        /* JADX WARN: Code duplicated, block: B:152:0x02f5 A[PHI: r2 r5 r10 r14 r15 r17 r19
          0x02f5: PHI (r2v13 com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount) = 
          (r2v11 com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount)
          (r2v11 com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount)
          (r2v11 com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount)
          (r2v27 com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount)
         binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r5v8 Nj.G) = (r5v5 Nj.G), (r5v5 Nj.G), (r5v5 Nj.G), (r5v9 Nj.G) binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r10v15 com.apple.android.music.model.subscription.MusicReason) = 
          (r10v13 com.apple.android.music.model.subscription.MusicReason)
          (r10v13 com.apple.android.music.model.subscription.MusicReason)
          (r10v13 com.apple.android.music.model.subscription.MusicReason)
          (r10v16 com.apple.android.music.model.subscription.MusicReason)
         binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r14v12 com.apple.android.music.model.subscription.MusicStatus) = 
          (r14v10 com.apple.android.music.model.subscription.MusicStatus)
          (r14v10 com.apple.android.music.model.subscription.MusicStatus)
          (r14v10 com.apple.android.music.model.subscription.MusicStatus)
          (r14v13 com.apple.android.music.model.subscription.MusicStatus)
         binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r15v4 com.apple.android.music.storeapi.model.responses.SubscriptionStatus) = 
          (r15v2 com.apple.android.music.storeapi.model.responses.SubscriptionStatus)
          (r15v2 com.apple.android.music.storeapi.model.responses.SubscriptionStatus)
          (r15v2 com.apple.android.music.storeapi.model.responses.SubscriptionStatus)
          (r15v5 com.apple.android.music.storeapi.model.responses.SubscriptionStatus)
         binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r17v5 long) = (r17v3 long), (r17v3 long), (r17v3 long), (r17v6 long) binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]
          0x02f5: PHI (r19v4 char) = (r8v0 char), (r8v0 char), (r8v0 char), (r19v5 char) binds: [B:113:0x0243, B:115:0x0249, B:120:0x0258, B:151:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:154:0x02fc  */
        /* JADX WARN: Code duplicated, block: B:157:0x0304  */
        /* JADX WARN: Code duplicated, block: B:160:0x0313  */
        /* JADX WARN: Code duplicated, block: B:163:0x031e  */
        /* JADX WARN: Code duplicated, block: B:165:0x0322  */
        /* JADX WARN: Code duplicated, block: B:167:0x0328  */
        /* JADX WARN: Code duplicated, block: B:170:0x0333  */
        /* JADX WARN: Code duplicated, block: B:174:0x0344  */
        /* JADX WARN: Code duplicated, block: B:176:0x0348  */
        /* JADX WARN: Code duplicated, block: B:181:0x0362  */
        /* JADX WARN: Code duplicated, block: B:183:0x0366  */
        /* JADX WARN: Code duplicated, block: B:186:0x0389  */
        /* JADX WARN: Code duplicated, block: B:189:0x038e  */
        /* JADX WARN: Code duplicated, block: B:193:0x03ad  */
        /* JADX WARN: Code duplicated, block: B:198:0x03b5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:201:0x03b8  */
        /* JADX WARN: Code duplicated, block: B:205:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:43:0x0113  */
        /* JADX WARN: Code duplicated, block: B:44:0x0115  */
        /* JADX WARN: Code duplicated, block: B:51:0x0127  */
        /* JADX WARN: Code duplicated, block: B:54:0x0133  */
        /* JADX WARN: Code duplicated, block: B:56:0x0146  */
        /* JADX WARN: Code duplicated, block: B:58:0x014b  */
        /* JADX WARN: Code duplicated, block: B:62:0x0153  */
        /* JADX WARN: Code duplicated, block: B:64:0x0156  */
        /* JADX WARN: Code duplicated, block: B:67:0x015d  */
        /* JADX WARN: Code duplicated, block: B:71:0x0192  */
        /* JADX WARN: Code duplicated, block: B:72:0x0195  */
        /* JADX WARN: Code duplicated, block: B:75:0x019d  */
        /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:80:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:83:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:84:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:91:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:94:0x020b  */
        /* JADX WARN: Code duplicated, block: B:98:0x0212  */
        /* JADX WARN: Code restructure failed: missing block: B:179:0x035f, code lost:
        
            if (p484X6.C7680e.m10212c(r2, null, r31, 3) == r9) goto L195;
         */
        /* JADX WARN: Code restructure failed: missing block: B:194:0x03af, code lost:
        
            if (r0 == r9) goto L195;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j10;
            InterfaceC4052G interfaceC4052G;
            Object subscriptionStatus;
            SubscriptionStatus subscriptionStatus2;
            SubscriptionStatusMusic music;
            MusicStatus musicStatus;
            MusicReason musicReason;
            boolean z10;
            boolean z11;
            SubscriptionStatusAccount account;
            Boolean boolIsInFreeTrial;
            Boolean bool;
            Boolean boolIsNotEligibleForFreeTrial;
            Boolean boolValueOf;
            Boolean boolIsMinor;
            Object objM6551f;
            MusicStatus musicStatus2;
            SubscriptionStatus subscriptionStatus3;
            MusicReason musicReason2;
            boolean z12;
            C2315b c2315b;
            SingleLiveEventObservable<C2315b> singleLiveEventObservable;
            MutableLiveData mutableLiveData;
            boolean z13;
            C4059J0 c4059j0;
            boolean z14;
            C3938j c3938jM6044c;
            String displayName;
            Long studentExpirationDate;
            SubscriptionStatusAccount subscriptionStatusAccount;
            char c10;
            Long l;
            C1199a<String, String> c1199a;
            SubscriptionStatus subscriptionStatus4;
            BagConfig bagConfigM3016b;
            Object objM25682g;
            InterfaceC4052G interfaceC4052G2;
            char c11;
            long jLongValue;
            Long verifiedExpirationDate;
            Long verifiedExpirationDate2;
            Object objM6224f;
            char c12 = 1;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            switch (this.f15991e) {
                case 0:
                    j10 = 0;
                    C8541r.m11034b(obj);
                    interfaceC4052G = (InterfaceC4052G) this.f15992f;
                    C18715d c18715dM24829d = C18715d.m24829d();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    c18715dM24829d.getClass();
                    if (!C18715d.m24831f(contextM15193a)) {
                        return C4777a.m7047a(C4777a.f15977a);
                    }
                    AppleMusicApplication.C10541a.m15193a();
                    boolean zM19496c = C15597y.d.m19496c();
                    if (!C0001b.m7g() && !zM19496c) {
                        SubscriptionStatus defaultDisabledSubscription = SubscriptionStatus.INSTANCE.getDefaultDisabledSubscription();
                        C4777a.f15977a.getClass();
                        C4777a.f15984h = defaultDisabledSubscription;
                        return defaultDisabledSubscription;
                    }
                    SubscriptionStatusCache.SubscriptionStatusSource subscriptionStatusSource = this.f15993g ? SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER : SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE;
                    SubscriptionStatusCache subscriptionStatusCache = SubscriptionStatusCache.INSTANCE;
                    boolean z15 = this.f15994h;
                    this.f15992f = interfaceC4052G;
                    this.f15991e = 1;
                    subscriptionStatus = subscriptionStatusCache.getSubscriptionStatus(subscriptionStatusSource, z15, this);
                    if (subscriptionStatus != enumC18475a) {
                        subscriptionStatus2 = (SubscriptionStatus) subscriptionStatus;
                        if (subscriptionStatus2 == null && C1787a.m3016b() == null) {
                            C4777a c4777a = C4777a.f15977a;
                            z13 = this.f15994h;
                            c4777a.getClass();
                            c4059j0 = C4777a.f15980d;
                            if (c4059j0 != null || !c4059j0.isActive()) {
                                C7858c c7858c = C4087Y.f13770a;
                                C4777a.f15980d = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C4782f(z13, null), 3);
                            }
                        }
                        if (subscriptionStatus2 != null) {
                            music = subscriptionStatus2.getMusic();
                            if (music != null) {
                                return C4777a.m7047a(C4777a.f15977a);
                            }
                            musicStatus = MusicEnumsKt.toMusicStatus(music);
                            musicReason = MusicEnumsKt.toMusicReason(music);
                            MusicSource musicSource = MusicEnumsKt.toMusicSource(music);
                            C4777a c4777a2 = C4777a.f15977a;
                            Objects.toString(musicStatus);
                            Objects.toString(musicReason);
                            C4777a.f15977a.getClass();
                            if (C19418a1.m25768i() != musicStatus) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            EnumC15618e enumC15618e = EnumC15618e.SUBSCRIPTION_STATUS_CHANGED;
                            if (musicStatus != MusicStatus.ENABLED || musicStatus == MusicStatus.UNLINKED) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            C4594f.m6896a(new C4589a(enumC15618e, new C4597i(z11, z10, subscriptionStatus2)));
                            if (z10) {
                                SingleLiveEventObservable<C1573a> singleLiveEventObservable2 = StoreListener.f52551a;
                                MusicStatus musicStatusM25768i = C19418a1.m25768i();
                                c2315b = new C2315b();
                                c2315b.f7454a = musicStatus;
                                c2315b.f7455b = musicStatusM25768i;
                                singleLiveEventObservable = StoreListener.f52558h;
                                if (singleLiveEventObservable != null) {
                                    singleLiveEventObservable.hasActiveObservers();
                                }
                                if (singleLiveEventObservable != null) {
                                    singleLiveEventObservable.postEvent(c2315b);
                                }
                                mutableLiveData = StoreListener.f52559i;
                                if (mutableLiveData == null) {
                                    mutableLiveData = null;
                                }
                                if (mutableLiveData != null) {
                                    mutableLiveData.postValue(c2315b);
                                }
                                if (C2314a.f7451c == null) {
                                    C2314a.f7451c = new C2314a();
                                }
                                C2314a.f7451c.f7452a = true;
                            }
                            account = subscriptionStatus2.getAccount();
                            C19418a1 c19418a1 = C19418a1.f62237a;
                            Boolean boolIsUnlinked = music.isUnlinked();
                            Boolean bool2 = Boolean.TRUE;
                            boolean zM26521c = C19981l.m26521c(boolIsUnlinked, bool2);
                            String subscriptionPartner = music.getSubscriptionPartner();
                            boolean zM26521c2 = C19981l.m26521c(music.isFamilySubscription(), bool2);
                            boolean zM26521c3 = C19981l.m26521c(music.isPurchaser(), bool2);
                            boolIsInFreeTrial = music.isInFreeTrial();
                            if (boolIsInFreeTrial != null) {
                                bool = boolIsInFreeTrial;
                            } else {
                                bool = null;
                            }
                            boolIsNotEligibleForFreeTrial = music.isNotEligibleForFreeTrial();
                            if (boolIsNotEligibleForFreeTrial != null) {
                                if (!boolIsNotEligibleForFreeTrial.booleanValue()) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                boolValueOf = Boolean.valueOf(z12);
                            } else {
                                boolValueOf = null;
                            }
                            SubscriptionStatusFamily family = subscriptionStatus2.getFamily();
                            if (account != null) {
                                boolIsMinor = account.isMinor();
                            } else {
                                boolIsMinor = null;
                            }
                            C19418a1.a aVar = new C19418a1.a(musicStatus, musicReason, musicSource, zM26521c, subscriptionPartner, zM26521c2, zM26521c3, bool, boolValueOf, family, boolIsMinor);
                            this.f15992f = interfaceC4052G;
                            this.f15987a = subscriptionStatus2;
                            this.f15988b = musicStatus;
                            this.f15989c = musicReason;
                            this.f15990d = account;
                            this.f15991e = 2;
                            c19418a1.getClass();
                            objM6551f = C4315j.m6551f(C19418a1.m25769j().f61991a, new C19421b1(aVar, null), this);
                            if (objM6551f != enumC18475a) {
                                objM6551f = Unit.f64582a;
                            }
                            if (objM6551f != enumC18475a) {
                                musicStatus2 = musicStatus;
                                subscriptionStatus3 = subscriptionStatus2;
                                musicReason2 = musicReason;
                                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                                C4777a.f15977a.getClass();
                                mediaPlaybackPreferences.setSubscriptionStatus(C4777a.m7051e(musicStatus2));
                                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                                if (musicStatus2 != MusicStatus.ENABLED || musicStatus2 == MusicStatus.UNLINKED) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                c3938jM6044c = C3938j.m6044c();
                                if (musicReason2 == null) {
                                    displayName = null;
                                } else {
                                    displayName = musicReason2.getDisplayName();
                                }
                                synchronized (c3938jM6044c) {
                                    try {
                                        if (z14) {
                                            c1199a = new C1199a<>(2);
                                            c1199a.put("name", "AppleMusic");
                                            if (displayName != null) {
                                                c1199a.put("subscriptionType", displayName);
                                            }
                                            C3938j.f13446p = c1199a;
                                        } else {
                                            C3938j.f13446p = null;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (account != null || account.getStudentExpirationDate() == null || ((studentExpirationDate = account.getStudentExpirationDate()) != null && studentExpirationDate.longValue() == j10)) {
                                    subscriptionStatus4 = subscriptionStatus3;
                                    bagConfigM3016b = C1787a.m3016b();
                                    if (bagConfigM3016b != null && bagConfigM3016b.getIsExplicitAgeVerificationRequired()) {
                                        if (account != null) {
                                            long ageVerificationExpirationDate = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                            verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                            if (verifiedExpirationDate2 == null && ageVerificationExpirationDate == verifiedExpirationDate2.longValue()) {
                                                c11 = c12;
                                            } else {
                                                c11 = 0;
                                            }
                                        } else {
                                            c11 = 0;
                                        }
                                        if (c11 == 0) {
                                            EnumC15618e enumC15618e2 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                            if (account != null || (verifiedExpirationDate = account.getVerifiedExpirationDate()) == null) {
                                                jLongValue = j10;
                                            } else {
                                                jLongValue = verifiedExpirationDate.longValue();
                                            }
                                            C4594f.m6896a(new C4589a(enumC15618e2, new Long(jLongValue)));
                                        }
                                    }
                                    if (musicStatus2 == MusicStatus.DISABLED) {
                                        if (musicReason2 == MusicReason.INVALID_TOKEN && !C4777a.f15979c) {
                                            C7680e c7680e = C7680e.f26212a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 4;
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    } else {
                                        if (MusicStatus.ENABLED == musicStatus2) {
                                            C19418a1 c19418a2 = C19418a1.f62237a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 5;
                                            c19418a2.getClass();
                                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM25682g = Unit.f64582a;
                                            }
                                            if (objM25682g != enumC18475a) {
                                                interfaceC4052G2 = interfaceC4052G;
                                                C4777a c4777a3 = C4777a.f15977a;
                                                this.f15992f = interfaceC4052G2;
                                                this.f15987a = subscriptionStatus4;
                                                this.f15991e = 6;
                                                c4777a3.getClass();
                                                C7858c c7858c2 = C4087Y.f13770a;
                                                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                                if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM6224f = Unit.f64582a;
                                                }
                                            }
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    }
                                } else {
                                    Long studentExpirationDate2 = account.getStudentExpirationDate();
                                    long jLongValue2 = studentExpirationDate2 != null ? studentExpirationDate2.longValue() : j10;
                                    this.f15992f = interfaceC4052G;
                                    this.f15987a = subscriptionStatus3;
                                    this.f15988b = musicStatus2;
                                    this.f15989c = musicReason2;
                                    this.f15990d = account;
                                    this.f15991e = 3;
                                    C19418a1.f62237a.getClass();
                                    AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
                                    long jLongValue3 = (abstractC4310e == null || (l = (Long) abstractC4310e.mo6534c(C19418a1.f62255s)) == null) ? j10 : l.longValue();
                                    int iM19372a = C15513O0.m19372a(jLongValue2);
                                    if ((jLongValue3 != j10 ? C15513O0.m19372a(jLongValue3) : c12) > 0 && iM19372a < 30) {
                                        int[] iArr = {28, 21, 14, 7, 6, 5, 4, 3, 2, 1, 0};
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= 11) {
                                                c10 = 0;
                                            } else if (iM19372a == iArr[i10]) {
                                                c10 = c12;
                                            } else {
                                                i10++;
                                            }
                                        }
                                        if (c10 != 0) {
                                            C19418a1 c19418a3 = C19418a1.f62237a;
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            c19418a3.getClass();
                                            C19418a1.m25769j().m25683h(C19418a1.f62255s, Long.valueOf(jCurrentTimeMillis));
                                            HashMap map = new HashMap();
                                            map.put("days_pending_reverification", String.valueOf(iM19372a));
                                            C20390b.m26863b().m26867f(new ShowStorePageEvent(map));
                                        }
                                    }
                                    if (Unit.f64582a != enumC18475a) {
                                        subscriptionStatusAccount = account;
                                        account = subscriptionStatusAccount;
                                        subscriptionStatus4 = subscriptionStatus3;
                                        bagConfigM3016b = C1787a.m3016b();
                                        if (bagConfigM3016b != null) {
                                            if (account != null) {
                                                long ageVerificationExpirationDate2 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                                verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                                if (verifiedExpirationDate2 == null) {
                                                    c11 = 0;
                                                } else {
                                                    c11 = c12;
                                                }
                                            } else {
                                                c11 = 0;
                                            }
                                            if (c11 == 0) {
                                                EnumC15618e enumC15618e3 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                                if (account != null) {
                                                    jLongValue = j10;
                                                } else {
                                                    jLongValue = j10;
                                                }
                                                C4594f.m6896a(new C4589a(enumC15618e3, new Long(jLongValue)));
                                            }
                                        }
                                        if (musicStatus2 == MusicStatus.DISABLED) {
                                            if (musicReason2 == MusicReason.INVALID_TOKEN) {
                                                C7680e c7680e2 = C7680e.f26212a;
                                                this.f15992f = interfaceC4052G;
                                                this.f15987a = subscriptionStatus4;
                                                this.f15988b = null;
                                                this.f15989c = null;
                                                this.f15990d = null;
                                                this.f15991e = 4;
                                            }
                                            if (subscriptionStatus4 != null) {
                                                return subscriptionStatus4;
                                            }
                                        } else {
                                            if (MusicStatus.ENABLED == musicStatus2) {
                                                C19418a1 c19418a4 = C19418a1.f62237a;
                                                this.f15992f = interfaceC4052G;
                                                this.f15987a = subscriptionStatus4;
                                                this.f15988b = null;
                                                this.f15989c = null;
                                                this.f15990d = null;
                                                this.f15991e = 5;
                                                c19418a4.getClass();
                                                objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                                if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM25682g = Unit.f64582a;
                                                }
                                                if (objM25682g != enumC18475a) {
                                                    interfaceC4052G2 = interfaceC4052G;
                                                    C4777a c4777a4 = C4777a.f15977a;
                                                    this.f15992f = interfaceC4052G2;
                                                    this.f15987a = subscriptionStatus4;
                                                    this.f15991e = 6;
                                                    c4777a4.getClass();
                                                    C7858c c7858c3 = C4087Y.f13770a;
                                                    objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                                    if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                                        objM6224f = Unit.f64582a;
                                                    }
                                                }
                                            }
                                            if (subscriptionStatus4 != null) {
                                                return subscriptionStatus4;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        return C4777a.m7047a(C4777a.f15977a);
                    }
                    return enumC18475a;
                case 1:
                    j10 = 0;
                    interfaceC4052G = (InterfaceC4052G) this.f15992f;
                    C8541r.m11034b(obj);
                    subscriptionStatus = obj;
                    subscriptionStatus2 = (SubscriptionStatus) subscriptionStatus;
                    if (subscriptionStatus2 == null) {
                        C4777a c4777a5 = C4777a.f15977a;
                        z13 = this.f15994h;
                        c4777a5.getClass();
                        c4059j0 = C4777a.f15980d;
                        if (c4059j0 != null) {
                            C7858c c7858c4 = C4087Y.f13770a;
                            C4777a.f15980d = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C4782f(z13, null), 3);
                        } else {
                            C7858c c7858c5 = C4087Y.f13770a;
                            C4777a.f15980d = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C4782f(z13, null), 3);
                        }
                    }
                    if (subscriptionStatus2 != null) {
                        music = subscriptionStatus2.getMusic();
                        if (music != null) {
                            return C4777a.m7047a(C4777a.f15977a);
                        }
                        musicStatus = MusicEnumsKt.toMusicStatus(music);
                        musicReason = MusicEnumsKt.toMusicReason(music);
                        MusicSource musicSource2 = MusicEnumsKt.toMusicSource(music);
                        C4777a c4777a6 = C4777a.f15977a;
                        Objects.toString(musicStatus);
                        Objects.toString(musicReason);
                        C4777a.f15977a.getClass();
                        if (C19418a1.m25768i() != musicStatus) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        EnumC15618e enumC15618e4 = EnumC15618e.SUBSCRIPTION_STATUS_CHANGED;
                        if (musicStatus != MusicStatus.ENABLED) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        C4594f.m6896a(new C4589a(enumC15618e4, new C4597i(z11, z10, subscriptionStatus2)));
                        if (z10) {
                            SingleLiveEventObservable<C1573a> singleLiveEventObservable3 = StoreListener.f52551a;
                            MusicStatus musicStatusM25768i2 = C19418a1.m25768i();
                            c2315b = new C2315b();
                            c2315b.f7454a = musicStatus;
                            c2315b.f7455b = musicStatusM25768i2;
                            singleLiveEventObservable = StoreListener.f52558h;
                            if (singleLiveEventObservable != null) {
                                singleLiveEventObservable.hasActiveObservers();
                            }
                            if (singleLiveEventObservable != null) {
                                singleLiveEventObservable.postEvent(c2315b);
                            }
                            mutableLiveData = StoreListener.f52559i;
                            if (mutableLiveData == null) {
                                mutableLiveData = null;
                            }
                            if (mutableLiveData != null) {
                                mutableLiveData.postValue(c2315b);
                            }
                            if (C2314a.f7451c == null) {
                                C2314a.f7451c = new C2314a();
                            }
                            C2314a.f7451c.f7452a = true;
                        }
                        account = subscriptionStatus2.getAccount();
                        C19418a1 c19418a5 = C19418a1.f62237a;
                        Boolean boolIsUnlinked2 = music.isUnlinked();
                        Boolean bool3 = Boolean.TRUE;
                        boolean zM26521c4 = C19981l.m26521c(boolIsUnlinked2, bool3);
                        String subscriptionPartner2 = music.getSubscriptionPartner();
                        boolean zM26521c5 = C19981l.m26521c(music.isFamilySubscription(), bool3);
                        boolean zM26521c6 = C19981l.m26521c(music.isPurchaser(), bool3);
                        boolIsInFreeTrial = music.isInFreeTrial();
                        if (boolIsInFreeTrial != null) {
                            bool = boolIsInFreeTrial;
                        } else {
                            bool = null;
                        }
                        boolIsNotEligibleForFreeTrial = music.isNotEligibleForFreeTrial();
                        if (boolIsNotEligibleForFreeTrial != null) {
                            if (!boolIsNotEligibleForFreeTrial.booleanValue()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            boolValueOf = Boolean.valueOf(z12);
                        } else {
                            boolValueOf = null;
                        }
                        SubscriptionStatusFamily family2 = subscriptionStatus2.getFamily();
                        if (account != null) {
                            boolIsMinor = account.isMinor();
                        } else {
                            boolIsMinor = null;
                        }
                        C19418a1.a aVar2 = new C19418a1.a(musicStatus, musicReason, musicSource2, zM26521c4, subscriptionPartner2, zM26521c5, zM26521c6, bool, boolValueOf, family2, boolIsMinor);
                        this.f15992f = interfaceC4052G;
                        this.f15987a = subscriptionStatus2;
                        this.f15988b = musicStatus;
                        this.f15989c = musicReason;
                        this.f15990d = account;
                        this.f15991e = 2;
                        c19418a5.getClass();
                        objM6551f = C4315j.m6551f(C19418a1.m25769j().f61991a, new C19421b1(aVar2, null), this);
                        if (objM6551f != enumC18475a) {
                            objM6551f = Unit.f64582a;
                        }
                        if (objM6551f != enumC18475a) {
                            musicStatus2 = musicStatus;
                            subscriptionStatus3 = subscriptionStatus2;
                            musicReason2 = musicReason;
                            MediaPlaybackPreferences mediaPlaybackPreferences2 = MediaPlaybackPreferences.getInstance();
                            C4777a.f15977a.getClass();
                            mediaPlaybackPreferences2.setSubscriptionStatus(C4777a.m7051e(musicStatus2));
                            EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                            if (musicStatus2 != MusicStatus.ENABLED) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            c3938jM6044c = C3938j.m6044c();
                            if (musicReason2 == null) {
                                displayName = null;
                            } else {
                                displayName = musicReason2.getDisplayName();
                            }
                            synchronized (c3938jM6044c) {
                                if (z14) {
                                    c1199a = new C1199a<>(2);
                                    c1199a.put("name", "AppleMusic");
                                    if (displayName != null) {
                                        c1199a.put("subscriptionType", displayName);
                                    }
                                    C3938j.f13446p = c1199a;
                                } else {
                                    C3938j.f13446p = null;
                                }
                                if (account != null) {
                                    subscriptionStatus4 = subscriptionStatus3;
                                    bagConfigM3016b = C1787a.m3016b();
                                    if (bagConfigM3016b != null) {
                                        if (account != null) {
                                            long ageVerificationExpirationDate3 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                            verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                            if (verifiedExpirationDate2 == null) {
                                                c11 = 0;
                                            } else {
                                                c11 = c12;
                                            }
                                        } else {
                                            c11 = 0;
                                        }
                                        if (c11 == 0) {
                                            EnumC15618e enumC15618e5 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                            if (account != null) {
                                                jLongValue = j10;
                                            } else {
                                                jLongValue = j10;
                                            }
                                            C4594f.m6896a(new C4589a(enumC15618e5, new Long(jLongValue)));
                                        }
                                    }
                                    if (musicStatus2 == MusicStatus.DISABLED) {
                                        if (musicReason2 == MusicReason.INVALID_TOKEN) {
                                            C7680e c7680e3 = C7680e.f26212a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 4;
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    } else {
                                        if (MusicStatus.ENABLED == musicStatus2) {
                                            C19418a1 c19418a6 = C19418a1.f62237a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 5;
                                            c19418a6.getClass();
                                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM25682g = Unit.f64582a;
                                            }
                                            if (objM25682g != enumC18475a) {
                                                interfaceC4052G2 = interfaceC4052G;
                                                C4777a c4777a7 = C4777a.f15977a;
                                                this.f15992f = interfaceC4052G2;
                                                this.f15987a = subscriptionStatus4;
                                                this.f15991e = 6;
                                                c4777a7.getClass();
                                                C7858c c7858c6 = C4087Y.f13770a;
                                                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                                if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM6224f = Unit.f64582a;
                                                }
                                            }
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    }
                                } else {
                                    subscriptionStatus4 = subscriptionStatus3;
                                    bagConfigM3016b = C1787a.m3016b();
                                    if (bagConfigM3016b != null) {
                                        if (account != null) {
                                            long ageVerificationExpirationDate4 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                            verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                            if (verifiedExpirationDate2 == null) {
                                                c11 = 0;
                                            } else {
                                                c11 = c12;
                                            }
                                        } else {
                                            c11 = 0;
                                        }
                                        if (c11 == 0) {
                                            EnumC15618e enumC15618e6 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                            if (account != null) {
                                                jLongValue = j10;
                                            } else {
                                                jLongValue = j10;
                                            }
                                            C4594f.m6896a(new C4589a(enumC15618e6, new Long(jLongValue)));
                                        }
                                    }
                                    if (musicStatus2 == MusicStatus.DISABLED) {
                                        if (musicReason2 == MusicReason.INVALID_TOKEN) {
                                            C7680e c7680e4 = C7680e.f26212a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 4;
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    } else {
                                        if (MusicStatus.ENABLED == musicStatus2) {
                                            C19418a1 c19418a7 = C19418a1.f62237a;
                                            this.f15992f = interfaceC4052G;
                                            this.f15987a = subscriptionStatus4;
                                            this.f15988b = null;
                                            this.f15989c = null;
                                            this.f15990d = null;
                                            this.f15991e = 5;
                                            c19418a7.getClass();
                                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM25682g = Unit.f64582a;
                                            }
                                            if (objM25682g != enumC18475a) {
                                                interfaceC4052G2 = interfaceC4052G;
                                                C4777a c4777a8 = C4777a.f15977a;
                                                this.f15992f = interfaceC4052G2;
                                                this.f15987a = subscriptionStatus4;
                                                this.f15991e = 6;
                                                c4777a8.getClass();
                                                C7858c c7858c7 = C4087Y.f13770a;
                                                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                                if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM6224f = Unit.f64582a;
                                                }
                                            }
                                        }
                                        if (subscriptionStatus4 != null) {
                                            return subscriptionStatus4;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                        return enumC18475a;
                    }
                    return C4777a.m7047a(C4777a.f15977a);
                case 2:
                    SubscriptionStatusAccount subscriptionStatusAccount2 = this.f15990d;
                    musicReason2 = this.f15989c;
                    musicStatus2 = this.f15988b;
                    subscriptionStatus3 = this.f15987a;
                    j10 = 0;
                    InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f15992f;
                    C8541r.m11034b(obj);
                    account = subscriptionStatusAccount2;
                    interfaceC4052G = interfaceC4052G3;
                    MediaPlaybackPreferences mediaPlaybackPreferences3 = MediaPlaybackPreferences.getInstance();
                    C4777a.f15977a.getClass();
                    mediaPlaybackPreferences3.setSubscriptionStatus(C4777a.m7051e(musicStatus2));
                    EnumC13331b enumC13331b3 = EnumC13331b.INSTANCE;
                    if (musicStatus2 != MusicStatus.ENABLED) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    c3938jM6044c = C3938j.m6044c();
                    if (musicReason2 == null) {
                        displayName = null;
                    } else {
                        displayName = musicReason2.getDisplayName();
                    }
                    synchronized (c3938jM6044c) {
                        if (z14) {
                            c1199a = new C1199a<>(2);
                            c1199a.put("name", "AppleMusic");
                            if (displayName != null) {
                                c1199a.put("subscriptionType", displayName);
                            }
                            C3938j.f13446p = c1199a;
                        } else {
                            C3938j.f13446p = null;
                        }
                        if (account != null) {
                            subscriptionStatus4 = subscriptionStatus3;
                            bagConfigM3016b = C1787a.m3016b();
                            if (bagConfigM3016b != null) {
                                if (account != null) {
                                    long ageVerificationExpirationDate5 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                    verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                    if (verifiedExpirationDate2 == null) {
                                        c11 = 0;
                                    } else {
                                        c11 = c12;
                                    }
                                } else {
                                    c11 = 0;
                                }
                                if (c11 == 0) {
                                    EnumC15618e enumC15618e7 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                    if (account != null) {
                                        jLongValue = j10;
                                    } else {
                                        jLongValue = j10;
                                    }
                                    C4594f.m6896a(new C4589a(enumC15618e7, new Long(jLongValue)));
                                }
                            }
                            if (musicStatus2 == MusicStatus.DISABLED) {
                                if (musicReason2 == MusicReason.INVALID_TOKEN) {
                                    C7680e c7680e5 = C7680e.f26212a;
                                    this.f15992f = interfaceC4052G;
                                    this.f15987a = subscriptionStatus4;
                                    this.f15988b = null;
                                    this.f15989c = null;
                                    this.f15990d = null;
                                    this.f15991e = 4;
                                }
                                if (subscriptionStatus4 != null) {
                                    return subscriptionStatus4;
                                }
                            } else {
                                if (MusicStatus.ENABLED == musicStatus2) {
                                    C19418a1 c19418a8 = C19418a1.f62237a;
                                    this.f15992f = interfaceC4052G;
                                    this.f15987a = subscriptionStatus4;
                                    this.f15988b = null;
                                    this.f15989c = null;
                                    this.f15990d = null;
                                    this.f15991e = 5;
                                    c19418a8.getClass();
                                    objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                    if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM25682g = Unit.f64582a;
                                    }
                                    if (objM25682g != enumC18475a) {
                                        interfaceC4052G2 = interfaceC4052G;
                                        C4777a c4777a9 = C4777a.f15977a;
                                        this.f15992f = interfaceC4052G2;
                                        this.f15987a = subscriptionStatus4;
                                        this.f15991e = 6;
                                        c4777a9.getClass();
                                        C7858c c7858c8 = C4087Y.f13770a;
                                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                        if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM6224f = Unit.f64582a;
                                        }
                                        break;
                                    }
                                    return enumC18475a;
                                }
                                if (subscriptionStatus4 != null) {
                                    return subscriptionStatus4;
                                }
                            }
                        } else {
                            subscriptionStatus4 = subscriptionStatus3;
                            bagConfigM3016b = C1787a.m3016b();
                            if (bagConfigM3016b != null) {
                                if (account != null) {
                                    long ageVerificationExpirationDate6 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                                    verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                                    if (verifiedExpirationDate2 == null) {
                                        c11 = 0;
                                    } else {
                                        c11 = c12;
                                    }
                                } else {
                                    c11 = 0;
                                }
                                if (c11 == 0) {
                                    EnumC15618e enumC15618e8 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                                    if (account != null) {
                                        jLongValue = j10;
                                    } else {
                                        jLongValue = j10;
                                    }
                                    C4594f.m6896a(new C4589a(enumC15618e8, new Long(jLongValue)));
                                }
                            }
                            if (musicStatus2 == MusicStatus.DISABLED) {
                                if (musicReason2 == MusicReason.INVALID_TOKEN) {
                                    C7680e c7680e6 = C7680e.f26212a;
                                    this.f15992f = interfaceC4052G;
                                    this.f15987a = subscriptionStatus4;
                                    this.f15988b = null;
                                    this.f15989c = null;
                                    this.f15990d = null;
                                    this.f15991e = 4;
                                }
                                if (subscriptionStatus4 != null) {
                                    return subscriptionStatus4;
                                }
                            } else {
                                if (MusicStatus.ENABLED == musicStatus2) {
                                    C19418a1 c19418a9 = C19418a1.f62237a;
                                    this.f15992f = interfaceC4052G;
                                    this.f15987a = subscriptionStatus4;
                                    this.f15988b = null;
                                    this.f15989c = null;
                                    this.f15990d = null;
                                    this.f15991e = 5;
                                    c19418a9.getClass();
                                    objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                                    if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM25682g = Unit.f64582a;
                                    }
                                    if (objM25682g != enumC18475a) {
                                        interfaceC4052G2 = interfaceC4052G;
                                        C4777a c4777a10 = C4777a.f15977a;
                                        this.f15992f = interfaceC4052G2;
                                        this.f15987a = subscriptionStatus4;
                                        this.f15991e = 6;
                                        c4777a10.getClass();
                                        C7858c c7858c9 = C4087Y.f13770a;
                                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                        if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM6224f = Unit.f64582a;
                                        }
                                        break;
                                    }
                                    return enumC18475a;
                                }
                                if (subscriptionStatus4 != null) {
                                    return subscriptionStatus4;
                                }
                            }
                        }
                        return C4777a.m7047a(C4777a.f15977a);
                    }
                case 3:
                    subscriptionStatusAccount = this.f15990d;
                    musicReason2 = this.f15989c;
                    musicStatus2 = this.f15988b;
                    subscriptionStatus3 = this.f15987a;
                    interfaceC4052G = (InterfaceC4052G) this.f15992f;
                    C8541r.m11034b(obj);
                    c12 = 1;
                    j10 = 0;
                    account = subscriptionStatusAccount;
                    subscriptionStatus4 = subscriptionStatus3;
                    bagConfigM3016b = C1787a.m3016b();
                    if (bagConfigM3016b != null) {
                        if (account != null) {
                            long ageVerificationExpirationDate7 = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
                            verifiedExpirationDate2 = account.getVerifiedExpirationDate();
                            if (verifiedExpirationDate2 == null) {
                                c11 = 0;
                            } else {
                                c11 = c12;
                            }
                        } else {
                            c11 = 0;
                        }
                        if (c11 == 0) {
                            EnumC15618e enumC15618e9 = EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE;
                            if (account != null) {
                                jLongValue = j10;
                            } else {
                                jLongValue = j10;
                            }
                            C4594f.m6896a(new C4589a(enumC15618e9, new Long(jLongValue)));
                        }
                    }
                    if (musicStatus2 == MusicStatus.DISABLED) {
                        if (musicReason2 == MusicReason.INVALID_TOKEN) {
                            C7680e c7680e7 = C7680e.f26212a;
                            this.f15992f = interfaceC4052G;
                            this.f15987a = subscriptionStatus4;
                            this.f15988b = null;
                            this.f15989c = null;
                            this.f15990d = null;
                            this.f15991e = 4;
                        }
                        if (subscriptionStatus4 != null) {
                            return subscriptionStatus4;
                        }
                        break;
                    } else {
                        if (MusicStatus.ENABLED == musicStatus2) {
                            C19418a1 c19418a10 = C19418a1.f62237a;
                            this.f15992f = interfaceC4052G;
                            this.f15987a = subscriptionStatus4;
                            this.f15988b = null;
                            this.f15989c = null;
                            this.f15990d = null;
                            this.f15991e = 5;
                            c19418a10.getClass();
                            objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.FALSE, this);
                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM25682g = Unit.f64582a;
                            }
                            if (objM25682g != enumC18475a) {
                                interfaceC4052G2 = interfaceC4052G;
                                C4777a c4777a11 = C4777a.f15977a;
                                this.f15992f = interfaceC4052G2;
                                this.f15987a = subscriptionStatus4;
                                this.f15991e = 6;
                                c4777a11.getClass();
                                C7858c c7858c10 = C4087Y.f13770a;
                                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                                if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM6224f = Unit.f64582a;
                                }
                                break;
                            }
                            return enumC18475a;
                        }
                        if (subscriptionStatus4 != null) {
                            return subscriptionStatus4;
                        }
                    }
                    return C4777a.m7047a(C4777a.f15977a);
                case 4:
                case 6:
                    subscriptionStatus4 = this.f15987a;
                    C8541r.m11034b(obj);
                    if (subscriptionStatus4 != null) {
                        return subscriptionStatus4;
                    }
                    return C4777a.m7047a(C4777a.f15977a);
                case 5:
                    subscriptionStatus4 = this.f15987a;
                    interfaceC4052G2 = (InterfaceC4052G) this.f15992f;
                    C8541r.m11034b(obj);
                    C4777a c4777a12 = C4777a.f15977a;
                    this.f15992f = interfaceC4052G2;
                    this.f15987a = subscriptionStatus4;
                    this.f15991e = 6;
                    c4777a12.getClass();
                    C7858c c7858c11 = C4087Y.f13770a;
                    objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4781e(2, null), this);
                    if (objM6224f != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM6224f = Unit.f64582a;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: Qb.a$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOffers$2", m24904f = "SubscriptionCoordinator.kt", m24905l = {690, 703, 704}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super SubscriptionOffers>, Object> {

        /* JADX INFO: renamed from: a */
        public SubscriptionOffers f15995a;

        /* JADX INFO: renamed from: b */
        public int f15996b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f15997c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15997c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f15997c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super SubscriptionOffers> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x009a  */
        /* JADX WARN: Code duplicated, block: B:37:0x009f A[RETURN] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM6057a;
            SubscriptionOffers subscriptionOffers;
            Object objM25682g;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f15996b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4777a c4777a = C4777a.f15977a;
                    C19418a1.f62237a.getClass();
                    String strM25766g = C19418a1.m25766g();
                    if (!this.f15997c && strM25766g.length() > 0) {
                        return C15511N0.m19371a(strM25766g);
                    }
                    C0767v.m1394e();
                    this.f15996b = 1;
                    objM6057a = C3967h.m6057a(this);
                    if (objM6057a == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                    objM6057a = obj;
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        SubscriptionOffers subscriptionOffers2 = this.f15995a;
                        C8541r.m11034b(obj);
                        return subscriptionOffers2;
                    }
                    subscriptionOffers = this.f15995a;
                    C8541r.m11034b(obj);
                }
                C19418a1 c19418a1 = C19418a1.f62237a;
                boolean zIsEligibleForFreeTrial = subscriptionOffers.isEligibleForFreeTrial();
                this.f15995a = subscriptionOffers;
                this.f15996b = 3;
                c19418a1.getClass();
                objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.valueOf(zIsEligibleForFreeTrial), this);
                if (objM25682g != enumC18475a) {
                    objM25682g = Unit.f64582a;
                }
                if (objM25682g != enumC18475a) {
                    return enumC18475a;
                }
                return subscriptionOffers;
                Response response = (Response) objM6057a;
                SubscriptionOffers subscriptionoffers = SubscriptionOffers.INSTANCE.toSubscriptionoffers(response);
                String strBodyAsString = response.bodyAsString();
                C19418a1 c19418a2 = C19418a1.f62237a;
                this.f15995a = subscriptionoffers;
                this.f15996b = 2;
                c19418a2.getClass();
                Object objM25682g2 = C19418a1.m25769j().m25682g(C19418a1.f62261y, strBodyAsString, this);
                if (objM25682g2 != enumC18475a) {
                    objM25682g2 = Unit.f64582a;
                }
                if (objM25682g2 != enumC18475a) {
                    subscriptionOffers = subscriptionoffers;
                    C19418a1 c19418a3 = C19418a1.f62237a;
                    boolean zIsEligibleForFreeTrial2 = subscriptionOffers.isEligibleForFreeTrial();
                    this.f15995a = subscriptionOffers;
                    this.f15996b = 3;
                    c19418a3.getClass();
                    objM25682g = C19418a1.m25769j().m25682g(C19418a1.f62257u, Boolean.valueOf(zIsEligibleForFreeTrial2), this);
                    if (objM25682g != enumC18475a) {
                        objM25682g = Unit.f64582a;
                    }
                    if (objM25682g != enumC18475a) {
                        return subscriptionOffers;
                    }
                }
                return enumC18475a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                C4777a c4777a2 = C4777a.f15977a;
                return new SubscriptionOffers(null, null, null, null, null, null, null, null, false, null, null, null, false, 8191, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final SubscriptionStatus m7047a(C4777a c4777a) {
        c4777a.getClass();
        String displayName = C19418a1.m25767h().getDisplayName();
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        Boolean bool6 = null;
        Boolean bool7 = null;
        String str = null;
        String str2 = null;
        Boolean bool8 = null;
        String str3 = null;
        boolean z10 = false;
        return new SubscriptionStatus(new SubscriptionStatusMusic(C19418a1.m25768i().name(), displayName, bool, bool2, bool3, bool4, bool5, bool6, bool7, str, str2, bool8, str3, z10, 16380, null), 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 124, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public static void m7048b() {
        if (!C0001b.m7g() || m7056j()) {
            return;
        }
        C4059J0 c4059j0 = f15981e;
        if (c4059j0 == null || !c4059j0.isActive()) {
            C7858c c7858c = C4087Y.f13770a;
            f15981e = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new b(2, null), 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m7049c(boolean z10, boolean z11, Continuation continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new c(z10, z11, null), continuation);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m7050d(C4777a c4777a, boolean z10, Continuation continuation, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c4777a.getClass();
        return m7049c(z10, false, continuation);
    }

    /* JADX INFO: renamed from: e */
    public static int m7051e(MusicStatus musicStatus) {
        if (musicStatus == null) {
            return 0;
        }
        int i10 = a.f15985a[musicStatus.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return 0;
                }
                throw new C8537n();
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: f */
    public static String m7052f(String str) {
        Offer offer;
        if (!C19418a1.m25763d()) {
            return "";
        }
        C19418a1.f62237a.getClass();
        String strM25766g = C19418a1.m25766g();
        if (strM25766g.length() <= 0) {
            return "";
        }
        SubscriptionOffers subscriptionOffersM19371a = C15511N0.m19371a(strM25766g);
        if (subscriptionOffersM19371a.getOffers().isEmpty() || (offer = subscriptionOffersM19371a.getOffers().get(0)) == null) {
            return "";
        }
        C15500I0 c15500i0 = C15500I0.f52516a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        HashMap map = new HashMap();
        c15500i0.getClass();
        String strM19345j = C15500I0.m19345j(contextM15193a, str, offer, map);
        return strM19345j == null ? "" : strM19345j;
    }

    /* JADX INFO: renamed from: g */
    public static Object m7053g(boolean z10, Continuation continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new d(z10, null), continuation);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m7054h() {
        return C19418a1.m25768i() == MusicStatus.ENABLED;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m7055i() {
        MusicSource musicSource;
        String str;
        Object objM11033a;
        if (C19418a1.m25767h() != MusicReason.CARRIER) {
            C19418a1.f62237a.getClass();
            AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
            if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(C19418a1.f62230C)) == null) {
                musicSource = MusicSource.APPLE;
            } else {
                try {
                    objM11033a = MusicSource.valueOf(str);
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                Object obj = MusicSource.APPLE;
                if (objM11033a instanceof C8540q.a) {
                    objM11033a = obj;
                }
                musicSource = (MusicSource) objM11033a;
            }
            if (musicSource != MusicSource.CARRIER) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m7056j() {
        MusicStatus musicStatusM25768i = C19418a1.m25768i();
        return musicStatusM25768i == MusicStatus.ENABLED || musicStatusM25768i == MusicStatus.UNLINKED;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m7057k() {
        return C19418a1.m25768i() == MusicStatus.UNLINKED;
    }

    /* JADX INFO: renamed from: l */
    public static Object m7058l(String str, AbstractC18775c abstractC18775c) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C4780d(str, null), abstractC18775c);
    }
}
