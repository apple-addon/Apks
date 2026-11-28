package p233l0;

import C4.f;
import N5.B;
import Nj.G;
import Qj.C1822a0;
import Qj.D;
import Qj.InterfaceC1833h;
import android.view.inputmethod.CursorAnchorInfo;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", f = "CursorAnchorInfoController.android.kt", l = {BR.hasArtistLink}, m = "invokeSuspend", v = 1)
public final class A extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f62990b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B f62991a;

        public a(B b10) {
            this.f62991a = b10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f62991a.f62995c.c((CursorAnchorInfo) obj);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b10, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f62990b = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A(this.f62990b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f62989a;
        if (i10 == 0) {
            r.b(obj);
            B b10 = this.f62990b;
            D dP = Q0.p(f.l(new B(b10, 11)), 1);
            a aVar2 = new a(b10);
            this.f62989a = 1;
            Object objCollect = dP.collect(new C1822a0.a(aVar2), this);
            if (objCollect != aVar) {
                objCollect = Unit.f62964a;
            }
            if (objCollect == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
