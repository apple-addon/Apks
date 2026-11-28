package p929w9;

import ai.C8541r;
import bi.C10086y;
import ci.C10360c;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p721jk.C19573B;
import p803oi.InterfaceC21233l;
import p950x9.C25010e;

/* JADX INFO: renamed from: w9.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$queryIntelligencePlaylist$2", m24904f = "MediaApiImpl.kt", m24905l = {1468, 1465}, m24906m = "invokeSuspend")
public final class C24414F1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super AnthemResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C25010e f82539a;

    /* JADX INFO: renamed from: b */
    public Long f82540b;

    /* JADX INFO: renamed from: c */
    public String f82541c;

    /* JADX INFO: renamed from: d */
    public int f82542d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f82543e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f82544f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C10360c f82545g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C19573B f82546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24414F1(C24445Q c24445q, String str, C10360c c10360c, C19573B c19573b, Continuation continuation) {
        super(1, continuation);
        this.f82543e = c24445q;
        this.f82544f = str;
        this.f82545g = c10360c;
        this.f82546h = c19573b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24414F1(this.f82543e, this.f82544f, this.f82545g, this.f82546h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super AnthemResponse> continuation) {
        return ((C24414F1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        if (r15 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C25010e c25010e;
        String str;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82542d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f82541c;
                Long l10 = this.f82540b;
                c25010e = this.f82539a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (AnthemResponse) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f82543e;
        c25010e = c24445q.f82789p;
        if (c25010e == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f82539a = c25010e;
        this.f82540b = l11;
        this.f82541c = strM30568E0;
        this.f82542d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f82539a = null;
        this.f82540b = null;
        this.f82541c = null;
        this.f82542d = 2;
        obj = c25010e.mo31171b(l, str, (String) obj, this.f82544f, (8080 & 16) != 0 ? null : "songs", "suggestedEdits", 0, "android", (8080 & 4096) != 0 ? C10086y.f36820a : this.f82545g, this.f82546h, this);
    }
}
