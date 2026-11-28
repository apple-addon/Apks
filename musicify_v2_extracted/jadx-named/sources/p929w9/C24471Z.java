package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: w9.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEditorialGroupingByPlatform$2", m24904f = "MediaApiImpl.kt", m24905l = {990, 991, 987}, m24906m = "invokeSuspend")
public final class C24471Z extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25343i f83053a;

    /* JADX INFO: renamed from: b */
    public Long f83054b;

    /* JADX INFO: renamed from: c */
    public String f83055c;

    /* JADX INFO: renamed from: d */
    public String f83056d;

    /* JADX INFO: renamed from: e */
    public int f83057e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83058f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83059g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f83060h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ LinkedHashMap f83061j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24471Z(C24445Q c24445q, String str, String str2, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f83058f = c24445q;
        this.f83059g = str;
        this.f83060h = str2;
        this.f83061j = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24471Z(this.f83058f, this.f83059g, this.f83060h, this.f83061j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24471Z) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
    
        if (r0 == r9) goto L23;
     */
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
        Object objMo31134r;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83057e;
        C24445Q c24445q = this.f83058f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83053a = c24966p0;
            this.f83054b = l;
            this.f83055c = strM30568E0;
            this.f83057e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25343i = c24966p0;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83055c;
            Long l10 = this.f83054b;
            interfaceC25343i = this.f83053a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83056d;
            String str4 = this.f83055c;
            Long l11 = this.f83054b;
            interfaceC25343i = this.f83053a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            LinkedHashMap linkedHashMap = this.f83061j;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(linkedHashMap);
            this.f83053a = null;
            this.f83054b = null;
            this.f83055c = null;
            this.f83056d = null;
            this.f83057e = 3;
            String str5 = str;
            objMo31134r = interfaceC25343i.mo31134r(l, str5, str2, (String) objMo30609f0, this.f83059g, this.f83060h, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31134r = obj;
        }
        return (MediaApiResponse) objMo31134r;
        str2 = (String) objM30641w0;
        this.f83053a = interfaceC25343i;
        this.f83054b = l;
        this.f83055c = str;
        this.f83056d = str2;
        this.f83057e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            LinkedHashMap linkedHashMap2 = this.f83061j;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(linkedHashMap2);
            this.f83053a = null;
            this.f83054b = null;
            this.f83055c = null;
            this.f83056d = null;
            this.f83057e = 3;
            String str6 = str;
            objMo31134r = interfaceC25343i.mo31134r(l, str6, str2, (String) objMo30609f0, this.f83059g, this.f83060h, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
