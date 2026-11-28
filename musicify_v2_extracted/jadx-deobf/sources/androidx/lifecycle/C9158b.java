package androidx.lifecycle;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.BlockRunner$maybeRun$1", m24904f = "CoroutineLiveData.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9158b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f31991a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f31992b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9160c<Object> f31993c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9158b(C9160c<Object> c9160c, Continuation<? super C9158b> continuation) {
        super(2, continuation);
        this.f31993c = c9160c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9158b c9158b = new C9158b(this.f31993c, continuation);
        c9158b.f31992b = obj;
        return c9158b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9158b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f31991a;
        C9160c<Object> c9160c = this.f31993c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C9140J c9140j = new C9140J(c9160c.f31994a, ((InterfaceC4052G) this.f31992b).getCoroutineContext());
            InterfaceC21237p<InterfaceC9139I<Object>, Continuation<? super Unit>, Object> interfaceC21237p = c9160c.f31995b;
            this.f31991a = 1;
            if (interfaceC21237p.invoke(c9140j, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        c9160c.f31998e.invoke();
        return Unit.f64582a;
    }
}
