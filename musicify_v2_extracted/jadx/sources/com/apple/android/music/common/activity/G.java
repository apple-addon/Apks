package com.apple.android.music.common.activity;

import Qj.InterfaceC1833h;
import Qj.k0;
import com.apple.android.music.common.v0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.activity.FavoritingListenerHelper$Companion$startListeningFavoriteUpdateEvents$1", f = "FavoritingListenerHelper.kt", l = {30}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f41219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<v0, Unit> f41220c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.G f41221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<v0, Unit> f41222b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Nj.G g10, p308oi.l<? super v0, Unit> lVar) {
            this.f41221a = g10;
            this.f41222b = lVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            v0 v0Var = (v0) obj;
            String str = v0Var.f41790a;
            if (Nj.H.g(this.f41221a)) {
                this.f41222b.invoke(v0Var);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public G(p308oi.l<? super v0, Unit> lVar, Continuation<? super G> continuation) {
        super(2, continuation);
        this.f41220c = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        G g10 = new G(this.f41220c, continuation);
        g10.f41219b = obj;
        return g10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((G) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41218a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f41219b;
            k0 k0Var = F.f41212a;
            if (k0Var == null) {
                return Unit.f62964a;
            }
            a aVar2 = new a(g10, this.f41220c);
            this.f41218a = 1;
            if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
