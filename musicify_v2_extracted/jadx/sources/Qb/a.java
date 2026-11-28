package Qb;

import Nb.h;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import Nj.Y;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.N0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.q;
import p020ai.r;
import p042bi.H;
import p042bi.v;
import p150gi.i;
import p202ja.a1;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15781a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15782b = a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static J0 f15784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static J0 f15785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f15786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f15787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static SubscriptionStatus f15788h;

    /* JADX INFO: renamed from: Qb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0169a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15789a;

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
            f15789a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkIfUserIsCIPEligible$1", f = "SubscriptionCoordinator.kt", l = {751}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15790a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MarketingItems marketingItems;
            Attributes attributes;
            Map<String, Offer> offers;
            Offer offer;
            MediaApiResponse marketingItemsResults;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f15790a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Pair pair = new Pair("platform", "android");
                    Pair pair2 = new Pair("placement", "musicListenNowUpsell");
                    Pair pair3 = new Pair("serviceType", "music");
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    LinkedHashMap linkedHashMapT = H.t(pair, pair2, pair3, new Pair("appPackage", AppleMusicApplication.a.a().getPackageName()));
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    this.f15790a = 1;
                    obj = mediaApi.J(linkedHashMapT, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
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
                    marketingItems = (MarketingItems) v.d0(arrayList);
                }
                if (marketingItems != null && (attributes = marketingItems.getAttributes()) != null && (offers = attributes.getOffers()) != null && (offer = offers.get(OfferKt.LINK_OFFER)) != null) {
                    productCode = offer.getProductCode();
                }
                a aVar2 = a.f15781a;
                if (marketingItems != null) {
                    marketingItems.getId();
                }
                a1.l(productCode);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                a aVar3 = a.f15781a;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkSubscriptionStatus$2", f = "SubscriptionCoordinator.kt", l = {BR.seekable, BR.stationTitle, BR.titleExistsInImage, BR.widthPercent, 465, 466}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super SubscriptionStatus>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SubscriptionStatus f15791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MusicStatus f15792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MusicReason f15793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SubscriptionStatusAccount f15794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f15796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f15797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f15798h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, boolean z11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15797g = z10;
            this.f15798h = z11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f15797g, this.f15798h, continuation);
            cVar.f15796f = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super SubscriptionStatus> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        
            if (X6.e.c(r2, null, r31, 3) == r9) goto L195;
         */
        /* JADX WARN: Code restructure failed: missing block: B:194:0x03af, code lost:
        
            if (r0 == r9) goto L195;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1010
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Qb.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOffers$2", f = "SubscriptionCoordinator.kt", l = {690, 703, 704}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super SubscriptionOffers>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SubscriptionOffers f15799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f15801c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15801c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f15801c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super SubscriptionOffers> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x009a  */
        /* JADX WARN: Code duplicated, block: B:37:0x009f A[RETURN] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            SubscriptionOffers subscriptionOffers;
            Object objG;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f15800b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    a aVar2 = a.f15781a;
                    a1.f60659a.getClass();
                    String strG = a1.g();
                    if (!this.f15801c && strG.length() > 0) {
                        return N0.a(strG);
                    }
                    D1.v.e();
                    this.f15800b = 1;
                    objA = h.a(this);
                    if (objA == aVar) {
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    r.b(obj);
                    objA = obj;
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        SubscriptionOffers subscriptionOffers2 = this.f15799a;
                        r.b(obj);
                        return subscriptionOffers2;
                    }
                    subscriptionOffers = this.f15799a;
                    r.b(obj);
                }
                a1 a1Var = a1.f60659a;
                boolean zIsEligibleForFreeTrial = subscriptionOffers.isEligibleForFreeTrial();
                this.f15799a = subscriptionOffers;
                this.f15800b = 3;
                a1Var.getClass();
                objG = a1.j().g(a1.f60678u, Boolean.valueOf(zIsEligibleForFreeTrial), this);
                if (objG != aVar) {
                    objG = Unit.f62964a;
                }
                if (objG != aVar) {
                    return aVar;
                }
                return subscriptionOffers;
                Response response = (Response) objA;
                SubscriptionOffers subscriptionoffers = SubscriptionOffers.INSTANCE.toSubscriptionoffers(response);
                String strBodyAsString = response.bodyAsString();
                a1 a1Var2 = a1.f60659a;
                this.f15799a = subscriptionoffers;
                this.f15800b = 2;
                a1Var2.getClass();
                Object objG2 = a1.j().g(a1.f60681y, strBodyAsString, this);
                if (objG2 != aVar) {
                    objG2 = Unit.f62964a;
                }
                if (objG2 != aVar) {
                    subscriptionOffers = subscriptionoffers;
                    a1 a1Var3 = a1.f60659a;
                    boolean zIsEligibleForFreeTrial2 = subscriptionOffers.isEligibleForFreeTrial();
                    this.f15799a = subscriptionOffers;
                    this.f15800b = 3;
                    a1Var3.getClass();
                    objG = a1.j().g(a1.f60678u, Boolean.valueOf(zIsEligibleForFreeTrial2), this);
                    if (objG != aVar) {
                        objG = Unit.f62964a;
                    }
                    if (objG != aVar) {
                        return subscriptionOffers;
                    }
                }
                return aVar;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                a aVar3 = a.f15781a;
                return new SubscriptionOffers(null, null, null, null, null, null, null, null, false, null, null, null, false, 8191, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SubscriptionStatus a(a aVar) {
        aVar.getClass();
        String displayName = a1.h().getDisplayName();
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
        return new SubscriptionStatus(new SubscriptionStatusMusic(a1.i().name(), displayName, bool, bool2, bool3, bool4, bool5, bool6, bool7, str, str2, bool8, str3, z10, 16380, null), 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 124, 0 == true ? 1 : 0);
    }

    public static void b() {
        if (!A.b.g() || j()) {
            return;
        }
        J0 j10 = f15785e;
        if (j10 == null || !j10.isActive()) {
            Xj.c cVar = Y.f13596a;
            f15785e = C1699g.c(Nj.H.a(Xj.b.f26480b), null, null, new b(2, null), 3);
        }
    }

    public static Object c(boolean z10, boolean z11, Continuation continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new c(z10, z11, null), continuation);
    }

    public static /* synthetic */ Object d(a aVar, boolean z10, Continuation continuation, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        aVar.getClass();
        return c(z10, false, continuation);
    }

    public static int e(MusicStatus musicStatus) {
        if (musicStatus == null) {
            return 0;
        }
        int i10 = C0169a.f15789a[musicStatus.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return 0;
                }
                throw new n();
            }
        }
        return i11;
    }

    public static String f(String str) {
        Offer offer;
        if (!a1.d()) {
            return "";
        }
        a1.f60659a.getClass();
        String strG = a1.g();
        if (strG.length() <= 0) {
            return "";
        }
        SubscriptionOffers subscriptionOffersA = N0.a(strG);
        if (subscriptionOffersA.getOffers().isEmpty() || (offer = subscriptionOffersA.getOffers().get(0)) == null) {
            return "";
        }
        I0 i10 = I0.f51136a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        HashMap map = new HashMap();
        i10.getClass();
        String strJ = I0.j(contextA, str, offer, map);
        return strJ == null ? "" : strJ;
    }

    public static Object g(boolean z10, Continuation continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new d(z10, null), continuation);
    }

    public static boolean h() {
        return a1.i() == MusicStatus.ENABLED;
    }

    public static boolean i() {
        MusicSource musicSource;
        String str;
        Object objA;
        if (a1.h() != MusicReason.CARRIER) {
            a1.f60659a.getClass();
            O2.e eVar = (O2.e) a1.f60657H.getValue();
            if (eVar == null || (str = (String) eVar.c(a1.f60652C)) == null) {
                musicSource = MusicSource.APPLE;
            } else {
                try {
                    objA = MusicSource.valueOf(str);
                } catch (Throwable th2) {
                    objA = r.a(th2);
                }
                Object obj = MusicSource.APPLE;
                if (objA instanceof q.a) {
                    objA = obj;
                }
                musicSource = (MusicSource) objA;
            }
            if (musicSource != MusicSource.CARRIER) {
                return false;
            }
        }
        return true;
    }

    public static boolean j() {
        MusicStatus musicStatusI = a1.i();
        return musicStatusI == MusicStatus.ENABLED || musicStatusI == MusicStatus.UNLINKED;
    }

    public static boolean k() {
        return a1.i() == MusicStatus.UNLINKED;
    }

    public static Object l(String str, p150gi.c cVar) {
        Xj.c cVar2 = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new Qb.d(str, null), cVar);
    }
}
