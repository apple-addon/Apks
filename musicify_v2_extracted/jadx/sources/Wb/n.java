package Wb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$2$1", f = "SwipeActionsContainer.kt", l = {73}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f24929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f24930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z10, A a10, s sVar, int i10, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f24928b = z10;
        this.f24929c = a10;
        this.f24930d = sVar;
        this.f24931e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f24928b, this.f24929c, this.f24930d, this.f24931e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24927a;
        int i11 = this.f24931e;
        s sVar = this.f24930d;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (!this.f24928b) {
                    A a10 = this.f24929c;
                    if (a10.f24848e.a() != 0.0f) {
                        this.f24927a = 1;
                        if (a10.h(this) == aVar) {
                            return aVar;
                        }
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            sVar.a(i11);
            return Unit.f62964a;
        } catch (Throwable th2) {
            sVar.a(i11);
            throw th2;
        }
    }
}
