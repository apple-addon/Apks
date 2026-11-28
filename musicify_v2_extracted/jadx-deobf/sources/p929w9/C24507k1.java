package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiSocialResponse;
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

/* JADX INFO: renamed from: w9.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialBadgingMap$3", m24904f = "MediaApiImpl.kt", m24905l = {780, 777}, m24906m = "invokeSuspend")
public final class C24507k1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiSocialResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f83331a;

    /* JADX INFO: renamed from: b */
    public Long f83332b;

    /* JADX INFO: renamed from: c */
    public String f83333c;

    /* JADX INFO: renamed from: d */
    public int f83334d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83335e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f83336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24507k1(C24445Q c24445q, Map<String, String> map, Continuation<? super C24507k1> continuation) {
        super(1, continuation);
        this.f83335e = c24445q;
        this.f83336f = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24507k1(this.f83335e, this.f83336f, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiSocialResponse> continuation) {
        return ((C24507k1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r13 == r0) goto L19;
     */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24966P0 c24966p0;
        String strM30568E0;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83334d;
        C24445Q c24445q = this.f83335e;
        if (i10 != 0) {
            if (i10 == 1) {
                strM30568E0 = this.f83333c;
                Long l10 = this.f83332b;
                c24966p0 = this.f83331a;
                C8541r.m11034b(obj);
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MediaApiSocialResponse) obj;
        }
        C8541r.m11034b(obj);
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f83331a = c24966p0;
        this.f83332b = l11;
        this.f83333c = strM30568E0;
        this.f83334d = 1;
        Object objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            obj = objM30641w0;
        }
        return enumC18475a;
        String str = strM30568E0;
        String str2 = (String) obj;
        C18823r c18823r = C24445Q.f82773x;
        ?? r13 = this.f83336f;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(r13);
        this.f83331a = null;
        this.f83332b = null;
        this.f83333c = null;
        this.f83334d = 2;
        obj = c24966p0.mo31142z(l, str, str2, linkedHashMapM30557q0, this);
    }
}
