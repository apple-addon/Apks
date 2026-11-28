package p195j3;

import Nj.G;
import Nj.H;
import android.content.Context;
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
@e(c = "androidx.glance.session.SessionWorkerKt$runSession$effectExceptionHandler$1$1", f = "SessionWorker.kt", l = {BR.iconDrawable}, m = "invokeSuspend", v = 1)
public final class A extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5090j f60002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f60003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f60004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G f60005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC5090j abstractC5090j, Context context, Throwable th2, G g10, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f60002b = abstractC5090j;
        this.f60003c = context;
        this.f60004d = th2;
        this.f60005e = g10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A(this.f60002b, this.f60003c, this.f60004d, this.f60005e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60001a;
        Throwable th2 = this.f60004d;
        if (i10 == 0) {
            r.b(obj);
            this.f60001a = 1;
            AbstractC5090j abstractC5090j = this.f60002b;
            abstractC5090j.f60084c.set(true);
            Unit unitC = abstractC5090j.c(this.f60003c, th2);
            if (unitC != aVar) {
                unitC = Unit.f62964a;
            }
            if (unitC == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        H.c(this.f60005e, "Error in composition effect coroutine", th2);
        return Unit.f62964a;
    }
}
