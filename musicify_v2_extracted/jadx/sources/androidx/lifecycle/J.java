package androidx.lifecycle;

import Nj.C1699g;
import android.annotation.SuppressLint;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<T> implements I<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineLiveData<T> f31450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f31451b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", l = {100}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J<T> f31453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T f31454c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(J<T> j10, T t9, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31453b = j10;
            this.f31454c = t9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31453b, this.f31454c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31452a;
            J<T> j10 = this.f31453b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                CoroutineLiveData<T> coroutineLiveData = j10.f31450a;
                this.f31452a = 1;
                if (coroutineLiveData.clearSource$lifecycle_livedata(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            j10.f31450a.setValue(this.f31454c);
            return Unit.f62964a;
        }
    }

    public J(CoroutineLiveData<T> coroutineLiveData, p108ei.e context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.f31450a = coroutineLiveData;
        Xj.c cVar = Nj.Y.f13596a;
        this.f31451b = context.plus(Uj.q.f22955a.z0());
    }

    @Override // androidx.lifecycle.I
    @SuppressLint({"NullSafeMutableLiveData"})
    public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
        Object objF = C1699g.f(this.f31451b, new a(this, t9, null), continuation);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }
}
