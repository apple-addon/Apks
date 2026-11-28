package p376Rj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m24904f = "ChannelFlow.kt", m24905l = {C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
public final class C5493h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f18718a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18719b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC5494i<Object, Object> f18720c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5493h(AbstractC5494i<Object, Object> abstractC5494i, Continuation<? super C5493h> continuation) {
        super(2, continuation);
        this.f18720c = abstractC5494i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5493h c5493h = new C5493h(this.f18720c, continuation);
        c5493h.f18719b = obj;
        return c5493h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C5493h) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f18718a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h<? super Object> interfaceC4866h = (InterfaceC4866h) this.f18719b;
            this.f18718a = 1;
            if (this.f18720c.mo8117k(interfaceC4866h, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
