package androidx.paging;

import Nj.C1699g;
import Qj.InterfaceC1833h;
import T4.z0;
import android.os.Build;
import android.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", l = {121}, m = "invokeSuspend")
public final class a0 extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y<Object> f32686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W<Object> f32687c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Y<T> f32688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W<T> f32689b;

        public a(Y<T> y10, W<T> w) {
            this.f32688a = y10;
            this.f32689b = w;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            C c10 = (C) obj;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Collected " + c10;
                kotlin.jvm.internal.l.g(message, "message");
            }
            Y<T> y10 = this.f32688a;
            Object objF = C1699g.f(y10.f32658a, new Z(c10, y10, this.f32689b, null), continuation);
            return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Y<Object> y10, W<Object> w, Continuation<? super a0> continuation) {
        super(1, continuation);
        this.f32686b = y10;
        this.f32687c = w;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new a0(this.f32686b, this.f32687c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((a0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32685a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            W<Object> w = this.f32687c;
            F.c cVar = w.f32639b;
            Y<Object> y10 = this.f32686b;
            z0 z0Var = y10.f32660c;
            y10.f32660c = cVar;
            if (z0Var instanceof Y.b) {
                ((Y.b) z0Var).getClass();
            }
            a aVar2 = new a(y10, w);
            this.f32685a = 1;
            if (w.f32638a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
