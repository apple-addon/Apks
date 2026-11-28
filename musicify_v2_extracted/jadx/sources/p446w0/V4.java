package p446w0;

import I.C1231c;
import I.C1255o;
import I.E;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {BR.statusMessage}, m = "invokeSuspend")
public final class V4 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f78702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f78704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(C1231c c1231c, boolean z10, E e10, Continuation continuation) {
        super(2, continuation);
        this.f78702b = c1231c;
        this.f78703c = z10;
        this.f78704d = e10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V4(this.f78702b, this.f78703c, this.f78704d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((V4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f78701a;
        if (i10 == 0) {
            r.b(obj);
            Float f10 = new Float(this.f78703c ? 1.0f : 0.8f);
            this.f78701a = 1;
            if (C1231c.c(this.f78702b, f10, this.f78704d, null, this, 12) == aVar) {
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
