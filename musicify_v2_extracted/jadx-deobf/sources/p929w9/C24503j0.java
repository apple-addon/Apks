package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p096E8.C1036g;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMultiplex$2", m24904f = "MediaApiImpl.kt", m24905l = {1407, 1408, 1404}, m24906m = "invokeSuspend")
public final class C24503j0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiMultiplexResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C1036g f83296a;

    /* JADX INFO: renamed from: b */
    public Long f83297b;

    /* JADX INFO: renamed from: c */
    public String f83298c;

    /* JADX INFO: renamed from: d */
    public String f83299d;

    /* JADX INFO: renamed from: e */
    public int f83300e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83301f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83302g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ HashMap f83303h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24503j0(C24445Q c24445q, String str, HashMap map, Continuation continuation) {
        super(1, continuation);
        this.f83301f = c24445q;
        this.f83302g = str;
        this.f83303h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24503j0(this.f83301f, this.f83302g, this.f83303h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiMultiplexResponse> continuation) {
        return ((C24503j0) create(continuation)).invokeSuspend(Unit.f64582a);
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
        C1036g c1036g;
        String str;
        String str2;
        Object objMo30609f0;
        Object objM1753d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83300e;
        C24445Q c24445q = this.f83301f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1036g c1036g2 = c24445q.f82787n;
            if (c1036g2 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83296a = c1036g2;
            this.f83297b = l;
            this.f83298c = strM30568E0;
            this.f83300e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c1036g = c1036g2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83298c;
            Long l10 = this.f83297b;
            C1036g c1036g3 = this.f83296a;
            C8541r.m11034b(obj);
            c1036g = c1036g3;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83299d;
            String str4 = this.f83298c;
            Long l11 = this.f83297b;
            C1036g c1036g4 = this.f83296a;
            C8541r.m11034b(obj);
            c1036g = c1036g4;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            HashMap map = this.f83303h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(map);
            this.f83296a = null;
            this.f83297b = null;
            this.f83298c = null;
            this.f83299d = null;
            this.f83300e = 3;
            String str5 = str;
            C1036g c1036g5 = c1036g;
            objM1753d = c1036g5.m1753d(l, str5, str2, (String) objMo30609f0, this.f83302g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM1753d = obj;
        }
        return (MediaApiMultiplexResponse) objM1753d;
        str2 = (String) objM30641w0;
        this.f83296a = c1036g;
        this.f83297b = l;
        this.f83298c = str;
        this.f83299d = str2;
        this.f83300e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            HashMap map2 = this.f83303h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(map2);
            this.f83296a = null;
            this.f83297b = null;
            this.f83298c = null;
            this.f83299d = null;
            this.f83300e = 3;
            String str6 = str;
            C1036g c1036g6 = c1036g;
            objM1753d = c1036g6.m1753d(l, str6, str2, (String) objMo30609f0, this.f83302g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
