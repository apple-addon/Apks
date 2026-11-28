package U4;

import androidx.paging.W;
import androidx.paging.a0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", l = {BR.hometown}, m = "invokeSuspend")
public final class d extends p150gi.i implements p<W<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e<Object> f22063c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e<Object> eVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f22063c = eVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d dVar = new d(this.f22063c, continuation);
        dVar.f22062b = obj;
        return dVar;
    }

    @Override // p308oi.p
    public final Object invoke(W<Object> w, Continuation<? super Unit> continuation) {
        return ((d) create(w, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f22061a;
        if (i10 == 0) {
            r.b(obj);
            W w = (W) this.f22062b;
            e.a aVar2 = this.f22063c.f22066c;
            this.f22061a = 1;
            aVar2.getClass();
            Object objA = aVar2.f32664g.a(0, new a0(aVar2, w, null), this);
            if (objA != aVar) {
                objA = Unit.f62964a;
            }
            if (objA == aVar) {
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
