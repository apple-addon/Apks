package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.google.android.gms.internal.cast.C16744f0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSearchResults$2", m24904f = "MediaApiImpl.kt", m24905l = {1099, 1100, 1096}, m24906m = "invokeSuspend")
public final class C24489e1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiSearchResultsResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C16744f0 f83181a;

    /* JADX INFO: renamed from: b */
    public Long f83182b;

    /* JADX INFO: renamed from: c */
    public String f83183c;

    /* JADX INFO: renamed from: d */
    public String f83184d;

    /* JADX INFO: renamed from: e */
    public int f83185e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83186f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83187g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map<String, String> f83188h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24489e1(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f83186f = c24445q;
        this.f83187g = str;
        this.f83188h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24489e1(this.f83187g, this.f83188h, continuation, this.f83186f);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiSearchResultsResponse> continuation) {
        return ((C24489e1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (r0 == r8) goto L23;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Long l;
        Object objM30641w0;
        C16744f0 c16744f0;
        String str;
        String str2;
        Object objMo30609f0;
        Object objM20531b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83185e;
        C24445Q c24445q = this.f83186f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C16744f0 c16744f1 = c24445q.f82780g;
            if (c16744f1 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83181a = c16744f1;
            this.f83182b = l;
            this.f83183c = strM30568E0;
            this.f83185e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c16744f0 = c16744f1;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83183c;
            Long l10 = this.f83182b;
            C16744f0 c16744f2 = this.f83181a;
            C8541r.m11034b(obj);
            c16744f0 = c16744f2;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83184d;
            String str4 = this.f83183c;
            Long l11 = this.f83182b;
            C16744f0 c16744f3 = this.f83181a;
            C8541r.m11034b(obj);
            c16744f0 = c16744f3;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f83188h);
            this.f83181a = null;
            this.f83182b = null;
            this.f83183c = null;
            this.f83184d = null;
            this.f83185e = 3;
            String str5 = str;
            C16744f0 c16744f4 = c16744f0;
            objM20531b = c16744f4.m20531b(l, str5, str2, (String) objMo30609f0, this.f83187g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM20531b = obj;
        }
        return (MediaApiSearchResultsResponse) objM20531b;
        str2 = (String) objM30641w0;
        this.f83181a = c16744f0;
        this.f83182b = l;
        this.f83183c = str;
        this.f83184d = str2;
        this.f83185e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f83188h);
            this.f83181a = null;
            this.f83182b = null;
            this.f83183c = null;
            this.f83184d = null;
            this.f83185e = 3;
            String str6 = str;
            C16744f0 c16744f5 = c16744f0;
            objM20531b = c16744f5.m20531b(l, str6, str2, (String) objMo30609f0, this.f83187g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
