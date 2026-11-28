package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", l = {88}, m = "invokeSuspend")
public final class C2372w extends p150gi.i implements p308oi.p<p0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f21127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21128d;

    /* JADX INFO: renamed from: T4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", l = {89}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f21130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C2363m<Object> f21132d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.q<? super InterfaceC1833h<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> qVar, C2363m<Object> c2363m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21131c = (p150gi.i) qVar;
            this.f21132d = c2363m;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f21131c, this.f21132d, continuation);
            aVar.f21130b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f21129a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Object obj2 = this.f21130b;
                this.f21129a = 1;
                if (this.f21131c.invoke(this.f21132d, obj2, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2372w(InterfaceC1832g<Object> interfaceC1832g, p308oi.q<? super InterfaceC1833h<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> qVar, Continuation<? super C2372w> continuation) {
        super(2, continuation);
        this.f21127c = interfaceC1832g;
        this.f21128d = (p150gi.i) qVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2372w c2372w = new C2372w(this.f21127c, this.f21128d, continuation);
        c2372w.f21126b = obj;
        return c2372w;
    }

    @Override // p308oi.p
    public final Object invoke(p0<Object> p0Var, Continuation<? super Unit> continuation) {
        return ((C2372w) create(p0Var, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21125a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            a aVar2 = new a(this.f21128d, new C2363m((p0) this.f21126b), null);
            this.f21125a = 1;
            if (Q0.k(this.f21127c, aVar2, this) == aVar) {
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
