package androidx.lifecycle;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", l = {BR.hideEllipse}, m = "invokeSuspend", v = 1)
public final class C2904b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2905c<Object> f31528c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2904b(C2905c<Object> c2905c, Continuation<? super C2904b> continuation) {
        super(2, continuation);
        this.f31528c = c2905c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2904b c2904b = new C2904b(this.f31528c, continuation);
        c2904b.f31527b = obj;
        return c2904b;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2904b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f31526a;
        C2905c<Object> c2905c = this.f31528c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            J j10 = new J(c2905c.f31529a, ((Nj.G) this.f31527b).getCoroutineContext());
            p308oi.p<I<Object>, Continuation<? super Unit>, Object> pVar = c2905c.f31530b;
            this.f31526a = 1;
            if (pVar.invoke(j10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        c2905c.f31533e.invoke();
        return Unit.f62964a;
    }
}
