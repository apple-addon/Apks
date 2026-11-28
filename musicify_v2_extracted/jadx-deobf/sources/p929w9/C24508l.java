package p929w9;

import ai.C8541r;
import bi.C10056H;
import bi.C10086y;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import fk.C18523L;
import fk.C18566o0;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p104Eg.C1097b;
import p660gk.C18823r;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$changeStation$2", m24904f = "MediaApiImpl.kt", m24905l = {575, 572}, m24906m = "invokeSuspend")
public final class C24508l extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C19573B f83337a;

    /* JADX INFO: renamed from: b */
    public C24966P0 f83338b;

    /* JADX INFO: renamed from: c */
    public Long f83339c;

    /* JADX INFO: renamed from: d */
    public String f83340d;

    /* JADX INFO: renamed from: e */
    public int f83341e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83342f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C24445Q f83343g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24508l(String str, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f83342f = str;
        this.f83343g = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24508l(this.f83342f, continuation, this.f83343g);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24508l) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c6, code lost:
    
        if (r14 == r0) goto L18;
     */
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
        int i10 = this.f83341e;
        if (i10 != 0) {
            if (i10 == 1) {
                String str = this.f83340d;
                Long l10 = this.f83339c;
                c24966p0 = this.f83338b;
                C19573B c19573b2 = this.f83337a;
                C8541r.m11034b(obj);
                strM30568E0 = str;
                c19573b = c19573b2;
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
        Map mapM14324s = C10056H.m14324s(new Pair("currentlyPlaying", C10056H.m14324s(new Pair("id", this.f83342f), new Pair("type", "songs"))), new Pair("weight", new Integer(0)));
        C18823r c18823r = C24445Q.f82773x;
        String strM25053d = c18823r.m25053d(new C18523L(C18566o0.f59891a, C1097b.m1804d(c18823r.f60461b, C19965G.f64588a.mo26494b(Object.class))), mapM14324s);
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM25053d, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C24445Q c24445q = this.f83343g;
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f83337a = c19573bM25972b;
        this.f83338b = c24966p0;
        this.f83339c = l11;
        this.f83340d = strM30568E0;
        this.f83341e = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            c19573b = c19573bM25972b;
            l = l11;
        }
        return enumC18475a;
        C10086y c10086y = C10086y.f36820a;
        this.f83337a = null;
        this.f83338b = null;
        this.f83339c = null;
        this.f83340d = null;
        this.f83341e = 2;
        obj = c24966p0.mo31124h(l, strM30568E0, (String) obj, this.f83342f, c19573b, c10086y, this);
    }
}
