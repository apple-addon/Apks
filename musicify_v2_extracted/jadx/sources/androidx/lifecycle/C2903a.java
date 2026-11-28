package androidx.lifecycle;

import Nj.J0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", l = {BR.horizontalPadding}, m = "invokeSuspend", v = 1)
public final class C2903a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2905c<Object> f31522b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2903a(C2905c<Object> c2905c, Continuation<? super C2903a> continuation) {
        super(2, continuation);
        this.f31522b = c2905c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2903a(this.f31522b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2903a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f31521a;
        C2905c<Object> c2905c = this.f31522b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            long j10 = c2905c.f31531c;
            this.f31521a = 1;
            if (Nj.S.b(j10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        if (!c2905c.f31529a.hasActiveObservers()) {
            J0 j11 = c2905c.f31534f;
            if (j11 != null) {
                j11.a(null);
            }
            c2905c.f31534f = null;
        }
        return Unit.f62964a;
    }
}
