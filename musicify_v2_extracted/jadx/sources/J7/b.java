package J7;

import D1.v;
import Gj.A;
import Gj.C1150b;
import H1.n;
import J3.F;
import N5.b0;
import android.content.Context;
import android.net.Uri;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.billing.network.PriceInfo;
import com.apple.android.music.commerce.model.CommerceBaseResponse;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.DeviceOffersResponse;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.commerce.model.RedeemCodeSrvResponse;
import com.apple.android.music.commerce.model.SecurityTypeResponse;
import com.apple.android.music.commerce.model.TpTokenResponse;
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p020ai.r;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements CommerceApi, G7.b.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f9238d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9240b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.isAvailable}, m = "changeSku")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CommerceBaseResponse.Companion f9241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9242b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9244d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9242b = obj;
            this.f9244d |= Integer.MIN_VALUE;
            return b.this.changeSku(null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {99}, m = "getOffers")
    public static final class C0077b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CommerceOffersResponse.Companion f9245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9246b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9248d;

        public C0077b(Continuation<? super C0077b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9246b = obj;
            this.f9248d |= Integer.MIN_VALUE;
            return b.this.getOffers(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.section}, m = "getRedeemCodeDetails")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RedeemCodeDetailsResponse.Companion f9249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9250b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9252d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9250b = obj;
            this.f9252d |= Integer.MIN_VALUE;
            return b.this.getRedeemCodeDetails(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {323}, m = "getTpToken")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TpTokenResponse.Companion f9253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9254b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9256d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9254b = obj;
            this.f9256d |= Integer.MIN_VALUE;
            return b.this.getTpToken(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.networkBadgeVisible}, m = "isUserRestrictedAccount")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SecurityTypeResponse.Companion f9257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9258b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9260d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9258b = obj;
            this.f9260d |= Integer.MIN_VALUE;
            return b.this.isUserRestrictedAccount(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.showProviderVisibility}, m = "redeemCodeSrv")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RedeemCodeSrvResponse.Companion f9261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9262b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9264d;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9262b = obj;
            this.f9264d |= Integer.MIN_VALUE;
            return b.this.redeemCodeSrv(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {347}, m = "redeemOffer")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public IAPRedeemCodeResponse.Companion f9265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9266b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9268d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9266b = obj;
            this.f9268d |= Integer.MIN_VALUE;
            return b.this.redeemOffer(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {134}, m = "registerDeviceForOffers")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DeviceOffersResponse.Companion f9269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9270b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9272d;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9270b = obj;
            this.f9272d |= Integer.MIN_VALUE;
            return b.this.registerDeviceForOffers(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.sourceData}, m = "shouldRetryApiCall")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f9273a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9275c;

        public i(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9273a = obj;
            this.f9275c |= Integer.MIN_VALUE;
            return b.this.shouldRetryApiCall(0, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.hideTitle}, m = "updateToken")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UpdateTokenResponse.Companion f9276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9277b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9279d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9277b = obj;
            this.f9279d |= Integer.MIN_VALUE;
            return b.this.updateToken(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.isLyricRtl}, m = "updateUnidaysStatus")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UpdateUnidaysStatusResponse.Companion f9280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9281b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9283d;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9281b = obj;
            this.f9283d |= Integer.MIN_VALUE;
            return b.this.updateUnidaysStatus(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {BR.marginTop}, m = "verifyEligibility")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CommerceBaseResponse.Companion f9284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9285b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9287d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f9285b = obj;
            this.f9287d |= Integer.MIN_VALUE;
            return b.this.verifyEligibility(null, 0, null, null, null, null, this);
        }
    }

    public b(Context context) {
        this.f9239a = context;
    }

    public static long b() {
        return F.b();
    }

    public final HashMap a() {
        String strK;
        HashMap map = new HashMap();
        map.put(AppleHeaderName.XDsid, String.valueOf(b()));
        if (this.f9240b == null) {
            Oc.c.h();
            this.f9240b = p243lb.a.j();
        }
        String str = this.f9240b;
        if (str != null) {
            map.put(AppleHeaderName.UserAgent, str);
        }
        if (f9237c) {
            map.put("x-android-apple-music-source", "GooglePlay");
        }
        try {
            strK = v.e().k();
        } catch (Exception e10) {
            e10.getMessage();
            strK = null;
        }
        if (strK != null) {
            map.put(AppleHeaderName.XAppleStoreFront, strK);
        }
        if (f9237c) {
            Oc.c.h().b();
            if (A.F("Music", "music", true)) {
                map.put("x-android-apple-music-source", "GooglePlay");
            }
        }
        map.toString();
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object changeSku(String str, String str2, Continuation<? super CommerceBaseResponse> continuation) {
        a aVar;
        CommerceBaseResponse.Companion companion;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9244d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9244d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f9242b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f9244d;
        try {
            if (i11 == 0) {
                r.b(objA);
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getChangeSkuUrl() : null);
                b();
                HashMap map = new HashMap();
                map.put("packageName", this.f9239a.getPackageName());
                if (str == null) {
                    str = "";
                }
                map.put("originalSkuId", str);
                if (str2 == null) {
                    str2 = "";
                }
                map.put("newSkuId", str2);
                CommerceBaseResponse.Companion companion2 = CommerceBaseResponse.INSTANCE;
                tb.c.a aVar3 = new tb.c.a();
                aVar3.f(strValueOf);
                aVar3.d(a());
                aVar3.f76190b = false;
                aVar3.e(Request.Method.POST);
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar3.b(bytes);
                p400tb.b bVarA = aVar3.a();
                aVar.f9241a = companion2;
                aVar.f9244d = 1;
                objA = p400tb.c.a(bVarA, aVar);
                if (objA == aVar2) {
                    return aVar2;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = aVar.f9241a;
                r.b(objA);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA;
            n.i(fVar);
            return companion.toCommerceBaseResponse(fVar);
        } catch (Exception e10) {
            e10.toString();
            CommerceBaseResponse commerceBaseResponse = new CommerceBaseResponse();
            commerceBaseResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return commerceBaseResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object getOffers(Continuation<? super CommerceOffersResponse> continuation) {
        C0077b c0077b;
        CommerceOffersResponse.Companion companion;
        if (continuation instanceof C0077b) {
            c0077b = (C0077b) continuation;
            int i10 = c0077b.f9248d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0077b.f9248d = i10 - Integer.MIN_VALUE;
            } else {
                c0077b = new C0077b(continuation);
            }
        } else {
            c0077b = new C0077b(continuation);
        }
        Object objA = c0077b.f9246b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0077b.f9248d;
        try {
            if (i11 == 0) {
                r.b(objA);
                v.e().k();
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getMusicOffersUrl() : null);
                CommerceOffersResponse.Companion companion2 = CommerceOffersResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f(strValueOf);
                aVar2.d(a());
                p400tb.b bVarA = aVar2.a();
                c0077b.f9245a = companion2;
                c0077b.f9248d = 1;
                objA = p400tb.c.a(bVarA, c0077b);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = c0077b.f9245a;
                r.b(objA);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA;
            n.i(fVar);
            CommerceOffersResponse commerceOffersResponse = companion.toCommerceOffersResponse(fVar);
            if (commerceOffersResponse != null) {
                return commerceOffersResponse;
            }
            CommerceOffersResponse commerceOffersResponse2 = new CommerceOffersResponse();
            commerceOffersResponse2.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return commerceOffersResponse2;
        } catch (Exception e10) {
            p400tb.g gVar = e10 instanceof p400tb.g ? (p400tb.g) e10 : null;
            int i12 = gVar != null ? gVar.f76212a : -1000;
            CommerceOffersResponse commerceOffersResponse3 = new CommerceOffersResponse();
            commerceOffersResponse3.setErrors(new J7.c[]{new J7.c(Integer.valueOf(i12), b0.m(i12), b0.e(i12), 5)});
            return commerceOffersResponse3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object getRedeemCodeDetails(String str, boolean z10, Continuation<? super RedeemCodeDetailsResponse> continuation) {
        c cVar;
        RedeemCodeDetailsResponse.Companion companion;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9252d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9252d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.f9250b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f9252d;
        try {
            if (i11 == 0) {
                r.b(objA);
                String str2 = z10 ? "PreRedeem" : "PostRedeem";
                HashMap map = new HashMap();
                map.put("code", str);
                map.put("requestType", str2);
                RedeemCodeDetailsResponse.Companion companion2 = RedeemCodeDetailsResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f76189a = "codeDetails";
                aVar2.d(a());
                aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar2.e(Request.Method.POST);
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                cVar.f9249a = companion2;
                cVar.f9252d = 1;
                objA = p400tb.c.a(bVarA, cVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = cVar.f9249a;
                r.b(objA);
            }
            return companion.toRedeemCodeDetailsResponse((p400tb.f) objA);
        } catch (Exception unused) {
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = new RedeemCodeDetailsResponse();
            redeemCodeDetailsResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return redeemCodeDetailsResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object getTpToken(String str, String str2, Continuation<? super TpTokenResponse> continuation) {
        d dVar;
        TpTokenResponse.Companion companion;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f9256d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9256d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objA = dVar.f9254b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f9256d;
        try {
            if (i11 == 0) {
                r.b(objA);
                b();
                HashMap map = new HashMap();
                map.put("id", str);
                map.put("sig", str2);
                TpTokenResponse.Companion companion2 = TpTokenResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f76189a = "tpToken";
                aVar2.d(a());
                aVar2.e(Request.Method.POST);
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                dVar.f9253a = companion2;
                dVar.f9256d = 1;
                objA = p400tb.c.a(bVarA, dVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = dVar.f9253a;
                r.b(objA);
            }
            return companion.toTpTokenResponse((p400tb.f) objA);
        } catch (Exception unused) {
            TpTokenResponse tpTokenResponse = new TpTokenResponse();
            tpTokenResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return tpTokenResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object isUserRestrictedAccount(Continuation<? super SecurityTypeResponse> continuation) {
        e eVar;
        SecurityTypeResponse.Companion companion;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f9260d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f9260d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.f9258b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f9260d;
        try {
            if (i11 == 0) {
                r.b(obj);
                SecurityTypeResponse.Companion companion2 = SecurityTypeResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f76189a = "accountSecurityType";
                aVar2.d(a());
                p400tb.b bVarA = aVar2.a();
                eVar.f9257a = companion2;
                eVar.f9260d = 1;
                Object objA = p400tb.c.a(bVarA, eVar);
                if (objA == aVar) {
                    return aVar;
                }
                obj = objA;
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = eVar.f9257a;
                r.b(obj);
            }
            return companion.toSecurityTypeResponse((p400tb.f) obj);
        } catch (Exception e10) {
            e10.toString();
            SecurityTypeResponse securityTypeResponse = new SecurityTypeResponse();
            securityTypeResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return securityTypeResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object redeemCodeSrv(String str, HashMap<String, String> map, Continuation<? super RedeemCodeSrvResponse> continuation) {
        f fVar;
        RedeemCodeSrvResponse.Companion companion;
        Uri redeemCodeSrvUrl;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f9264d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9264d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objA = fVar.f9262b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f9264d;
        try {
            if (i11 == 0) {
                r.b(objA);
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String string = (bagConfigLastBagConfig == null || (redeemCodeSrvUrl = bagConfigLastBagConfig.getRedeemCodeSrvUrl()) == null) ? null : redeemCodeSrvUrl.toString();
                if (string == null) {
                    RedeemCodeSrvResponse redeemCodeSrvResponse = new RedeemCodeSrvResponse();
                    redeemCodeSrvResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
                    return redeemCodeSrvResponse;
                }
                RedeemCodeSrvResponse.Companion companion2 = RedeemCodeSrvResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f(string);
                aVar2.d(a());
                aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar2.e(Request.Method.POST);
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                fVar.f9261a = companion2;
                fVar.f9264d = 1;
                objA = p400tb.c.a(bVarA, fVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = fVar.f9261a;
                r.b(objA);
            }
            return companion.toRedeemCodeSrvResponse((p400tb.f) objA);
        } catch (Exception unused) {
            RedeemCodeSrvResponse redeemCodeSrvResponse2 = new RedeemCodeSrvResponse();
            redeemCodeSrvResponse2.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return redeemCodeSrvResponse2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object redeemOffer(String str, Continuation<? super IAPRedeemCodeResponse> continuation) {
        g gVar;
        IAPRedeemCodeResponse.Companion companion;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f9268d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f9268d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objA = gVar.f9266b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f9268d;
        try {
            if (i11 == 0) {
                r.b(objA);
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getRedeemOfferUrl() : null);
                Context context = this.f9239a;
                context.getPackageName();
                HashMap map = new HashMap();
                map.put("code", str);
                String packageName = context.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                map.put("packageName", packageName);
                IAPRedeemCodeResponse.Companion companion2 = IAPRedeemCodeResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f(strValueOf);
                aVar2.d(a());
                aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar2.e(Request.Method.POST);
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                gVar.f9265a = companion2;
                gVar.f9268d = 1;
                objA = p400tb.c.a(bVarA, gVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = gVar.f9265a;
                r.b(objA);
            }
            return companion.toRedeemCodeResponse((p400tb.f) objA);
        } catch (Exception unused) {
            IAPRedeemCodeResponse iAPRedeemCodeResponse = new IAPRedeemCodeResponse();
            iAPRedeemCodeResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return iAPRedeemCodeResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object registerDeviceForOffers(Continuation<? super DeviceOffersResponse> continuation) {
        h hVar;
        DeviceOffersResponse.Companion companion;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f9272d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f9272d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objA = hVar.f9270b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f9272d;
        try {
            if (i11 == 0) {
                r.b(objA);
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                Uri deviceOffers = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getDeviceOffers() : null;
                Objects.toString(deviceOffers);
                if (deviceOffers == null) {
                    DeviceOffersResponse deviceOffersResponse = new DeviceOffersResponse();
                    deviceOffersResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
                    return deviceOffersResponse;
                }
                HashMap map = new HashMap();
                map.put("guid", C5335f0.z().a().a());
                com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a();
                aVar2.a(map);
                String strA = com.apple.android.music.storeapi.bplist.i.a(aVar2);
                DeviceOffersResponse.Companion companion2 = DeviceOffersResponse.INSTANCE;
                tb.c.a aVar3 = new tb.c.a();
                Request.Method method = Request.Method.POST;
                aVar3.e(method);
                String string = deviceOffers.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                aVar3.f(string);
                aVar3.d(a());
                aVar3.c("Content-Type", AppleHeaderName.ContentTypePlist);
                aVar3.f76190b = false;
                aVar3.e(method);
                kotlin.jvm.internal.l.d(strA);
                byte[] bytes = strA.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar3.b(bytes);
                p400tb.b bVarA = aVar3.a();
                hVar.f9269a = companion2;
                hVar.f9272d = 1;
                objA = p400tb.c.a(bVarA, hVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = hVar.f9269a;
                r.b(objA);
            }
            return companion.toDeviceOffersResponse((p400tb.f) objA);
        } catch (Exception unused) {
            DeviceOffersResponse deviceOffersResponse2 = new DeviceOffersResponse();
            deviceOffersResponse2.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return deviceOffersResponse2;
        }
    }

    @Override // G7.b.a
    public final <T> T responseFromException(Class<T> cls, J7.a exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        exception.getMessage();
        try {
            JsonObject asJsonObject = new JsonParser().parse(exception.getMessage()).getAsJsonObject();
            if (asJsonObject == null) {
                return (T) new Gson().fromJson(exception.getMessage(), (Class) ITunesAuthBaseResponse.class);
            }
            asJsonObject.addProperty("responseCode", (Number) 0);
            return (T) new Gson().fromJson((JsonElement) asJsonObject, (Class) ITunesAuthBaseResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // G7.b.a
    public final Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i11 = iVar.f9275c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f9275c = i11 - Integer.MIN_VALUE;
            } else {
                iVar = new i((p150gi.c) continuation);
            }
        } else {
            iVar = new i((p150gi.c) continuation);
        }
        Object obj = iVar.f9273a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = iVar.f9275c;
        boolean z10 = true;
        if (i12 == 0) {
            r.b(obj);
            if (i10 == 401) {
                iVar.f9275c = 1;
                Object objE = Oc.c.h().e().e(iVar);
                if (objE != aVar) {
                    objE = Unit.f62964a;
                }
                if (objE == aVar) {
                    return aVar;
                }
            } else if (i10 == 403 || i10 != 503) {
                z10 = false;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object updateToken(String str, String str2, PriceInfo priceInfo, String str3, Continuation<? super UpdateTokenResponse> continuation) {
        j jVar;
        String localizedPrice;
        String priceAmountMicros;
        String priceCurrencyCode;
        UpdateTokenResponse.Companion companion;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f9279d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9279d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objA = jVar.f9277b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f9279d;
        try {
            if (i11 == 0) {
                r.b(objA);
                v.e().k();
                b();
                Context context = this.f9239a;
                context.getPackageName();
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getUpdateTokenUrl() : null);
                HashMap map = new HashMap();
                map.put("packageName", context.getPackageName());
                map.put(AccountProperties.DSID, String.valueOf(b()));
                if (str == null) {
                    str = "";
                }
                map.put("skuId", str);
                if (str2 == null) {
                    str2 = "";
                }
                map.put("purchaseToken", str2);
                HashMap map2 = new HashMap();
                if (priceInfo == null || (localizedPrice = priceInfo.getLocalizedPrice()) == null) {
                    localizedPrice = "";
                }
                map2.put("localizedPrice", localizedPrice);
                if (priceInfo == null || (priceAmountMicros = priceInfo.getPriceAmountMicros()) == null) {
                    priceAmountMicros = "";
                }
                map2.put("priceAmountMicros", priceAmountMicros);
                if (priceInfo == null || (priceCurrencyCode = priceInfo.getPriceCurrencyCode()) == null) {
                    priceCurrencyCode = "";
                }
                map2.put("priceCurrencyCode", priceCurrencyCode);
                map.put("skuInfo", map2);
                HashMap map3 = new HashMap();
                if (str3 == null) {
                    str3 = "";
                }
                map3.put("marketplace", str3);
                map3.put("deviceId", C5335f0.z().a().a());
                map.put("userInfo", map3);
                UpdateTokenResponse.Companion companion2 = UpdateTokenResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.e(Request.Method.POST);
                aVar2.f(strValueOf);
                aVar2.d(a());
                aVar2.c("Content-Type", "application/json; charset=UTF-8");
                aVar2.f76190b = false;
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                jVar.f9276a = companion2;
                jVar.f9279d = 1;
                objA = p400tb.c.a(bVarA, jVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = jVar.f9276a;
                r.b(objA);
            }
            return companion.toUpdateTokenResponse((p400tb.f) objA);
        } catch (Exception e10) {
            e10.toString();
            UpdateTokenResponse updateTokenResponse = new UpdateTokenResponse();
            updateTokenResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return updateTokenResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object updateUnidaysStatus(HashMap<String, String> map, String str, String str2, String str3, String str4, Continuation<? super UpdateUnidaysStatusResponse> continuation) {
        k kVar;
        UpdateUnidaysStatusResponse.Companion companion;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i10 = kVar.f9283d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f9283d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objA = kVar.f9281b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f9283d;
        try {
            if (i11 == 0) {
                r.b(objA);
                b();
                HashMap map2 = new HashMap();
                map2.put("packageName", this.f9239a.getPackageName());
                if (str == null) {
                    str = "";
                }
                map2.put("ud_s", str);
                if (str4 == null) {
                    str4 = "";
                }
                map2.put("actionType", str4);
                if (str3 == null) {
                    str3 = "";
                }
                map2.put("ud_t", str3);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ", Locale.US);
                UpdateUnidaysStatusResponse.Companion companion2 = UpdateUnidaysStatusResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f76189a = "updateUnidaysStatusSrv";
                aVar2.d(a());
                aVar2.c("Content-Type", "application/json; charset=UTF-8");
                String str5 = simpleDateFormat.format(new Date());
                kotlin.jvm.internal.l.f(str5, "format(...)");
                aVar2.c(AppleHeaderName.XRequestTimeStamp, str5);
                aVar2.f76190b = false;
                aVar2.e(Request.Method.POST);
                String json = new GsonBuilder().disableHtmlEscaping().create().toJson(map2);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                kVar.f9280a = companion2;
                kVar.f9283d = 1;
                objA = p400tb.c.a(bVarA, kVar);
                if (objA == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = kVar.f9280a;
                r.b(objA);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA;
            n.i(fVar);
            return companion.toUpdateUnidaysStatusResponse(fVar);
        } catch (Exception e10) {
            e10.toString();
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse = new UpdateUnidaysStatusResponse();
            updateUnidaysStatusResponse.setErrors(new J7.c[]{new J7.c(-1000, b0.m(-1000), b0.e(-1000), 5)});
            return updateUnidaysStatusResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object verifyEligibility(String str, int i10, String str2, String str3, String str4, String str5, Continuation<? super CommerceBaseResponse> continuation) {
        l lVar;
        Object objA;
        CommerceBaseResponse.Companion companion;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i11 = lVar.f9287d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lVar.f9287d = i11 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objA2 = lVar.f9285b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = lVar.f9287d;
        Object obj = null;
        try {
            if (i12 == 0) {
                r.b(objA2);
                b();
                BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getVerifyEligibilityUrl() : null);
                HashMap map = new HashMap();
                map.put("packageName", this.f9239a.getPackageName());
                if (str == null) {
                    str = "";
                }
                map.put("skuId", str);
                map.put("prorationMode", String.valueOf(i10));
                if (str3 != null && str3.length() != 0) {
                    map.put("externalOfferId", str3);
                }
                if (str2 != null) {
                    map.put("oldSkuPurchaseToken", str2);
                }
                HashMap map2 = new HashMap();
                if (str4 == null) {
                    str4 = "";
                }
                map2.put("localizedPrice", str4);
                map.put("skuInfo", map2);
                HashMap map3 = new HashMap();
                if (str5 == null) {
                    str5 = "";
                }
                map3.put("marketplace", str5);
                map3.put("deviceId", C5335f0.z().a().a());
                map.put("userInfo", map3);
                CommerceBaseResponse.Companion companion2 = CommerceBaseResponse.INSTANCE;
                tb.c.a aVar2 = new tb.c.a();
                aVar2.e(Request.Method.POST);
                aVar2.f(strValueOf);
                aVar2.d(a());
                aVar2.c("Content-Type", "application/json; charset=UTF-8");
                aVar2.f76190b = false;
                String json = new Gson().toJson(map);
                kotlin.jvm.internal.l.f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                p400tb.b bVarA = aVar2.a();
                lVar.f9284a = companion2;
                lVar.f9287d = 1;
                objA2 = p400tb.c.a(bVarA, lVar);
                if (objA2 == aVar) {
                    return aVar;
                }
                companion = companion2;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = lVar.f9284a;
                r.b(objA2);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA2;
            n.i(fVar);
            return companion.toCommerceBaseResponse(fVar);
        } catch (Exception e10) {
            e10.toString();
            p400tb.g gVar = e10 instanceof p400tb.g ? (p400tb.g) e10 : null;
            int i13 = gVar != null ? gVar.f76212a : -1000;
            String str6 = gVar != null ? gVar.f76214c : null;
            if (str6 != null) {
                try {
                    objA = (CommerceBaseResponse) new Gson().fromJson(str6, CommerceBaseResponse.class);
                } catch (Throwable th2) {
                    objA = r.a(th2);
                }
                obj = (CommerceBaseResponse) (objA instanceof q.a ? null : objA);
            }
            if (obj != null) {
                return obj;
            }
            CommerceBaseResponse commerceBaseResponse = new CommerceBaseResponse();
            commerceBaseResponse.setErrors(new J7.c[]{new J7.c(Integer.valueOf(i13), b0.m(i13), b0.e(i13), 5)});
            return commerceBaseResponse;
        }
    }
}
