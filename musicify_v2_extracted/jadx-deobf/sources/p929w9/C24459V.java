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

/* JADX INFO: renamed from: w9.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEditorialGrouping$2", m24904f = "MediaApiImpl.kt", m24905l = {974, 975, 971}, m24906m = "invokeSuspend")
public final class C24459V extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C1036g f82965a;

    /* JADX INFO: renamed from: b */
    public Long f82966b;

    /* JADX INFO: renamed from: c */
    public String f82967c;

    /* JADX INFO: renamed from: d */
    public String f82968d;

    /* JADX INFO: renamed from: e */
    public int f82969e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82970f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f82971g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map<String, String> f82972h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24459V(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82970f = c24445q;
        this.f82971g = str;
        this.f82972h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24459V(this.f82971g, this.f82972h, continuation, this.f82970f);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24459V) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
    
        if (r0 == r9) goto L23;
     */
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
        Object objM1751b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82969e;
        C24445Q c24445q = this.f82970f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1036g c1036g2 = c24445q.f82787n;
            if (c1036g2 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82965a = c1036g2;
            this.f82966b = l;
            this.f82967c = strM30568E0;
            this.f82969e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c1036g = c1036g2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82967c;
            Long l10 = this.f82966b;
            c1036g = this.f82965a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82968d;
            String str4 = this.f82967c;
            Long l11 = this.f82966b;
            c1036g = this.f82965a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f82972h);
            this.f82965a = null;
            this.f82966b = null;
            this.f82967c = null;
            this.f82968d = null;
            this.f82969e = 3;
            String str5 = str;
            objM1751b = c1036g.m1751b(l, str5, str2, (String) objMo30609f0, this.f82971g, "android", linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM1751b = obj;
        }
        return (MediaApiResponse) objM1751b;
        str2 = (String) objM30641w0;
        this.f82965a = c1036g;
        this.f82966b = l;
        this.f82967c = str;
        this.f82968d = str2;
        this.f82969e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f82972h);
            this.f82965a = null;
            this.f82966b = null;
            this.f82967c = null;
            this.f82968d = null;
            this.f82969e = 3;
            String str6 = str;
            objM1751b = c1036g.m1751b(l, str6, str2, (String) objMo30609f0, this.f82971g, "android", linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
