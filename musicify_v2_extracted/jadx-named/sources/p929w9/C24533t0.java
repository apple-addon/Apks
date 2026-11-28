package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummariesShareAsset$2", m24904f = "MediaApiImpl.kt", m24905l = {725, 722}, m24906m = "invokeSuspend")
public final class C24533t0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f83529a;

    /* JADX INFO: renamed from: b */
    public Long f83530b;

    /* JADX INFO: renamed from: c */
    public String f83531c;

    /* JADX INFO: renamed from: d */
    public int f83532d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83533e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83534f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83535g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f83536h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f83537j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f83538k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f83539l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Map<String, String> f83540x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24533t0(C24445Q c24445q, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, Continuation<? super C24533t0> continuation) {
        super(1, continuation);
        this.f83533e = c24445q;
        this.f83534f = str;
        this.f83535g = str2;
        this.f83536h = str3;
        this.f83537j = str4;
        this.f83538k = str5;
        this.f83539l = str6;
        this.f83540x = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24533t0(this.f83533e, this.f83534f, this.f83535g, this.f83536h, this.f83537j, this.f83538k, this.f83539l, this.f83540x, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24533t0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (r0 == r12) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM30641w0;
        Long l;
        String str;
        C24966P0 c24966p0;
        Object objMo31125i;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83532d;
        C24445Q c24445q = this.f83533e;
        if (i10 != 0) {
            if (i10 == 1) {
                str = this.f83531c;
                Long l10 = this.f83530b;
                C24966P0 c24966p1 = this.f83529a;
                C8541r.m11034b(obj);
                c24966p0 = c24966p1;
                l = l10;
                objM30641w0 = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objMo31125i = obj;
            }
            return (MediaApiResponse) objMo31125i;
        }
        C8541r.m11034b(obj);
        C24966P0 c24966p2 = c24445q.f82778e;
        if (c24966p2 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83529a = c24966p2;
        this.f83530b = l11;
        this.f83531c = strM30568E0;
        this.f83532d = 1;
        objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            str = strM30568E0;
            c24966p0 = c24966p2;
        }
        return enumC18475a;
        C18823r c18823r = C24445Q.f82773x;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f83540x);
        this.f83529a = null;
        this.f83530b = null;
        this.f83531c = null;
        this.f83532d = 2;
        Long l12 = l;
        String str2 = str;
        C24966P0 c24966p3 = c24966p0;
        objMo31125i = c24966p3.mo31125i(l12, str2, (String) objM30641w0, this.f83534f, this.f83535g, this.f83536h, this.f83537j, this.f83538k, this.f83539l, linkedHashMapM30557q0, this);
    }
}
