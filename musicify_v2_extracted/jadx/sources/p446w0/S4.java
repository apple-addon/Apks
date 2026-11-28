package p446w0;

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
@e(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {BR.isInUberHeader}, m = "invokeSuspend")
public final class S4 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N4 f78578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5658g f78579c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S4(N4 n10, InterfaceC5658g interfaceC5658g, Continuation<? super S4> continuation) {
        super(2, continuation);
        this.f78578b = n10;
        this.f78579c = interfaceC5658g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S4(this.f78578b, this.f78579c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((S4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        long jA;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f78577a;
        N4 n10 = this.f78578b;
        if (i10 == 0) {
            r.b(obj);
            if (n10 != null) {
                O4 duration = n10.a().getDuration();
                boolean z10 = n10.a().a() != null;
                int i11 = T4.a.f78624a[duration.ordinal()];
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
                InterfaceC5658g interfaceC5658g = this.f78579c;
                if (interfaceC5658g != null) {
                    jA = interfaceC5658g.a(jA, z10);
                }
                this.f78577a = 1;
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
        n10.dismiss();
        return Unit.f62964a;
    }
}
