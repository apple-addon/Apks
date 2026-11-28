package androidx.paging;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", f = "PagedList.kt", l = {BR.highlighted}, m = "invokeSuspend")
public final class U extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super b0.b.C0388b<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0<Object, Object> f32629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0.a.c<Object> f32630c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(b0<Object, Object> b0Var, b0.a.c<Object> cVar, Continuation<? super U> continuation) {
        super(2, continuation);
        this.f32629b = b0Var;
        this.f32630c = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new U(this.f32629b, this.f32630c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super b0.b.C0388b<Object, Object>> continuation) {
        return ((U) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32628a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f32628a = 1;
            obj = this.f32629b.d(this.f32630c, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        b0.b bVar = (b0.b) obj;
        if (bVar instanceof b0.b.C0388b) {
            return (b0.b.C0388b) bVar;
        }
        if (!(bVar instanceof b0.b.a)) {
            throw new p020ai.n();
        }
        ((b0.b.a) bVar).getClass();
        throw null;
    }
}
