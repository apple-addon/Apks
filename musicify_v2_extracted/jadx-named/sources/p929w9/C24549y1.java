package p929w9;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.storeapi.model.BagConfig;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p150H.C1787a;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getUnsubscribedUpsellMarketingItems$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {1315, 1328, 1326, 1336, 1333}, m24906m = "invokeSuspend")
public final class C24549y1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiEngagementResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public String f83666a;

    /* JADX INFO: renamed from: b */
    public C24966P0 f83667b;

    /* JADX INFO: renamed from: c */
    public Object f83668c;

    /* JADX INFO: renamed from: d */
    public String f83669d;

    /* JADX INFO: renamed from: e */
    public int f83670e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83671f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f83672g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24549y1(C24445Q c24445q, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f83671f = c24445q;
        this.f83672g = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24549y1(this.f83671f, this.f83672g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiEngagementResponse> continuation) {
        return ((C24549y1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
    
        if (r15 == r0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0167, code lost:
    
        if (r15 == r0) goto L65;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String unsubscribedUpsellMarketingBaseUrl;
        String str;
        C24549y1 c24549y1;
        C24966P0 c24966p0;
        String strM30568E0;
        String str2;
        Long l;
        C24966P0 c24966p1;
        String str3;
        String str4;
        int i10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f83670e;
        LinkedHashMap linkedHashMap = this.f83672g;
        C24445Q c24445q = this.f83671f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
            if (bagConfigLastBagConfig == null || (unsubscribedUpsellMarketingBaseUrl = bagConfigLastBagConfig.getUnsubscribedUpsellMarketingBaseUrl()) == null) {
                unsubscribedUpsellMarketingBaseUrl = "amp-api.music.apple.com";
            }
            String string = new Uri.Builder().scheme("https").authority(unsubscribedUpsellMarketingBaseUrl).build().toString();
            C19981l.m26524f(string, "toString(...)");
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            C19981l.m26524f(builderBuildUpon, "buildUpon(...)");
            BagConfig bagConfigM3016b = C1787a.m3016b();
            String unsubscribedUpsellMarketingUrl = bagConfigM3016b != null ? bagConfigM3016b.getUnsubscribedUpsellMarketingUrl() : null;
            if (unsubscribedUpsellMarketingUrl != null) {
                if (C1732w.m2973E(unsubscribedUpsellMarketingUrl, "/", false)) {
                    unsubscribedUpsellMarketingUrl = C1709B.m2882m0(1, unsubscribedUpsellMarketingUrl);
                }
                builderBuildUpon.appendEncodedPath(unsubscribedUpsellMarketingUrl);
            }
            String string2 = builderBuildUpon.toString();
            C19981l.m26524f(string2, "toString(...)");
            this.f83666a = string2;
            this.f83670e = 1;
            Object objMo30609f0 = c24445q.mo30609f0(this);
            if (objMo30609f0 != enumC18475a) {
                str = string2;
                obj = objMo30609f0;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                String str5 = (String) this.f83668c;
                c24966p1 = this.f83667b;
                String str6 = this.f83666a;
                C8541r.m11034b(obj);
                str4 = str5;
                i10 = 3;
                str3 = str6;
                this.f83666a = null;
                this.f83667b = null;
                this.f83668c = null;
                this.f83670e = i10;
                obj = c24966p1.mo31119c(str4, (String) obj, str3, linkedHashMap, this);
            } else {
                if (i11 != 3) {
                    if (i11 == 4) {
                        strM30568E0 = this.f83669d;
                        l = (Long) this.f83668c;
                        C24966P0 c24966p2 = this.f83667b;
                        str2 = this.f83666a;
                        C8541r.m11034b(obj);
                        c24549y1 = this;
                        c24966p0 = c24966p2;
                        String str7 = strM30568E0;
                        c24549y1.f83666a = null;
                        c24549y1.f83667b = null;
                        c24549y1.f83668c = null;
                        c24549y1.f83669d = null;
                        c24549y1.f83670e = 5;
                        obj = c24966p0.mo31128l(l, str7, (String) obj, str2, linkedHashMap, c24549y1);
                    } else {
                        if (i11 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return (MediaApiEngagementResponse) obj;
                }
                C8541r.m11034b(obj);
            }
            return (MediaApiEngagementResponse) obj;
        }
        str = this.f83666a;
        C8541r.m11034b(obj);
        String str8 = (String) obj;
        String strM2970B = (str8 == null || !C1708A.m2849F(str, "{cc}", false)) ? str : C1732w.m2970B(str, "{cc}", str8);
        if (strM2970B.length() != 0) {
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            if (C24445Q.m30558v0() == 0) {
                c24966p1 = c24445q.f82778e;
                if (c24966p1 != null) {
                    String strM30568E1 = c24445q.m30568E0();
                    this.f83666a = strM2970B;
                    this.f83667b = c24966p1;
                    this.f83668c = strM30568E1;
                    this.f83670e = 2;
                    Object objM30641w0 = c24445q.m30641w0(this);
                    if (objM30641w0 != enumC18475a) {
                        str3 = strM2970B;
                        obj = objM30641w0;
                        str4 = strM30568E1;
                        i10 = 3;
                        this.f83666a = null;
                        this.f83667b = null;
                        this.f83668c = null;
                        this.f83670e = i10;
                        obj = c24966p1.mo31119c(str4, (String) obj, str3, linkedHashMap, this);
                    }
                    return enumC18475a;
                }
            } else {
                c24549y1 = this;
                c24966p0 = c24445q.f82778e;
                if (c24966p0 != null) {
                    Long l10 = new Long(C24445Q.m30558v0());
                    strM30568E0 = c24445q.m30568E0();
                    c24549y1.f83666a = strM2970B;
                    c24549y1.f83667b = c24966p0;
                    c24549y1.f83668c = l10;
                    c24549y1.f83669d = strM30568E0;
                    c24549y1.f83670e = 4;
                    Object objM30641w1 = c24445q.m30641w0(c24549y1);
                    if (objM30641w1 != enumC18475a) {
                        str2 = strM2970B;
                        obj = objM30641w1;
                        l = l10;
                        String str9 = strM30568E0;
                        c24549y1.f83666a = null;
                        c24549y1.f83667b = null;
                        c24549y1.f83668c = null;
                        c24549y1.f83669d = null;
                        c24549y1.f83670e = 5;
                        obj = c24966p0.mo31128l(l, str9, (String) obj, str2, linkedHashMap, c24549y1);
                    }
                    return enumC18475a;
                }
            }
        }
        return null;
    }
}
