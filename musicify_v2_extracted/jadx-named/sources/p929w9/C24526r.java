package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$deleteMliSessionId$2", m24904f = "MediaApiImpl.kt", m24905l = {1395, 1395}, m24906m = "invokeSuspend")
public final class C24526r extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MliProgress>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f83478a;

    /* JADX INFO: renamed from: b */
    public Long f83479b;

    /* JADX INFO: renamed from: c */
    public String f83480c;

    /* JADX INFO: renamed from: d */
    public int f83481d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83482e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24526r(String str, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f83482e = c24445q;
        this.f83483f = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24526r(this.f83483f, continuation, this.f83482e);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MliProgress> continuation) {
        return ((C24526r) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24966P0 c24966p0;
        String str;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83481d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83480c;
                Long l10 = this.f83479b;
                c24966p0 = this.f83478a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MliProgress) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f83482e;
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83478a = c24966p0;
        this.f83479b = l11;
        this.f83480c = strM30568E0;
        this.f83481d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83478a = null;
        this.f83479b = null;
        this.f83480c = null;
        this.f83481d = 2;
        obj = c24966p0.mo31129m(l, str, (String) obj, this.f83483f, this);
    }
}
