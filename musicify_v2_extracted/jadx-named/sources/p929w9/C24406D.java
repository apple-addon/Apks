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

/* JADX INFO: renamed from: w9.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAllGenres$2", m24904f = "MediaApiImpl.kt", m24905l = {1515, 1515, 1515}, m24906m = "invokeSuspend")
public final class C24406D extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25343i f82480a;

    /* JADX INFO: renamed from: b */
    public Long f82481b;

    /* JADX INFO: renamed from: c */
    public String f82482c;

    /* JADX INFO: renamed from: d */
    public String f82483d;

    /* JADX INFO: renamed from: e */
    public int f82484e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82485f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map<String, String> f82486g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24406D(C24445Q c24445q, Map<String, String> map, Continuation<? super C24406D> continuation) {
        super(1, continuation);
        this.f82485f = c24445q;
        this.f82486g = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24406D(this.f82485f, this.f82486g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24406D) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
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
        Object objMo31118b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82484e;
        C24445Q c24445q = this.f82485f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82480a = c24966p0;
            this.f82481b = l;
            this.f82482c = strM30568E0;
            this.f82484e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25343i = c24966p0;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82482c;
            Long l10 = this.f82481b;
            interfaceC25343i = this.f82480a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82483d;
            String str4 = this.f82482c;
            Long l11 = this.f82481b;
            interfaceC25343i = this.f82480a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f82486g);
            this.f82480a = null;
            this.f82481b = null;
            this.f82482c = null;
            this.f82483d = null;
            this.f82484e = 3;
            String str6 = str;
            objMo31118b = interfaceC25343i.mo31118b(l, str6, str2, str5, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31118b = obj;
        }
        return (MediaApiResponse) objMo31118b;
        str2 = (String) objM30641w0;
        this.f82480a = interfaceC25343i;
        this.f82481b = l;
        this.f82482c = str;
        this.f82483d = str2;
        this.f82484e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str7 = (String) objMo30609f0;
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f82486g);
            this.f82480a = null;
            this.f82481b = null;
            this.f82482c = null;
            this.f82483d = null;
            this.f82484e = 3;
            String str8 = str;
            objMo31118b = interfaceC25343i.mo31118b(l, str8, str2, str7, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
