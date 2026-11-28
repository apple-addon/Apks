package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.AutoPlayRequestBody;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAutoPlay$2", m24904f = "MediaApiImpl.kt", m24905l = {511, 508}, m24906m = "invokeSuspend")
public final class C24424J extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiAutoPlayResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C19573B f82620a;

    /* JADX INFO: renamed from: b */
    public C24966P0 f82621b;

    /* JADX INFO: renamed from: c */
    public Long f82622c;

    /* JADX INFO: renamed from: d */
    public String f82623d;

    /* JADX INFO: renamed from: e */
    public int f82624e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AutoPlayRequestBody f82625f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C24445Q f82626g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f82627h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24424J(AutoPlayRequestBody autoPlayRequestBody, C24445Q c24445q, Map<String, String> map, Continuation<? super C24424J> continuation) {
        super(1, continuation);
        this.f82625f = autoPlayRequestBody;
        this.f82626g = c24445q;
        this.f82627h = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24424J(this.f82625f, this.f82626g, this.f82627h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiAutoPlayResponse> continuation) {
        return ((C24424J) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (r14 == r0) goto L19;
     */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24966P0 c24966p0;
        String strM30568E0;
        C19573B c19573b;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82624e;
        C24445Q c24445q = this.f82626g;
        if (i10 != 0) {
            if (i10 == 1) {
                strM30568E0 = this.f82623d;
                Long l10 = this.f82622c;
                c24966p0 = this.f82621b;
                C19573B c19573b2 = this.f82620a;
                C8541r.m11034b(obj);
                c19573b = c19573b2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MediaApiAutoPlayResponse) obj;
        }
        C8541r.m11034b(obj);
        C18823r c18823r = C24445Q.f82773x;
        c18823r.getClass();
        String strM25053d = c18823r.m25053d(AutoPlayRequestBody.INSTANCE.serializer(), this.f82625f);
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM25053d, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f82620a = c19573bM25972b;
        this.f82621b = c24966p0;
        this.f82622c = l11;
        this.f82623d = strM30568E0;
        this.f82624e = 1;
        Object objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            c19573b = c19573bM25972b;
            l = l11;
            obj = objM30641w0;
        }
        return enumC18475a;
        String str = strM30568E0;
        String str2 = (String) obj;
        C18823r c18823r2 = C24445Q.f82773x;
        ?? r14 = this.f82627h;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(r14);
        this.f82620a = null;
        this.f82621b = null;
        this.f82622c = null;
        this.f82623d = null;
        this.f82624e = 2;
        obj = c24966p0.mo31112A(l, str, str2, c19573b, linkedHashMapM30557q0, this);
    }
}
