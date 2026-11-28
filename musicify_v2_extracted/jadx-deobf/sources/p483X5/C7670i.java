package p483X5;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p688i6.AbstractC19103h;
import p688i6.C19100e;
import p688i6.C19102g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.RealImageLoader$enqueue$job$1", m24904f = "RealImageLoader.kt", m24905l = {113}, m24906m = "invokeSuspend")
public final class C7670i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC19103h>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7675n f26159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19102g f26160c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7670i(C7675n c7675n, C19102g c19102g, Continuation<? super C7670i> continuation) {
        super(2, continuation);
        this.f26159b = c7675n;
        this.f26160c = c19102g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7670i(this.f26159b, this.f26160c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC19103h> continuation) {
        return ((C7670i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C0767v c0767v;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26158a;
        C7675n c7675n = this.f26159b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f26158a = 1;
            obj = C7675n.m10208c(c7675n, this.f26160c, 0, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        AbstractC19103h abstractC19103h = (AbstractC19103h) obj;
        if ((abstractC19103h instanceof C19100e) && (c0767v = c7675n.f26187e) != null) {
            c0767v.m1402h("RealImageLoader", 6, null, ((C19100e) abstractC19103h).f61145c);
        }
        return obj;
    }
}
