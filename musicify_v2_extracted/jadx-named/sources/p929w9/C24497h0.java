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
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: w9.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getInflectionPoints$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {759, 760, 756}, m24906m = "invokeSuspend")
public final class C24497h0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25343i f83249a;

    /* JADX INFO: renamed from: b */
    public Long f83250b;

    /* JADX INFO: renamed from: c */
    public String f83251c;

    /* JADX INFO: renamed from: d */
    public String f83252d;

    /* JADX INFO: renamed from: e */
    public int f83253e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83254f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f83255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24497h0(C24445Q c24445q, Map<String, String> map, Continuation<? super C24497h0> continuation) {
        super(1, continuation);
        this.f83254f = c24445q;
        this.f83255g = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24497h0(this.f83254f, this.f83255g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24497h0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Long l;
        Object objM30641w0;
        InterfaceC25343i interfaceC25343i;
        String str;
        String str2;
        Object objMo30609f0;
        Object objMo31123g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83253e;
        C24445Q c24445q = this.f83254f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83249a = c24966p0;
            this.f83250b = l;
            this.f83251c = strM30568E0;
            this.f83253e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25343i = c24966p0;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83251c;
            Long l10 = this.f83250b;
            interfaceC25343i = this.f83249a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83252d;
            String str4 = this.f83251c;
            Long l11 = this.f83250b;
            interfaceC25343i = this.f83249a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            C18823r c18823r = C24445Q.f82773x;
            ?? r10 = this.f83255g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(r10);
            this.f83249a = null;
            this.f83250b = null;
            this.f83251c = null;
            this.f83252d = null;
            this.f83253e = 3;
            String str6 = str;
            objMo31123g = interfaceC25343i.mo31123g(l, str6, str2, str5, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31123g = obj;
        }
        return (MediaApiResponse) objMo31123g;
        str2 = (String) objM30641w0;
        this.f83249a = interfaceC25343i;
        this.f83250b = l;
        this.f83251c = str;
        this.f83252d = str2;
        this.f83253e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str7 = (String) objMo30609f0;
            C18823r c18823r2 = C24445Q.f82773x;
            ?? r11 = this.f83255g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(r11);
            this.f83249a = null;
            this.f83250b = null;
            this.f83251c = null;
            this.f83252d = null;
            this.f83253e = 3;
            String str8 = str;
            objMo31123g = interfaceC25343i.mo31123g(l, str8, str2, str7, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
