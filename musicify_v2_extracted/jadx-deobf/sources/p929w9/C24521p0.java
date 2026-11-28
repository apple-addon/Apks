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
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummaries$2", m24904f = "MediaApiImpl.kt", m24905l = {706, 703}, m24906m = "invokeSuspend")
public final class C24521p0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f83436a;

    /* JADX INFO: renamed from: b */
    public Long f83437b;

    /* JADX INFO: renamed from: c */
    public String f83438c;

    /* JADX INFO: renamed from: d */
    public int f83439d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83440e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83441f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ HashMap f83442g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24521p0(C24445Q c24445q, String str, HashMap map, Continuation continuation) {
        super(1, continuation);
        this.f83440e = c24445q;
        this.f83441f = str;
        this.f83442g = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24521p0(this.f83440e, this.f83441f, this.f83442g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24521p0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        if (r14 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24966P0 c24966p0;
        String strM30568E0;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83439d;
        C24445Q c24445q = this.f83440e;
        if (i10 != 0) {
            if (i10 == 1) {
                strM30568E0 = this.f83438c;
                Long l10 = this.f83437b;
                c24966p0 = this.f83436a;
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
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f83436a = c24966p0;
        this.f83437b = l11;
        this.f83438c = strM30568E0;
        this.f83439d = 1;
        Object objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            obj = objM30641w0;
        }
        return enumC18475a;
        String str = strM30568E0;
        String str2 = (String) obj;
        C18823r c18823r = C24445Q.f82773x;
        HashMap map = this.f83442g;
        c24445q.getClass();
        LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(map);
        this.f83436a = null;
        this.f83437b = null;
        this.f83438c = null;
        this.f83439d = 2;
        obj = c24966p0.mo31138v(l, str, str2, this.f83441f, linkedHashMapM30557q0, this);
    }
}
