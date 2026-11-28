package p199J7;

import ai.C8540q;
import ai.C8541r;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20306a;
import p067D1.C0767v;
import p137G7.C1574b;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p152H1.C1878n;
import p195J3.C2454F;
import p279N5.C3874b0;
import p306Oc.C4446c;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: J7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2850b implements CommerceApi, C1574b.a {

    /* JADX INFO: renamed from: c */
    public static boolean f9349c;

    /* JADX INFO: renamed from: d */
    public static C2850b f9350d;

    /* JADX INFO: renamed from: a */
    public final Context f9351a;

    /* JADX INFO: renamed from: b */
    public String f9352b;

    /* JADX INFO: renamed from: J7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.isAvailable}, m24906m = "changeSku")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public CommerceBaseResponse.Companion f9353a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9354b;

        /* JADX INFO: renamed from: d */
        public int f9356d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9354b = obj;
            this.f9356d |= Integer.MIN_VALUE;
            return C2850b.this.changeSku(null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {99}, m24906m = "getOffers")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public CommerceOffersResponse.Companion f9357a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9358b;

        /* JADX INFO: renamed from: d */
        public int f9360d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9358b = obj;
            this.f9360d |= Integer.MIN_VALUE;
            return C2850b.this.getOffers(this);
        }
    }

    /* JADX INFO: renamed from: J7.b$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.section}, m24906m = "getRedeemCodeDetails")
    public static final class c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RedeemCodeDetailsResponse.Companion f9361a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9362b;

        /* JADX INFO: renamed from: d */
        public int f9364d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9362b = obj;
            this.f9364d |= Integer.MIN_VALUE;
            return C2850b.this.getRedeemCodeDetails(null, false, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {323}, m24906m = "getTpToken")
    public static final class d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public TpTokenResponse.Companion f9365a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9366b;

        /* JADX INFO: renamed from: d */
        public int f9368d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9366b = obj;
            this.f9368d |= Integer.MIN_VALUE;
            return C2850b.this.getTpToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.networkBadgeVisible}, m24906m = "isUserRestrictedAccount")
    public static final class e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SecurityTypeResponse.Companion f9369a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9370b;

        /* JADX INFO: renamed from: d */
        public int f9372d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9370b = obj;
            this.f9372d |= Integer.MIN_VALUE;
            return C2850b.this.isUserRestrictedAccount(this);
        }
    }

    /* JADX INFO: renamed from: J7.b$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.showProviderVisibility}, m24906m = "redeemCodeSrv")
    public static final class f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RedeemCodeSrvResponse.Companion f9373a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9374b;

        /* JADX INFO: renamed from: d */
        public int f9376d;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9374b = obj;
            this.f9376d |= Integer.MIN_VALUE;
            return C2850b.this.redeemCodeSrv(null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {347}, m24906m = "redeemOffer")
    public static final class g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public IAPRedeemCodeResponse.Companion f9377a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9378b;

        /* JADX INFO: renamed from: d */
        public int f9380d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9378b = obj;
            this.f9380d |= Integer.MIN_VALUE;
            return C2850b.this.redeemOffer(null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {134}, m24906m = "registerDeviceForOffers")
    public static final class h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public DeviceOffersResponse.Companion f9381a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9382b;

        /* JADX INFO: renamed from: d */
        public int f9384d;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9382b = obj;
            this.f9384d |= Integer.MIN_VALUE;
            return C2850b.this.registerDeviceForOffers(this);
        }
    }

    /* JADX INFO: renamed from: J7.b$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.sourceData}, m24906m = "shouldRetryApiCall")
    public static final class i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f9385a;

        /* JADX INFO: renamed from: c */
        public int f9387c;

        public i(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9385a = obj;
            this.f9387c |= Integer.MIN_VALUE;
            return C2850b.this.shouldRetryApiCall(0, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.hideTitle}, m24906m = "updateToken")
    public static final class j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public UpdateTokenResponse.Companion f9388a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9389b;

        /* JADX INFO: renamed from: d */
        public int f9391d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9389b = obj;
            this.f9391d |= Integer.MIN_VALUE;
            return C2850b.this.updateToken(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.isLyricRtl}, m24906m = "updateUnidaysStatus")
    public static final class k extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public UpdateUnidaysStatusResponse.Companion f9392a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9393b;

        /* JADX INFO: renamed from: d */
        public int f9395d;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9393b = obj;
            this.f9395d |= Integer.MIN_VALUE;
            return C2850b.this.updateUnidaysStatus(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: J7.b$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.network.CommerceApiImpl", m24904f = "CommerceApiImpl.kt", m24905l = {C13449BR.marginTop}, m24906m = "verifyEligibility")
    public static final class l extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public CommerceBaseResponse.Companion f9396a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9397b;

        /* JADX INFO: renamed from: d */
        public int f9399d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f9397b = obj;
            this.f9399d |= Integer.MIN_VALUE;
            return C2850b.this.verifyEligibility(null, 0, null, null, null, null, this);
        }
    }

    public C2850b(Context context) {
        this.f9351a = context;
    }

    /* JADX INFO: renamed from: b */
    public static long m4699b() {
        return C2454F.m3864b();
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m4700a() {
        String strM26799k;
        HashMap map = new HashMap();
        map.put(AppleHeaderName.XDsid, String.valueOf(m4699b()));
        if (this.f9352b == null) {
            C4446c.m6770h();
            this.f9352b = C20306a.m26775j();
        }
        String str = this.f9352b;
        if (str != null) {
            map.put(AppleHeaderName.UserAgent, str);
        }
        if (f9349c) {
            map.put("x-android-apple-music-source", "GooglePlay");
        }
        try {
            strM26799k = C0767v.m1394e().m26799k();
        } catch (Exception e10) {
            e10.getMessage();
            strM26799k = null;
        }
        if (strM26799k != null) {
            map.put(AppleHeaderName.XAppleStoreFront, strM26799k);
        }
        if (f9349c) {
            C4446c.m6770h().m26777b();
            if (C1708A.m2849F("Music", "music", true)) {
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
            int i10 = aVar.f9356d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9356d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM29616a = aVar.f9354b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f9356d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getChangeSkuUrl() : null);
                m4699b();
                HashMap map = new HashMap();
                map.put("packageName", this.f9351a.getPackageName());
                if (str == null) {
                    str = "";
                }
                map.put("originalSkuId", str);
                if (str2 == null) {
                    str2 = "";
                }
                map.put("newSkuId", str2);
                CommerceBaseResponse.Companion companion2 = CommerceBaseResponse.INSTANCE;
                AbstractC23310c.a aVar2 = new AbstractC23310c.a();
                aVar2.m29623f(strValueOf);
                aVar2.m29621d(m4700a());
                aVar2.f77935b = false;
                aVar2.m29622e(Request.Method.POST);
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar2.m29619b(bytes);
                C23309b c23309bM29618a = aVar2.m29618a();
                aVar.f9353a = companion2;
                aVar.f9356d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, aVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = aVar.f9353a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion.toCommerceBaseResponse(c23313f);
        } catch (Exception e10) {
            e10.toString();
            CommerceBaseResponse commerceBaseResponse = new CommerceBaseResponse();
            commerceBaseResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
            return commerceBaseResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object getOffers(Continuation<? super CommerceOffersResponse> continuation) {
        b bVar;
        CommerceOffersResponse.Companion companion;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f9360d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f9360d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM29616a = bVar.f9358b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f9360d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                C0767v.m1394e().m26799k();
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getMusicOffersUrl() : null);
                CommerceOffersResponse.Companion companion2 = CommerceOffersResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29623f(strValueOf);
                aVar.m29621d(m4700a());
                C23309b c23309bM29618a = aVar.m29618a();
                bVar.f9357a = companion2;
                bVar.f9360d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, bVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = bVar.f9357a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            CommerceOffersResponse commerceOffersResponse = companion.toCommerceOffersResponse(c23313f);
            if (commerceOffersResponse != null) {
                return commerceOffersResponse;
            }
            CommerceOffersResponse commerceOffersResponse2 = new CommerceOffersResponse();
            commerceOffersResponse2.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
            return commerceOffersResponse2;
        } catch (Exception e10) {
            C23314g c23314g = e10 instanceof C23314g ? (C23314g) e10 : null;
            int i12 = c23314g != null ? c23314g.f77957a : -1000;
            CommerceOffersResponse commerceOffersResponse3 = new CommerceOffersResponse();
            commerceOffersResponse3.setErrors(new C2851c[]{new C2851c(Integer.valueOf(i12), C3874b0.m5968m(i12), C3874b0.m5960e(i12), 5)});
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
            int i10 = cVar.f9364d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9364d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objM29616a = cVar.f9362b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = cVar.f9364d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                String str2 = z10 ? "PreRedeem" : "PostRedeem";
                HashMap map = new HashMap();
                map.put("code", str);
                map.put("requestType", str2);
                RedeemCodeDetailsResponse.Companion companion2 = RedeemCodeDetailsResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.f77934a = "codeDetails";
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar.m29622e(Request.Method.POST);
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                cVar.f9361a = companion2;
                cVar.f9364d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, cVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = cVar.f9361a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toRedeemCodeDetailsResponse((C23313f) objM29616a);
        } catch (Exception unused) {
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = new RedeemCodeDetailsResponse();
            redeemCodeDetailsResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = dVar.f9368d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9368d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objM29616a = dVar.f9366b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = dVar.f9368d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                m4699b();
                HashMap map = new HashMap();
                map.put("id", str);
                map.put("sig", str2);
                TpTokenResponse.Companion companion2 = TpTokenResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.f77934a = "tpToken";
                aVar.m29621d(m4700a());
                aVar.m29622e(Request.Method.POST);
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                dVar.f9365a = companion2;
                dVar.f9368d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, dVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = dVar.f9365a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toTpTokenResponse((C23313f) objM29616a);
        } catch (Exception unused) {
            TpTokenResponse tpTokenResponse = new TpTokenResponse();
            tpTokenResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = eVar.f9372d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f9372d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.f9370b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = eVar.f9372d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                SecurityTypeResponse.Companion companion2 = SecurityTypeResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.f77934a = "accountSecurityType";
                aVar.m29621d(m4700a());
                C23309b c23309bM29618a = aVar.m29618a();
                eVar.f9369a = companion2;
                eVar.f9372d = 1;
                Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, eVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM29616a;
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = eVar.f9369a;
                C8541r.m11034b(obj);
            }
            return companion.toSecurityTypeResponse((C23313f) obj);
        } catch (Exception e10) {
            e10.toString();
            SecurityTypeResponse securityTypeResponse = new SecurityTypeResponse();
            securityTypeResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = fVar.f9376d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9376d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objM29616a = fVar.f9374b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = fVar.f9376d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String string = (bagConfigLastBagConfig == null || (redeemCodeSrvUrl = bagConfigLastBagConfig.getRedeemCodeSrvUrl()) == null) ? null : redeemCodeSrvUrl.toString();
                if (string == null) {
                    RedeemCodeSrvResponse redeemCodeSrvResponse = new RedeemCodeSrvResponse();
                    redeemCodeSrvResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
                    return redeemCodeSrvResponse;
                }
                RedeemCodeSrvResponse.Companion companion2 = RedeemCodeSrvResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29623f(string);
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar.m29622e(Request.Method.POST);
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                fVar.f9373a = companion2;
                fVar.f9376d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, fVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = fVar.f9373a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toRedeemCodeSrvResponse((C23313f) objM29616a);
        } catch (Exception unused) {
            RedeemCodeSrvResponse redeemCodeSrvResponse2 = new RedeemCodeSrvResponse();
            redeemCodeSrvResponse2.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = gVar.f9380d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f9380d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objM29616a = gVar.f9378b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = gVar.f9380d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getRedeemOfferUrl() : null);
                Context context = this.f9351a;
                context.getPackageName();
                HashMap map = new HashMap();
                map.put("code", str);
                String packageName = context.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                map.put("packageName", packageName);
                IAPRedeemCodeResponse.Companion companion2 = IAPRedeemCodeResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29623f(strValueOf);
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                aVar.m29622e(Request.Method.POST);
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                gVar.f9377a = companion2;
                gVar.f9380d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, gVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = gVar.f9377a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toRedeemCodeResponse((C23313f) objM29616a);
        } catch (Exception unused) {
            IAPRedeemCodeResponse iAPRedeemCodeResponse = new IAPRedeemCodeResponse();
            iAPRedeemCodeResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = hVar.f9384d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f9384d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objM29616a = hVar.f9382b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = hVar.f9384d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                Uri deviceOffers = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getDeviceOffers() : null;
                Objects.toString(deviceOffers);
                if (deviceOffers == null) {
                    DeviceOffersResponse deviceOffersResponse = new DeviceOffersResponse();
                    deviceOffersResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
                    return deviceOffersResponse;
                }
                HashMap map = new HashMap();
                map.put("guid", C20236f0.m26744z().m6894a().m16345a());
                C15325a c15325a = new C15325a();
                c15325a.m19187a(map);
                String strM19208a = C15333i.m19208a(c15325a);
                DeviceOffersResponse.Companion companion2 = DeviceOffersResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                Request.Method method = Request.Method.POST;
                aVar.m29622e(method);
                String string = deviceOffers.toString();
                C19981l.m26524f(string, "toString(...)");
                aVar.m29623f(string);
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
                aVar.f77935b = false;
                aVar.m29622e(method);
                C19981l.m26522d(strM19208a);
                byte[] bytes = strM19208a.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                hVar.f9381a = companion2;
                hVar.f9384d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, hVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = hVar.f9381a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toDeviceOffersResponse((C23313f) objM29616a);
        } catch (Exception unused) {
            DeviceOffersResponse deviceOffersResponse2 = new DeviceOffersResponse();
            deviceOffersResponse2.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
            return deviceOffersResponse2;
        }
    }

    @Override // p137G7.C1574b.a
    public final <T> T responseFromException(Class<T> cls, C2849a exception) {
        C19981l.m26525g(exception, "exception");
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
    @Override // p137G7.C1574b.a
    public final Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i11 = iVar.f9387c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f9387c = i11 - Integer.MIN_VALUE;
            } else {
                iVar = new i((AbstractC18775c) continuation);
            }
        } else {
            iVar = new i((AbstractC18775c) continuation);
        }
        Object obj = iVar.f9385a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = iVar.f9387c;
        boolean z10 = true;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            if (i10 == 401) {
                iVar.f9387c = 1;
                Object objMo24817e = C4446c.m6770h().m26780e().mo24817e(iVar);
                if (objMo24817e != enumC18475a) {
                    objMo24817e = Unit.f64582a;
                }
                if (objMo24817e == enumC18475a) {
                    return enumC18475a;
                }
            } else if (i10 == 403 || i10 != 503) {
                z10 = false;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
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
            int i10 = jVar.f9391d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9391d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objM29616a = jVar.f9389b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = jVar.f9391d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                C0767v.m1394e().m26799k();
                m4699b();
                Context context = this.f9351a;
                context.getPackageName();
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getUpdateTokenUrl() : null);
                HashMap map = new HashMap();
                map.put("packageName", context.getPackageName());
                map.put(AccountProperties.DSID, String.valueOf(m4699b()));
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
                map3.put("deviceId", C20236f0.m26744z().m6894a().m16345a());
                map.put("userInfo", map3);
                UpdateTokenResponse.Companion companion2 = UpdateTokenResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29622e(Request.Method.POST);
                aVar.m29623f(strValueOf);
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
                aVar.f77935b = false;
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                jVar.f9388a = companion2;
                jVar.f9391d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, jVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = jVar.f9388a;
                C8541r.m11034b(objM29616a);
            }
            return companion.toUpdateTokenResponse((C23313f) objM29616a);
        } catch (Exception e10) {
            e10.toString();
            UpdateTokenResponse updateTokenResponse = new UpdateTokenResponse();
            updateTokenResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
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
            int i10 = kVar.f9395d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f9395d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objM29616a = kVar.f9393b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = kVar.f9395d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                m4699b();
                HashMap map2 = new HashMap();
                map2.put("packageName", this.f9351a.getPackageName());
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
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.f77934a = "updateUnidaysStatusSrv";
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
                String str5 = simpleDateFormat.format(new Date());
                C19981l.m26524f(str5, "format(...)");
                aVar.m29620c(AppleHeaderName.XRequestTimeStamp, str5);
                aVar.f77935b = false;
                aVar.m29622e(Request.Method.POST);
                String json = new GsonBuilder().disableHtmlEscaping().create().toJson(map2);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                kVar.f9392a = companion2;
                kVar.f9395d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, kVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = kVar.f9392a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion.toUpdateUnidaysStatusResponse(c23313f);
        } catch (Exception e10) {
            e10.toString();
            UpdateUnidaysStatusResponse updateUnidaysStatusResponse = new UpdateUnidaysStatusResponse();
            updateUnidaysStatusResponse.setErrors(new C2851c[]{new C2851c(-1000, C3874b0.m5968m(-1000), C3874b0.m5960e(-1000), 5)});
            return updateUnidaysStatusResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final Object verifyEligibility(String str, int i10, String str2, String str3, String str4, String str5, Continuation<? super CommerceBaseResponse> continuation) {
        l lVar;
        Object objM11033a;
        CommerceBaseResponse.Companion companion;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i11 = lVar.f9399d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lVar.f9399d = i11 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objM29616a = lVar.f9397b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = lVar.f9399d;
        Object obj = null;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM29616a);
                m4699b();
                BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                String strValueOf = String.valueOf(bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getVerifyEligibilityUrl() : null);
                HashMap map = new HashMap();
                map.put("packageName", this.f9351a.getPackageName());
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
                map3.put("deviceId", C20236f0.m26744z().m6894a().m16345a());
                map.put("userInfo", map3);
                CommerceBaseResponse.Companion companion2 = CommerceBaseResponse.INSTANCE;
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29622e(Request.Method.POST);
                aVar.m29623f(strValueOf);
                aVar.m29621d(m4700a());
                aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
                aVar.f77935b = false;
                String json = new Gson().toJson(map);
                C19981l.m26524f(json, "toJson(...)");
                byte[] bytes = json.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                C23309b c23309bM29618a = aVar.m29618a();
                lVar.f9396a = companion2;
                lVar.f9399d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, lVar);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
                companion = companion2;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = lVar.f9396a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion.toCommerceBaseResponse(c23313f);
        } catch (Exception e10) {
            e10.toString();
            C23314g c23314g = e10 instanceof C23314g ? (C23314g) e10 : null;
            int i13 = c23314g != null ? c23314g.f77957a : -1000;
            String str6 = c23314g != null ? c23314g.f77959c : null;
            if (str6 != null) {
                try {
                    objM11033a = (CommerceBaseResponse) new Gson().fromJson(str6, CommerceBaseResponse.class);
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                obj = (CommerceBaseResponse) (objM11033a instanceof C8540q.a ? null : objM11033a);
            }
            if (obj != null) {
                return obj;
            }
            CommerceBaseResponse commerceBaseResponse = new CommerceBaseResponse();
            commerceBaseResponse.setErrors(new C2851c[]{new C2851c(Integer.valueOf(i13), C3874b0.m5968m(i13), C3874b0.m5960e(i13), 5)});
            return commerceBaseResponse;
        }
    }
}
