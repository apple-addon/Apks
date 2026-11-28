package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p053C9.C0584G;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C25010e;

/* JADX INFO: renamed from: w9.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistIdeas$2", m24904f = "MediaApiImpl.kt", m24905l = {1441, 1438}, m24906m = "invokeSuspend")
public final class C24407D0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super AnthemResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C25010e f82487a;

    /* JADX INFO: renamed from: b */
    public Long f82488b;

    /* JADX INFO: renamed from: c */
    public String f82489c;

    /* JADX INFO: renamed from: d */
    public int f82490d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f82491e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Map<String, String> f82492f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24407D0(C24445Q c24445q, Map<String, String> map, Continuation<? super C24407D0> continuation) {
        super(1, continuation);
        this.f82491e = c24445q;
        this.f82492f = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24407D0(this.f82491e, this.f82492f, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super AnthemResponse> continuation) {
        return ((C24407D0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (r0 == r9) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM30641w0;
        Long l;
        String str;
        C25010e c25010e;
        Object objMo31170a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82490d;
        C24445Q c24445q = this.f82491e;
        if (i10 != 0) {
            if (i10 == 1) {
                str = this.f82489c;
                Long l10 = this.f82488b;
                C25010e c25010e2 = this.f82487a;
                C8541r.m11034b(obj);
                c25010e = c25010e2;
                l = l10;
                objM30641w0 = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objMo31170a = obj;
            }
            return (AnthemResponse) objMo31170a;
        }
        C8541r.m11034b(obj);
        C25010e c25010e3 = c24445q.f82789p;
        if (c25010e3 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f82487a = c25010e3;
        this.f82488b = l11;
        this.f82489c = strM30568E0;
        this.f82490d = 1;
        objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            str = strM30568E0;
            c25010e = c25010e3;
        }
        return enumC18475a;
        String str2 = (String) objM30641w0;
        String strM1148f = C0584G.m1148f();
        C18823r c18823r = C24445Q.f82773x;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f82492f);
        this.f82487a = null;
        this.f82488b = null;
        this.f82489c = null;
        this.f82490d = 2;
        String str3 = str;
        objMo31170a = c25010e.mo31170a(l, str3, str2, strM1148f, "android", "10", linkedHashMapM30557q0, this);
    }
}
