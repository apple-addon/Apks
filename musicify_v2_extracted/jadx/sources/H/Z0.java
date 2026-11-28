package H;

import I.C1231c;
import I.C1245j;
import I.EnumC1243i;
import I.InterfaceC1249l;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", l = {BR.isPiP}, m = "invokeSuspend", v = 1)
public final class Z0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y0.a f5729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y0 f5731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(Y0.a aVar, long j10, Y0 y10, Continuation<? super Z0> continuation) {
        super(2, continuation);
        this.f5729b = aVar;
        this.f5730c = j10;
        this.f5731d = y10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Z0(this.f5729b, this.f5730c, this.f5731d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f5728a;
        Y0.a aVar2 = this.f5729b;
        Y0 y10 = this.f5731d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            O1.l lVar = new O1.l(this.f5730c);
            InterfaceC1249l<O1.l> interfaceC1249l = y10.f5713L;
            this.f5728a = 1;
            obj = C1231c.c(aVar2.f5719a, lVar, interfaceC1249l, null, this, 12);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        if (((C1245j) obj).f6778b == EnumC1243i.Finished) {
            y10.getClass();
        }
        return Unit.f62964a;
    }
}
