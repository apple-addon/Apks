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

/* JADX INFO: renamed from: w9.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getConcert$2", m24904f = "MediaApiImpl.kt", m24905l = {1506, 1507, 1503}, m24906m = "invokeSuspend")
public final class C24436N extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25343i f82710a;

    /* JADX INFO: renamed from: b */
    public Long f82711b;

    /* JADX INFO: renamed from: c */
    public String f82712c;

    /* JADX INFO: renamed from: d */
    public String f82713d;

    /* JADX INFO: renamed from: e */
    public int f82714e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82715f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f82716g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f82717h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24436N(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82715f = c24445q;
        this.f82716g = str;
        this.f82717h = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24436N(this.f82716g, this.f82717h, continuation, this.f82715f);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24436N) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (r0 == r8) goto L23;
     */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.Map] */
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
        Object objMo31139w;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82714e;
        C24445Q c24445q = this.f82715f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82710a = c24966p0;
            this.f82711b = l;
            this.f82712c = strM30568E0;
            this.f82714e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25343i = c24966p0;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82712c;
            Long l10 = this.f82711b;
            InterfaceC25343i interfaceC25343i2 = this.f82710a;
            C8541r.m11034b(obj);
            interfaceC25343i = interfaceC25343i2;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82713d;
            String str4 = this.f82712c;
            Long l11 = this.f82711b;
            InterfaceC25343i interfaceC25343i3 = this.f82710a;
            C8541r.m11034b(obj);
            interfaceC25343i = interfaceC25343i3;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            ?? r10 = this.f82717h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(r10);
            this.f82710a = null;
            this.f82711b = null;
            this.f82712c = null;
            this.f82713d = null;
            this.f82714e = 3;
            String str5 = str;
            InterfaceC25343i interfaceC25343i4 = interfaceC25343i;
            objMo31139w = interfaceC25343i4.mo31139w(l, str5, str2, (String) objMo30609f0, this.f82716g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31139w = obj;
        }
        return (MediaApiResponse) objMo31139w;
        str2 = (String) objM30641w0;
        this.f82710a = interfaceC25343i;
        this.f82711b = l;
        this.f82712c = str;
        this.f82713d = str2;
        this.f82714e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            ?? r11 = this.f82717h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(r11);
            this.f82710a = null;
            this.f82711b = null;
            this.f82712c = null;
            this.f82713d = null;
            this.f82714e = 3;
            String str6 = str;
            InterfaceC25343i interfaceC25343i5 = interfaceC25343i;
            objMo31139w = interfaceC25343i5.mo31139w(l, str6, str2, (String) objMo30609f0, this.f82716g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
