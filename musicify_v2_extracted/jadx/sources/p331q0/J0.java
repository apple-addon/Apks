package p331q0;

import Nj.G;
import Nj.S;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p312p1.InterfaceC5658g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {BR.heroOverlayTitle}, m = "invokeSuspend", v = 1)
public final class J0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f68972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5658g f68973c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(E0 e10, InterfaceC5658g interfaceC5658g, Continuation<? super J0> continuation) {
        super(2, continuation);
        this.f68972b = e10;
        this.f68973c = interfaceC5658g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new J0(this.f68972b, this.f68973c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((J0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        long jA;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f68971a;
        E0 e10 = this.f68972b;
        if (i10 == 0) {
            r.b(obj);
            if (e10 != null) {
                F0 duration = e10.getDuration();
                boolean z10 = e10.a() != null;
                int i11 = K0.a.f68975a[duration.ordinal()];
                if (i11 == 1) {
                    jA = Long.MAX_VALUE;
                } else if (i11 == 2) {
                    jA = 10000;
                } else {
                    if (i11 != 3) {
                        throw new n();
                    }
                    jA = 4000;
                }
                InterfaceC5658g interfaceC5658g = this.f68973c;
                if (interfaceC5658g != null) {
                    jA = interfaceC5658g.a(jA, z10);
                }
                this.f68971a = 1;
                if (S.b(jA, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        e10.dismiss();
        return Unit.f62964a;
    }
}
