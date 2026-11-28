package p446w0;

import I.C1231c;
import I.C1255o;
import I.E;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.a;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", l = {BR.sourceData}, m = "invokeSuspend")
public final class U4 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f78641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f78643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f78644e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4(C1231c c1231c, boolean z10, E e10, a aVar, Continuation continuation) {
        super(2, continuation);
        this.f78641b = c1231c;
        this.f78642c = z10;
        this.f78643d = e10;
        this.f78644e = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new U4(this.f78641b, this.f78642c, this.f78643d, this.f78644e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((U4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        U4 u9;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f78640a;
        if (i10 == 0) {
            r.b(obj);
            Float f10 = new Float(this.f78642c ? 1.0f : 0.0f);
            this.f78640a = 1;
            u9 = this;
            if (C1231c.c(this.f78641b, f10, this.f78643d, null, u9, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            u9 = this;
        }
        u9.f78644e.invoke();
        return Unit.f62964a;
    }
}
