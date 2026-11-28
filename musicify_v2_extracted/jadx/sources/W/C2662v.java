package W;

import I.C1231c;
import I.C1250l0;
import I.C1255o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: W.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", l = {BR.isActivated}, m = "invokeSuspend", v = 1)
public final class C2662v extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2659s f24625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1250l0 f24626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y0.e f24627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2662v(C2659s c2659s, C1250l0 c1250l0, Y0.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f24625b = c2659s;
        this.f24626c = c1250l0;
        this.f24627d = eVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2662v(this.f24625b, this.f24626c, this.f24627d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2662v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24624a;
        C2659s c2659s = this.f24625b;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1231c<Float, C1255o> c1231c = c2659s.f24594p;
                Float f10 = new Float(0.0f);
                C1250l0 c1250l0 = this.f24626c;
                C2661u c2661u = new C2661u(this.f24627d, 0, c2659s);
                this.f24624a = 1;
                if (C1231c.c(c1231c, f10, c1250l0, c2661u, this, 4) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            c2659s.f24590k.setValue(Boolean.TRUE);
            c2659s.e(false);
            return Unit.f62964a;
        } catch (Throwable th2) {
            int i11 = C2659s.f24579t;
            c2659s.e(false);
            throw th2;
        }
    }
}
