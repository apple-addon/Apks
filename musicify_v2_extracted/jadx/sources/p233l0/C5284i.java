package p233l0;

import Ba.C0966i;
import E1.C1058q;
import M.a;
import Nj.C1699g;
import Nj.G;
import Nj.I;
import Qj.InterfaceC1833h;
import Qj.i0;
import S.C2064g0;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p213k0.b;
import p308oi.p;
import p312p1.P0;
import p312p1.U0;
import p312p1.p1;
import p507z1.W;

/* JADX INFO: renamed from: l0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", l = {127}, m = "invokeSuspend", v = 1)
public final class C5284i extends i implements p<G, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f63244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0<Unit> f63245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f63246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f63247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5298p f63248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U0 f63249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1058q f63250h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ M.a f63251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b1.e.a.C0750a f63252k;
    public final /* synthetic */ C0966i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p1 f63253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C2064g0 f63254y;

    /* JADX INFO: renamed from: l0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", l = {89}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m1 f63256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C5298p f63257c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m1 m1Var, C5298p c5298p, Continuation continuation) {
            super(2, continuation);
            this.f63256b = m1Var;
            this.f63257c = c5298p;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f63256b, this.f63257c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [l0.h] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63255a;
            if (i10 == 0) {
                r.b(obj);
                final C5298p c5298p = this.f63257c;
                ?? r10 = new k0.e.a() { // from class: l0.h
                    @Override // k0.e.a
                    public final void a(b bVar, b bVar2, boolean z10) {
                        long j10 = bVar.f61739d;
                        long j11 = bVar2.f61739d;
                        C5298p c5298p2 = c5298p;
                        if (z10) {
                            c5298p2.a().restartInput(c5298p2.f63351a);
                            return;
                        }
                        boolean zC = W.c(j10, j11);
                        W w = bVar2.f61740e;
                        if (zC && l.c(bVar.f61740e, w)) {
                            return;
                        }
                        c5298p2.a().updateSelection(c5298p2.f63351a, W.g(j11), W.f(j11), w != null ? W.g(w.f86329a) : -1, w != null ? W.f(w.f86329a) : -1);
                    }
                };
                this.f63255a = 1;
                if (this.f63256b.b(r10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new h();
        }
    }

    /* JADX INFO: renamed from: l0.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", f = "AndroidTextInputSession.android.kt", l = {114, 115}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i0<Unit> f63259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C5298p f63260c;

        /* JADX INFO: renamed from: l0.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C5298p f63261a;

            public a(C5298p c5298p) {
                this.f63261a = c5298p;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f63261a.b();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(i0 i0Var, C5298p c5298p, Continuation continuation) {
            super(2, continuation);
            this.f63259b = i0Var;
            this.f63260c = c5298p;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f63259b, this.f63260c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r4.f63259b.collect(r5, r4) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f63258a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 == r2) goto L14
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L14:
                p020ai.r.b(r5)
                goto L41
            L18:
                p020ai.r.b(r5)
                goto L2f
            L1c:
                p020ai.r.b(r5)
                I.W0 r5 = new I.W0
                r1 = 8
                r5.<init>(r1)
                r4.f63258a = r3
                java.lang.Object r5 = p506z0.C6987m0.b(r5, r4)
                if (r5 != r0) goto L2f
                goto L40
            L2f:
                l0.i$b$a r5 = new l0.i$b$a
                l0.p r1 = r4.f63260c
                r5.<init>(r1)
                r4.f63258a = r2
                Qj.i0<kotlin.Unit> r1 = r4.f63259b
                java.lang.Object r4 = r1.collect(r5, r4)
                if (r4 != r0) goto L41
            L40:
                return r0
            L41:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p233l0.C5284i.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: l0.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E f63262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m1 f63263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C5298p f63264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b1.e.a.C0750a f63265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ M.a f63266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ B f63267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ l1 f63268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C0966i f63269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ p1 f63270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ C2064g0 f63271j;

        public c(E e10, m1 m1Var, C5298p c5298p, b1.e.a.C0750a c0750a, M.a aVar, B b10, l1 l1Var, C0966i c0966i, p1 p1Var, C2064g0 c2064g0) {
            this.f63263b = m1Var;
            this.f63264c = c5298p;
            this.f63265d = c0750a;
            this.f63266e = aVar;
            this.f63267f = b10;
            this.f63268g = l1Var;
            this.f63269h = c0966i;
            this.f63270i = p1Var;
            this.f63271j = c2064g0;
            this.f63262a = e10;
        }

        public final void a(p308oi.l<? super p213k0.a, Unit> lVar) {
            E e10 = this.f63262a;
            e10.a();
            e10.f63030c.e(lVar);
            e10.b();
        }

        public final long b(long j10) {
            return this.f63262a.f63028a.e(j10);
        }

        public final long c(long j10) {
            return this.f63262a.f63028a.f(j10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5284i(i0 i0Var, m1 m1Var, l1 l1Var, C5298p c5298p, U0 u9, C1058q c1058q, M.a aVar, b1.e.a.C0750a c0750a, C0966i c0966i, p1 p1Var, C2064g0 c2064g0, Continuation continuation) {
        super(2, continuation);
        this.f63245c = i0Var;
        this.f63246d = m1Var;
        this.f63247e = l1Var;
        this.f63248f = c5298p;
        this.f63249g = u9;
        this.f63250h = c1058q;
        this.f63251j = aVar;
        this.f63252k = c0750a;
        this.l = c0966i;
        this.f63253x = p1Var;
        this.f63254y = c2064g0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5284i c5284i = new C5284i(this.f63245c, this.f63246d, this.f63247e, this.f63248f, this.f63249g, this.f63250h, this.f63251j, this.f63252k, this.l, this.f63253x, this.f63254y, continuation);
        c5284i.f63244b = obj;
        return c5284i;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<?> continuation) {
        return ((C5284i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f63243a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f63244b;
            I i11 = I.UNDISPATCHED;
            m1 m1Var = this.f63246d;
            C5298p c5298p = this.f63248f;
            C1699g.c(g10, null, i11, new a(m1Var, c5298p, null), 1);
            i0<Unit> i0Var = this.f63245c;
            if (i0Var != null) {
                C1699g.c(g10, null, null, new b(i0Var, c5298p, null), 3);
            }
            final B b10 = new B(m1Var, this.f63247e, c5298p, g10);
            final p1 p1Var = this.f63253x;
            final C2064g0 c2064g0 = this.f63254y;
            final m1 m1Var2 = this.f63246d;
            final C1058q c1058q = this.f63250h;
            final M.a aVar2 = this.f63251j;
            final C5298p c5298p2 = this.f63248f;
            final b1.e.a.C0750a c0750a = this.f63252k;
            final l1 l1Var = this.f63247e;
            final C0966i c0966i = this.l;
            P0 p8 = new P0() { // from class: l0.g
                @Override // p312p1.P0
                public final InputConnection a(EditorInfo editorInfo) {
                    m1 m1Var3 = m1Var2;
                    E e10 = new E(m1Var3);
                    B b11 = b10;
                    p1 p1Var2 = p1Var;
                    C2064g0 c2064g1 = c2064g0;
                    C5298p c5298p3 = c5298p2;
                    b1.e.a.C0750a c0750a2 = c0750a;
                    a aVar3 = aVar2;
                    C5284i.c cVar = new C5284i.c(e10, m1Var3, c5298p3, c0750a2, aVar3, b11, l1Var, c0966i, p1Var2, c2064g1);
                    G.a(editorInfo, m1Var3.d(), m1Var3.d().f61739d, c1058q, aVar3 != null ? C5286j.f63301a : null);
                    return new K0(cVar, editorInfo);
                }
            };
            this.f63243a = 1;
            if (this.f63249g.a(p8, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
