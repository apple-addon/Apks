package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1737a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13929a = new a(3, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f13930b = new b(3, null);

    /* JADX INFO: renamed from: O.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<Nj.G, U0.c, Continuation<? super Unit>, Object> {
        @Override // p308oi.q
        public final Object invoke(Nj.G g10, U0.c cVar, Continuation<? super Unit> continuation) {
            long j10 = cVar.f21743a;
            return new a(3, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: O.a0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.q<Nj.G, Float, Continuation<? super Unit>, Object> {
        @Override // p308oi.q
        public final Object invoke(Nj.G g10, Float f10, Continuation<? super Unit> continuation) {
            f10.floatValue();
            return new b(3, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Unit.f62964a;
        }
    }

    public static O0.i a(O0.i iVar, InterfaceC1747e0 interfaceC1747e0, D0 d10, boolean z10, Q.k kVar, boolean z11, p308oi.q qVar, boolean z12, int i10) {
        if ((i10 & 8) != 0) {
            kVar = null;
        }
        return iVar.d1(new Z(interfaceC1747e0, d10, z10, kVar, z11, f13929a, qVar, (i10 & 128) != 0 ? false : z12));
    }

    public static final long b(long j10) {
        return Ji.e.b(Float.isNaN(O1.s.b(j10)) ? 0.0f : O1.s.b(j10), Float.isNaN(O1.s.c(j10)) ? 0.0f : O1.s.c(j10));
    }
}
