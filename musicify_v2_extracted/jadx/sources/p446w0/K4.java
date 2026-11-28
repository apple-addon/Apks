package p446w0;

import O.D0;
import O.E0;
import O.n1;
import U0.c;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K4 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M4 f78338a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements q<E0, c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ long f78339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M4 f78340b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(M4 m10, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f78340b = m10;
        }

        @Override // p308oi.q
        public final Object invoke(E0 e10, c cVar, Continuation<? super Unit> continuation) {
            long j10 = cVar.f21743a;
            a aVar = new a(this.f78340b, continuation);
            aVar.f78339a = j10;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            float fP;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            long j10 = this.f78339a;
            M4 m10 = this.f78340b;
            if (m10.f78395m == D0.Vertical) {
                fP = Float.intBitsToFloat((int) (j10 & 4294967295L));
            } else {
                fP = m10.f78393j ? m10.f78391h.p() - Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (j10 >> 32));
            }
            m10.f78399q.o(fP - m10.f78398p.a());
            return Unit.f62964a;
        }
    }

    public K4(M4 m10) {
        this.f78338a = m10;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        M4 m10 = this.f78338a;
        Object objE = n1.e(e10, null, new a(m10, null), new K.n1(m10, 9), continuation, 3);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
