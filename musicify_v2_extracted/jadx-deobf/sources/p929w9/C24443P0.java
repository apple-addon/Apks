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
import p950x9.C25006c1;

/* JADX INFO: renamed from: w9.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRecommendationsByModules$2", m24904f = "MediaApiImpl.kt", m24905l = {639, 638}, m24906m = "invokeSuspend")
public final class C24443P0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C25006c1 f82763a;

    /* JADX INFO: renamed from: b */
    public Long f82764b;

    /* JADX INFO: renamed from: c */
    public String f82765c;

    /* JADX INFO: renamed from: d */
    public int f82766d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f82767e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LinkedHashMap f82768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24443P0(C24445Q c24445q, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f82767e = c24445q;
        this.f82768f = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24443P0(this.f82767e, this.f82768f, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24443P0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r13 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C25006c1 c25006c1;
        String strM30568E0;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82766d;
        C24445Q c24445q = this.f82767e;
        if (i10 != 0) {
            if (i10 == 1) {
                strM30568E0 = this.f82765c;
                Long l10 = this.f82764b;
                c25006c1 = this.f82763a;
                C8541r.m11034b(obj);
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MediaApiResponse) obj;
        }
        C8541r.m11034b(obj);
        c25006c1 = c24445q.f82779f;
        if (c25006c1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f82763a = c25006c1;
        this.f82764b = l11;
        this.f82765c = strM30568E0;
        this.f82766d = 1;
        Object objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            obj = objM30641w0;
        }
        return enumC18475a;
        String str = strM30568E0;
        String str2 = (String) obj;
        C18823r c18823r = C24445Q.f82773x;
        LinkedHashMap linkedHashMap = this.f82768f;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(linkedHashMap);
        this.f82763a = null;
        this.f82764b = null;
        this.f82765c = null;
        this.f82766d = 2;
        obj = c25006c1.mo31164b(l, str, str2, linkedHashMapM30557q0, this);
    }
}
