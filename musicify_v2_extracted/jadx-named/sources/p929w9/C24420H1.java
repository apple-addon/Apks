package p929w9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$rawResponseFromUrl$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {1064, 1064}, m24906m = "invokeSuspend")
public final class C24420H1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f82587a;

    /* JADX INFO: renamed from: b */
    public Long f82588b;

    /* JADX INFO: renamed from: c */
    public String f82589c;

    /* JADX INFO: renamed from: d */
    public int f82590d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f82591e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82592f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24420H1(String str, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82591e = str;
        this.f82592f = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24420H1(this.f82591e, continuation, this.f82592f);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((C24420H1) create(continuation)).invokeSuspend(Unit.f64582a);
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
        int i10 = this.f82590d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f82589c;
                Long l10 = this.f82588b;
                c24966p0 = this.f82587a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (String) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f82592f;
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f82587a = c24966p0;
        this.f82588b = l11;
        this.f82589c = strM30568E0;
        this.f82590d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f82587a = null;
        this.f82588b = null;
        this.f82589c = null;
        this.f82590d = 2;
        obj = c24966p0.mo31126j(l, str, (String) obj, this.f82591e, this);
    }
}
