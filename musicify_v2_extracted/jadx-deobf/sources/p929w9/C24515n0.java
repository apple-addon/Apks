package p929w9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p387S9.C5761d;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSDKAuthorizations$2", m24904f = "MediaApiImpl.kt", m24905l = {1431}, m24906m = "invokeSuspend")
public final class C24515n0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super C5761d>, Object> {

    /* JADX INFO: renamed from: a */
    public int f83394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24445Q f83395b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24515n0(C24445Q c24445q, Continuation<? super C24515n0> continuation) {
        super(1, continuation);
        this.f83395b = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24515n0(this.f83395b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super C5761d> continuation) {
        return ((C24515n0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83394a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24445Q c24445q = this.f83395b;
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            Long l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83394a = 1;
            obj = c24966p0.m31116E(l, strM30568E0, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (C5761d) obj;
    }
}
