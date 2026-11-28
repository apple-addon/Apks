package androidx.paging;

import Nj.C1699g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.paging.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", f = "LegacyPageFetcher.jvm.kt", l = {53}, m = "invokeSuspend")
public final class C2946t extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f32856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r<Object, Object> f32857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0.a<Object> f32858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T4.D f32859e;

    /* JADX INFO: renamed from: androidx.paging.t$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", f = "LegacyPageFetcher.jvm.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b0.b<Object, Object> f32860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r<Object, Object> f32861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.D f32862c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b0.b<Object, Object> bVar, r<Object, Object> rVar, T4.D d10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32860a = bVar;
            this.f32861b = rVar;
            this.f32862c = d10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f32860a, this.f32861b, this.f32862c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            b0.b<Object, Object> bVar = this.f32860a;
            boolean z10 = bVar instanceof b0.b.C0388b;
            r<Object, Object> rVar = this.f32861b;
            if (z10) {
                rVar.a(this.f32862c, (b0.b.C0388b) bVar);
            } else if (bVar instanceof b0.b.a) {
                ((b0.b.a) bVar).getClass();
                if (!rVar.f32851h.get()) {
                    kotlin.jvm.internal.l.g(null, "error");
                    throw null;
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2946t(r<Object, Object> rVar, b0.a<Object> aVar, T4.D d10, Continuation<? super C2946t> continuation) {
        super(2, continuation);
        this.f32857c = rVar;
        this.f32858d = aVar;
        this.f32859e = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2946t c2946t = new C2946t(this.f32857c, this.f32858d, this.f32859e, continuation);
        c2946t.f32856b = obj;
        return c2946t;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2946t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32855a;
        r<Object, Object> rVar = this.f32857c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f32856b;
            b0<Object, Object> b0Var = rVar.f32846c;
            this.f32856b = g11;
            this.f32855a = 1;
            Object objD = b0Var.d(this.f32858d, this);
            if (objD == aVar) {
                return aVar;
            }
            g10 = g11;
            obj = objD;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f32856b;
            p020ai.r.b(obj);
        }
        b0.b bVar = (b0.b) obj;
        if (rVar.f32846c.f32690a.f20841e) {
            rVar.f32851h.set(true);
            return Unit.f62964a;
        }
        C1699g.c(g10, rVar.f32847d, null, new a(bVar, rVar, this.f32859e, null), 2);
        return Unit.f62964a;
    }
}
