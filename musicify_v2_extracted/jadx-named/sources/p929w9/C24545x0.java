package p929w9;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p803oi.InterfaceC21233l;
import p950x9.C25027j1;

/* JADX INFO: renamed from: w9.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getNextTracks$2", m24904f = "MediaApiImpl.kt", m24905l = {595, 592}, m24906m = "invokeSuspend")
public final class C24545x0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public LinkedHashMap f83630a;

    /* JADX INFO: renamed from: b */
    public C19573B f83631b;

    /* JADX INFO: renamed from: c */
    public C25027j1 f83632c;

    /* JADX INFO: renamed from: d */
    public Long f83633d;

    /* JADX INFO: renamed from: e */
    public String f83634e;

    /* JADX INFO: renamed from: f */
    public int f83635f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Integer f83636g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83637h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f83638j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24545x0(Integer num, C24445Q c24445q, String str, Continuation<? super C24545x0> continuation) {
        super(1, continuation);
        this.f83636g = num;
        this.f83637h = c24445q;
        this.f83638j = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24545x0(this.f83636g, this.f83637h, this.f83638j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24545x0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (r14 == r0) goto L21;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C25027j1 c25027j1;
        C19573B c19573b;
        LinkedHashMap linkedHashMap;
        String str;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83635f;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83634e;
                Long l10 = this.f83633d;
                c25027j1 = this.f83632c;
                C19573B c19573b2 = this.f83631b;
                LinkedHashMap linkedHashMap2 = this.f83630a;
                C8541r.m11034b(obj);
                c19573b = c19573b2;
                linkedHashMap = linkedHashMap2;
                str = str2;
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
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("extend[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
        Integer num = this.f83636g;
        if (num != null) {
        }
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b("", C19602w.a.m26063b(""));
        C24445Q c24445q = this.f83637h;
        c25027j1 = c24445q.f82786m;
        if (c25027j1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83630a = linkedHashMapM14325t;
        this.f83631b = c19573bM25972b;
        this.f83632c = c25027j1;
        this.f83633d = l11;
        this.f83634e = strM30568E0;
        this.f83635f = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            c19573b = c19573bM25972b;
            linkedHashMap = linkedHashMapM14325t;
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83630a = null;
        this.f83631b = null;
        this.f83632c = null;
        this.f83633d = null;
        this.f83634e = null;
        this.f83635f = 2;
        obj = c25027j1.mo31173b(l, str, (String) obj, this.f83638j, c19573b, linkedHashMap, this);
    }
}
