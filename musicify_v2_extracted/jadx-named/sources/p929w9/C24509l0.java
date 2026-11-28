package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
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

/* JADX INFO: renamed from: w9.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMultiroom$2", m24904f = "MediaApiImpl.kt", m24905l = {1422, 1423, 1419}, m24906m = "invokeSuspend")
public final class C24509l0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C1036g f83344a;

    /* JADX INFO: renamed from: b */
    public Long f83345b;

    /* JADX INFO: renamed from: c */
    public String f83346c;

    /* JADX INFO: renamed from: d */
    public String f83347d;

    /* JADX INFO: renamed from: e */
    public int f83348e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83349f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83350g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ HashMap f83351h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24509l0(C24445Q c24445q, String str, HashMap map, Continuation continuation) {
        super(1, continuation);
        this.f83349f = c24445q;
        this.f83350g = str;
        this.f83351h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24509l0(this.f83349f, this.f83350g, this.f83351h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24509l0) create(continuation)).invokeSuspend(Unit.f64582a);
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
        Object objM1754e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83348e;
        C24445Q c24445q = this.f83349f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1036g c1036g2 = c24445q.f82787n;
            if (c1036g2 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83344a = c1036g2;
            this.f83345b = l;
            this.f83346c = strM30568E0;
            this.f83348e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c1036g = c1036g2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83346c;
            Long l10 = this.f83345b;
            C1036g c1036g3 = this.f83344a;
            C8541r.m11034b(obj);
            c1036g = c1036g3;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83347d;
            String str4 = this.f83346c;
            Long l11 = this.f83345b;
            C1036g c1036g4 = this.f83344a;
            C8541r.m11034b(obj);
            c1036g = c1036g4;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            HashMap map = this.f83351h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(map);
            this.f83344a = null;
            this.f83345b = null;
            this.f83346c = null;
            this.f83347d = null;
            this.f83348e = 3;
            String str5 = str;
            C1036g c1036g5 = c1036g;
            objM1754e = c1036g5.m1754e(l, str5, str2, (String) objMo30609f0, this.f83350g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM1754e = obj;
        }
        return (MediaApiResponse) objM1754e;
        str2 = (String) objM30641w0;
        this.f83344a = c1036g;
        this.f83345b = l;
        this.f83346c = str;
        this.f83347d = str2;
        this.f83348e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            HashMap map2 = this.f83351h;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(map2);
            this.f83344a = null;
            this.f83345b = null;
            this.f83346c = null;
            this.f83347d = null;
            this.f83348e = 3;
            String str6 = str;
            C1036g c1036g6 = c1036g;
            objM1754e = c1036g6.m1754e(l, str6, str2, (String) objMo30609f0, this.f83350g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
