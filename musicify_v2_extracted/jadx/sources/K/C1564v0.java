package K;

import Nj.C1699g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.C5058o;
import p173i1.EnumC5059p;

/* JADX INFO: renamed from: K.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1564v0 extends O0.i.c implements p291o1.D0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Q.k f9816L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Q.g f9817M;

    /* JADX INFO: renamed from: K.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", l = {89}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9818a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1564v0.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9818a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f9818a = 1;
                if (C1564v0.r2(C1564v0.this, this) == aVar) {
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

    /* JADX INFO: renamed from: K.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9820a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1564v0.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9820a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f9820a = 1;
                if (C1564v0.s2(C1564v0.this, this) == aVar) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object r2(C1564v0 c1564v0, p150gi.c cVar) {
        C1560t0 c1560t0;
        Q.g gVar;
        c1564v0.getClass();
        if (cVar instanceof C1560t0) {
            c1560t0 = (C1560t0) cVar;
            int i10 = c1560t0.f9803d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1560t0.f9803d = i10 - Integer.MIN_VALUE;
            } else {
                c1560t0 = new C1560t0(c1564v0, cVar);
            }
        } else {
            c1560t0 = new C1560t0(c1564v0, cVar);
        }
        Object obj = c1560t0.f9801b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1560t0.f9803d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (c1564v0.f9817M == null) {
                Q.g gVar2 = new Q.g();
                Q.k kVar = c1564v0.f9816L;
                c1560t0.f9800a = gVar2;
                c1560t0.f9803d = 1;
                if (kVar.b(gVar2, c1560t0) == aVar) {
                    return aVar;
                }
                gVar = gVar2;
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gVar = c1560t0.f9800a;
        p020ai.r.b(obj);
        c1564v0.f9817M = gVar;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object s2(C1564v0 c1564v0, p150gi.c cVar) {
        C1562u0 c1562u0;
        c1564v0.getClass();
        if (cVar instanceof C1562u0) {
            c1562u0 = (C1562u0) cVar;
            int i10 = c1562u0.f9808c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1562u0.f9808c = i10 - Integer.MIN_VALUE;
            } else {
                c1562u0 = new C1562u0(c1564v0, cVar);
            }
        } else {
            c1562u0 = new C1562u0(c1564v0, cVar);
        }
        Object obj = c1562u0.f9806a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1562u0.f9808c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Q.g gVar = c1564v0.f9817M;
            if (gVar != null) {
                Q.h hVar = new Q.h(gVar);
                Q.k kVar = c1564v0.f9816L;
                c1562u0.f9808c = 1;
                if (kVar.b(hVar, c1562u0) == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        c1564v0.f9817M = null;
        return Unit.f62964a;
    }

    @Override // O0.i.c
    public final void k2() {
        t2();
    }

    @Override // p291o1.D0
    public final void m1() {
        t2();
    }

    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        if (enumC5059p == EnumC5059p.Main) {
            int i10 = c5058o.f59523f;
            if (i10 == 4) {
                C1699g.c(f2(), null, null, new a(null), 3);
            } else if (i10 == 5) {
                C1699g.c(f2(), null, null, new b(null), 3);
            }
        }
    }

    public final void t2() {
        Q.g gVar = this.f9817M;
        if (gVar != null) {
            this.f9816L.a(new Q.h(gVar));
            this.f9817M = null;
        }
    }
}
