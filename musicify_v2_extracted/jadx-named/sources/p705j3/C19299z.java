package p705j3;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorkerKt$runSession$6$1", m24904f = "SessionWorker.kt", m24905l = {C13449BR.isSelected}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19299z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61724a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19281h f61725b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19299z(C19281h c19281h, Continuation<? super C19299z> continuation) {
        super(2, continuation);
        this.f61725b = c19281h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19299z(this.f61725b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19299z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61724a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f61724a = 1;
            C19281h c19281h = this.f61725b;
            c19281h.getClass();
            if (C4076S0.m6185d(c19281h.f61639d, new C19280g(c19281h, null), this) == enumC18475a) {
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
