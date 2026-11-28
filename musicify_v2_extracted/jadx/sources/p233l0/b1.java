package p233l0;

import Ba.C0966i;
import Ck.e0;
import Ck.h0;
import Ck.j0;
import E1.C1057p;
import E1.C1058q;
import F7.C1127f;
import F7.C1128g;
import Fj.n;
import I.C1263s0;
import I.Q;
import K.C1525b0;
import K.C1545l0;
import K.P;
import N5.Y;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import P0.m;
import Q.g;
import Q.k;
import Qj.i0;
import R0.l;
import S.C2064g0;
import T0.InterfaceC2347o;
import T0.v;
import T0.z;
import V0.AbstractC2555v;
import V0.C2558y;
import Vb.B;
import android.view.KeyEvent;
import android.view.autofill.AutofillValue;
import com.apple.android.music.library2.C3659q;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5257a;
import l0.b1.d;
import p020ai.h;
import p024b0.C2991b1;
import p024b0.C3010i;
import p024b0.T0;
import p033b9.C3087a;
import p133g1.f;
import p150gi.i;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p173i1.M;
import p173i1.O;
import p173i1.T;
import p251m0.q;
import p291o1.A;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.C5574l0;
import p291o1.D0;
import p291o1.G0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5572k0;
import p291o1.InterfaceC5584t;
import p291o1.r;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p312p1.Q0;
import p312p1.R0;
import p312p1.V0;
import p312p1.p1;
import p312p1.r1;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;
import p506z0.C0;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends AbstractC5575m implements r, Q0, G0, InterfaceC5584t, D0, f, InterfaceC5565h, p271n1.f, InterfaceC5572k0, A, z {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public m1 f63153Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public l1 f63154T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public q f63155U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C2991b1 f63156V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f63157W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public T0 f63158X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f63159Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public k f63160Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f63161a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public i0<Unit> f63162b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C1545l0 f63163c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final O f63164d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public g f63165e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final l f63166f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public r1 f63167g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public J0 f63168h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C5274d f63169i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final C1525b0 f63170j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public J0 f63171k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Q9.f f63172l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C0 f63173m0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10$1", f = "TextFieldDecoratorModifier.kt", l = {666}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63174a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b1.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63174a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                q qVar = b1.this.f63155U;
                this.f63174a = 1;
                if (qVar.e(true, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$11$1", f = "TextFieldDecoratorModifier.kt", l = {671}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63176a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b1.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63176a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                q qVar = b1.this.f63155U;
                this.f63176a = 1;
                if (qVar.f(this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$12$1", f = "TextFieldDecoratorModifier.kt", l = {678}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63178a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b1.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63178a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                q qVar = b1.this.f63155U;
                this.f63178a = 1;
                if (qVar.s(this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2$2", f = "TextFieldDecoratorModifier.kt", l = {565}, m = "invokeSuspend", v = 1)
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63180a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b1.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63180a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f63180a = 1;
                b1 b1Var = b1.this;
                b1Var.getClass();
                Object objCollect = com.apple.android.music.library3.Q0.F(com.apple.android.music.library3.Q0.p(C4.f.l(new Y(b1Var, 8)), 1), 1).collect(new I9.l(b1Var, 1), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", l = {810}, m = "invokeSuspend", v = 1)
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63182a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M.a f63184c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", f = "TextFieldDecoratorModifier.kt", l = {811}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements p<V0, Continuation<?>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f63186b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ b1 f63187c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ M.a f63188d;

            /* JADX INFO: renamed from: l0.b1$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final /* synthetic */ class C0750a extends C5257a implements p308oi.l<C1057p, Unit> {
                @Override // p308oi.l
                public final Unit invoke(C1057p c1057p) {
                    int i10 = c1057p.f3146a;
                    b1 b1Var = (b1) this.f62973a;
                    b1Var.getClass();
                    if (i10 == 6) {
                        ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(1);
                    } else if (i10 == 5) {
                        ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(2);
                    } else if (i10 == 7) {
                        b1Var.x2().b();
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b1 b1Var, M.a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f63187c = b1Var;
                this.f63188d = aVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f63187c, this.f63188d, continuation);
                aVar.f63186b = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(V0 v9, Continuation<?> continuation) {
                return ((a) create(v9, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f63185a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    V0 v9 = (V0) this.f63186b;
                    b1 b1Var = this.f63187c;
                    m1 m1Var = b1Var.f63153Q;
                    l1 l1Var = b1Var.f63154T;
                    C1058q c1058qC = b1Var.f63158X.c(b1Var.f63159Y);
                    b1 b1Var2 = this.f63187c;
                    C0750a c0750a = new C0750a(1, b1Var2, b1.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)Z", 8);
                    C0966i c0966i = new C0966i(b1Var2, 8);
                    i0<Unit> i0Var = b1Var2.f63162b0;
                    p1 p1Var = (p1) C5567i.a(b1Var2, C5675o0.f67976s);
                    C2064g0 c2064g0 = new C2064g0(b1Var, 6);
                    this.f63185a = 1;
                    if (C5286j.a(v9, m1Var, l1Var, c1058qC, this.f63188d, c0750a, c0966i, i0Var, p1Var, c2064g0, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                throw new h();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(M.a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f63184c = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b1.this.new e(this.f63184c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63182a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                b1 b1Var = b1.this;
                a aVar2 = new a(b1Var, this.f63184c, null);
                this.f63182a = 1;
                if (R0.a(b1Var, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new h();
        }
    }

    public b1(m1 m1Var, l1 l1Var, q qVar, C2991b1 c2991b1, boolean z10, T0 t9, boolean z11, k kVar, boolean z12, i0 i0Var) {
        this.f63153Q = m1Var;
        this.f63154T = l1Var;
        this.f63155U = qVar;
        this.f63156V = c2991b1;
        this.f63157W = z10;
        this.f63158X = t9;
        this.f63159Y = z11;
        this.f63160Z = kVar;
        this.f63161a0 = z12;
        this.f63162b0 = i0Var;
        qVar.f64751m = new h0(this, 12);
        this.f63163c0 = new C1545l0(kVar, new j0(this, 3), 2);
        T tA = M.a(new e1(this));
        r2(tA);
        this.f63164d0 = tA;
        Yb.a aVar = new Yb.a(this, 5);
        W0 w10 = new W0(this, 0);
        R0.h hVar = new R0.h(new R0.i(new U5.G(aVar, 9), new g1(new P(this, 8), w10, new C3087a(this, 5), new B(this, 8), new n(this, 9), new D0.b(this, 8))), 1);
        r2(hVar);
        this.f63166f0 = hVar;
        this.f63169i0 = new C5274d();
        this.f63170j0 = new C1525b0(this, 8);
        this.f63172l0 = new Q9.f(this, 9);
        this.f63173m0 = C4.f.h(Boolean.FALSE);
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        int i10 = 9;
        int i11 = 4;
        p213k0.b bVarB = this.f63153Q.f63325a.b();
        long j10 = bVarB.f61739d;
        C7015c c7015c = new C7015c(this.f63153Q.f63325a.b().f61738c.toString());
        p445vi.l<Object>[] lVarArr = H.f80111a;
        K<C7015c> k10 = D.f80054E;
        p445vi.l<Object>[] lVarArr2 = H.f80111a;
        p445vi.l<Object> lVar = lVarArr2[18];
        l.d(k10, c7015c);
        C7015c c7015c2 = new C7015c(bVarB.f61738c.toString());
        K<C7015c> k11 = D.f80055F;
        p445vi.l<Object> lVar2 = lVarArr2[19];
        l.d(k11, c7015c2);
        K<W> k12 = D.f80056G;
        p445vi.l<Object> lVar3 = lVarArr2[20];
        l.d(k12, new W(j10));
        if (!this.f63157W) {
            H.a(l);
        }
        if (this.f63161a0) {
            l.d(D.f80060K, Unit.f62964a);
        }
        final boolean z10 = this.f63157W;
        K<Boolean> k13 = D.f80063N;
        p445vi.l<Object> lVar4 = lVarArr2[26];
        l.d(k13, Boolean.valueOf(z10));
        H.g(l, m.a.f15268a);
        H.j(l, new P0.g(AutofillValue.forText(bVarB)));
        H.d(l, new p308oi.l() { // from class: l0.V0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                boolean z11;
                P0.p pVar = (P0.p) obj;
                if (z10) {
                    CharSequence charSequenceA = pVar.a();
                    b1 b1Var = this;
                    if (charSequenceA != null) {
                        b1Var.f63153Q.g(charSequenceA);
                    }
                    b1Var.f63173m0.setValue(Boolean.TRUE);
                    C1699g.c(b1Var.f2(), null, null, b1Var.new d(null), 3);
                    z11 = true;
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            }
        });
        int i12 = this.f63158X.f34372c;
        if (i12 == 6) {
            P0.n.f15270a.getClass();
            H.i(l, P0.n.a.f15273c);
        } else if (i12 == 7 || i12 == 8) {
            P0.n.f15270a.getClass();
            H.i(l, P0.n.a.f15272b);
        } else if (i12 == 4) {
            P0.n.f15270a.getClass();
            H.i(l, P0.n.a.f15274d);
        }
        H.b(l, new D0.g(this, 7));
        if (z10) {
            l.d(C6561p.f80163k, new C6546a(null, new p308oi.l() { // from class: l0.X0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    boolean z11;
                    C7015c c7015c3 = (C7015c) obj;
                    if (z10) {
                        this.f63153Q.g(c7015c3);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    return Boolean.valueOf(z11);
                }
            }));
            l.d(C6561p.f80166o, new C6546a(null, new p308oi.l() { // from class: l0.Y0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    C7015c c7015c3 = (C7015c) obj;
                    boolean z11 = false;
                    if (z10) {
                        m1.h(this.f63153Q, c7015c3, null, false, 12);
                        z11 = true;
                    }
                    return Boolean.valueOf(z11);
                }
            }));
        }
        l.d(C6561p.f80162j, new C6546a(null, new Z0(this, 0)));
        final int iA = this.f63158X.a();
        H.e(l, iA, new p308oi.a() { // from class: l0.a1
            @Override // p308oi.a
            public final Object invoke() {
                b1 b1Var = this.f63135a;
                b1Var.getClass();
                int i13 = iA;
                if (i13 == 6) {
                    ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(1);
                } else if (i13 == 5) {
                    ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(2);
                } else if (i13 == 7) {
                    b1Var.x2().b();
                }
                return Boolean.TRUE;
            }
        });
        l.d(C6561p.f80154b, new C6546a(null, new C1127f(this, 12)));
        l.d(C6561p.f80155c, new C6546a(null, new C1128g(this, i10)));
        if (!W.d(j10) && !this.f63161a0) {
            l.d(C6561p.f80168q, new C6546a(null, new C3659q(this, i11)));
            if (this.f63157W) {
                l.d(C6561p.f80169r, new C6546a(null, new e0(this, i10)));
            }
        }
        if (z10) {
            l.d(C6561p.f80170s, new C6546a(null, new N5.T(this, 11)));
        }
        C2991b1 c2991b1 = this.f63156V;
        if (c2991b1 != null) {
            c2991b1.getClass();
        }
        if (this.f63157W) {
            this.f63163c0.I0(l);
        }
    }

    @Override // p133g1.f
    public final boolean O0(KeyEvent keyEvent) {
        m1 m1Var = this.f63153Q;
        q qVar = this.f63155U;
        x2();
        this.f63169i0.getClass();
        if (W.d(m1Var.d().f61739d) || keyEvent.getKeyCode() != 4 || p133g1.c.j(keyEvent) != 1) {
            return false;
        }
        m1 m1Var2 = qVar.f64740a;
        if (!W.d(m1Var2.d().f61739d)) {
            C2991b1 c2991b1 = m1Var2.f63326b;
            p270n0.c cVar = p270n0.c.MergeIfPossible;
            p213k0.e eVar = m1Var2.f63325a;
            eVar.f61749b.a().b();
            p213k0.a aVar = eVar.f61749b;
            int i10 = (int) (aVar.f61732d & 4294967295L);
            Re.M.g(aVar, i10, i10);
            p213k0.e.a(eVar, c2991b1, true, cVar);
        }
        qVar.v(false);
        qVar.w(p251m0.L.None);
        return true;
    }

    @Override // p291o1.G0
    public final boolean X1() {
        return true;
    }

    @Override // p291o1.A
    public final void f(long j10) {
        this.f63166f0.f(j10);
    }

    @Override // p133g1.f
    public final boolean g1(KeyEvent keyEvent) {
        return this.f63169i0.a(keyEvent, this.f63153Q, this.f63154T, this.f63155U, this.f63170j0, x2(), this.f63157W, this.f63159Y, new C1263s0(this, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        h3.Z1();
        if (((Boolean) this.f63173m0.getValue()).booleanValue()) {
            AbstractC2555v i0Var = (AbstractC2555v) C5567i.a(this, C3010i.f34527a);
            long j10 = ((C2558y) C5567i.a(this, C3010i.f34528b)).f23313a;
            if (!C2558y.c(j10, F3.m.c(1308617531))) {
                i0Var = new V0.i0(j10);
            }
            X0.e.J1(h3, i0Var, 0L, 0L, 0.0f, null, null, 0, 126);
        }
    }

    @Override // p291o1.A
    public final void j(p252m1.A a10) {
        this.f63166f0.j(a10);
    }

    @Override // O0.i.c
    public final void j2() {
        C5574l0.a(this, new Q(this, 11));
        this.f63155U.f64752n = this.f63172l0;
        if (this.f63157W) {
            r2(this.f63163c0);
        }
    }

    @Override // O0.i.c
    public final void k2() {
        u2();
        this.f63155U.f64752n = null;
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f63154T.f63320e.setValue(abstractC5558d0);
        if (this.f63157W) {
            this.f63163c0.m(abstractC5558d0);
        }
    }

    @Override // p291o1.D0
    public final void m1() {
        this.f63164d0.m1();
    }

    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        this.f63164d0.p0(c5058o, enumC5059p, j10);
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        C5574l0.a(this, new Q(this, 11));
    }

    public final void u2() {
        J0 j10 = this.f63171k0;
        if (j10 != null) {
            j10.a(null);
        }
        this.f63171k0 = null;
        i0<Unit> i0Var = this.f63162b0;
        if (i0Var != null) {
            i0Var.h();
        }
    }

    public final void v2() {
        g gVar = this.f63165e0;
        if (gVar != null) {
            this.f63160Z.a(new Q.h(gVar));
            this.f63165e0 = null;
        }
    }

    public final boolean w2() {
        r1 r1Var;
        return ((T0.H) this.f63163c0.f9735X.H()).a() && (r1Var = this.f63167g0) != null && r1Var.b();
    }

    @Override // T0.z
    public final void x1(v vVar) {
        p252m1.A aB;
        q qVar = this.f63155U;
        l1 l1Var = qVar.f64741b;
        p507z1.Q qC = l1Var.c();
        U0.d dVarA = U0.d.f21744e;
        if (qC != null) {
            if (qVar.f64743d) {
                p213k0.b bVarD = qVar.f64740a.d();
                if (W.d(bVarD.f61739d)) {
                    dVarA = qVar.c(qC, bVarD);
                } else {
                    long j10 = bVarD.f61739d;
                    if (!W.d(j10)) {
                        int i10 = (int) (j10 >> 32);
                        C7030s c7030s = qC.f86314b;
                        int iD = c7030s.d(i10);
                        int i11 = (int) (4294967295L & j10);
                        int iD2 = c7030s.d(i11);
                        if (iD == iD2) {
                            float fE = qC.e(i10, true);
                            float fE2 = qC.e(i11, true);
                            dVarA = new U0.d(Math.min(fE, fE2), c7030s.f(iD), Math.max(fE, fE2), c7030s.b(iD2));
                        } else {
                            dVarA = qC.j(W.g(j10), W.f(j10)).a();
                        }
                    }
                }
                p252m1.A aE = l1Var.e();
                if (aE != null) {
                    if (!aE.b()) {
                        aE = null;
                    }
                    if (aE != null && (aB = l1Var.b()) != null) {
                        p252m1.A a10 = aB.b() ? aB : null;
                        if (a10 != null) {
                            dVarA = dVarA.k(a10.N(aE, false).f());
                        }
                    }
                }
            } else {
                dVarA = v.a.f20743a;
            }
        }
        vVar.e(dVarA);
    }

    public final InterfaceC5645a1 x2() {
        InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) C5567i.a(this, C5675o0.f67973p);
        if (interfaceC5645a1 != null) {
            return interfaceC5645a1;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    public final void y2(boolean z10) {
        if (!z10) {
            Boolean bool = this.f63158X.f34374e;
            if (!(bool != null ? bool.booleanValue() : true)) {
                return;
            }
        }
        this.f63171k0 = C1699g.c(f2(), null, null, new e(M.c.a(this), null), 3);
    }
}
