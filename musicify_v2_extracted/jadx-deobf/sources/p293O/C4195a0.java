package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p210Ji.C2933e;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4305s;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4195a0 {

    /* JADX INFO: renamed from: a */
    public static final a f14105a = new a(3, null);

    /* JADX INFO: renamed from: b */
    public static final b f14106b = new b(3, null);

    /* JADX INFO: renamed from: O.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", m24904f = "Draggable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, C6543c, Continuation<? super Unit>, Object> {
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4052G interfaceC4052G, C6543c c6543c, Continuation<? super Unit> continuation) {
            long j10 = c6543c.f22019a;
            return new a(3, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: O.a0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", m24904f = "Draggable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, Float, Continuation<? super Unit>, Object> {
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4052G interfaceC4052G, Float f10, Continuation<? super Unit> continuation) {
            f10.floatValue();
            return new b(3, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4280i m6365a(InterfaceC4280i interfaceC4280i, InterfaceC4207e0 interfaceC4207e0, EnumC4150D0 enumC4150D0, boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, InterfaceC21238q interfaceC21238q, boolean z12, int i10) {
        if ((i10 & 8) != 0) {
            interfaceC4709k = null;
        }
        return interfaceC4280i.mo6436d1(new C4192Z(interfaceC4207e0, enumC4150D0, z10, interfaceC4709k, z11, f14105a, interfaceC21238q, (i10 & 128) != 0 ? false : z12));
    }

    /* JADX INFO: renamed from: b */
    public static final long m6366b(long j10) {
        return C2933e.m4756b(Float.isNaN(C4305s.m6526b(j10)) ? 0.0f : C4305s.m6526b(j10), Float.isNaN(C4305s.m6527c(j10)) ? 0.0f : C4305s.m6527c(j10));
    }
}
