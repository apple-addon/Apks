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
import p096E8.C1036g;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRadioGroupings$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {946, 947, 943}, m24906m = "invokeSuspend")
public final class C24413F0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C1036g f82532a;

    /* JADX INFO: renamed from: b */
    public Long f82533b;

    /* JADX INFO: renamed from: c */
    public String f82534c;

    /* JADX INFO: renamed from: d */
    public String f82535d;

    /* JADX INFO: renamed from: e */
    public int f82536e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82537f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f82538g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24413F0(C24445Q c24445q, Map<String, String> map, Continuation<? super C24413F0> continuation) {
        super(1, continuation);
        this.f82537f = c24445q;
        this.f82538g = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24413F0(this.f82537f, this.f82538g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24413F0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Long l;
        Object objM30641w0;
        C1036g c1036g;
        String str;
        String str2;
        Object objMo30609f0;
        Object objM1755f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82536e;
        C24445Q c24445q = this.f82537f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1036g c1036g2 = c24445q.f82787n;
            if (c1036g2 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82532a = c1036g2;
            this.f82533b = l;
            this.f82534c = strM30568E0;
            this.f82536e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c1036g = c1036g2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82534c;
            Long l10 = this.f82533b;
            c1036g = this.f82532a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82535d;
            String str4 = this.f82534c;
            Long l11 = this.f82533b;
            c1036g = this.f82532a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            C18823r c18823r = C24445Q.f82773x;
            ?? r10 = this.f82538g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(r10);
            this.f82532a = null;
            this.f82533b = null;
            this.f82534c = null;
            this.f82535d = null;
            this.f82536e = 3;
            String str6 = str;
            objM1755f = c1036g.m1755f(l, str6, str2, str5, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM1755f = obj;
        }
        return (MediaApiResponse) objM1755f;
        str2 = (String) objM30641w0;
        this.f82532a = c1036g;
        this.f82533b = l;
        this.f82534c = str;
        this.f82535d = str2;
        this.f82536e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str7 = (String) objMo30609f0;
            C18823r c18823r2 = C24445Q.f82773x;
            ?? r11 = this.f82538g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(r11);
            this.f82532a = null;
            this.f82533b = null;
            this.f82534c = null;
            this.f82535d = null;
            this.f82536e = 3;
            String str8 = str;
            objM1755f = c1036g.m1755f(l, str8, str2, str7, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
