package com.apple.android.music.common.activity;

import Nj.C1699g;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.Z;
import Qj.k0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import Qj.t0;
import Qj.u0;
import Uj.C2505d;
import com.apple.android.music.common.v0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f41212a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1832g<v0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n0 f41213a;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0498a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f41214a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.common.activity.FavoritingHelper$special$$inlined$map$1$2", f = "FavoritingHelper.kt", l = {50}, m = "emit")
            public static final class C0499a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f41215a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f41216b;

                public C0499a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f41215a = obj;
                    this.f41216b |= Integer.MIN_VALUE;
                    return C0498a.this.emit(null, this);
                }
            }

            public C0498a(InterfaceC1833h interfaceC1833h) {
                this.f41214a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0499a c0499a;
                if (continuation instanceof C0499a) {
                    c0499a = (C0499a) continuation;
                    int i10 = c0499a.f41216b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0499a.f41216b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0499a = new C0499a(continuation);
                    }
                } else {
                    c0499a = new C0499a(continuation);
                }
                Object obj2 = c0499a.f41215a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0499a.f41216b;
                if (i11 == 0) {
                    p020ai.r.b(obj2);
                    v0 v0Var = ((P9.c) obj).f15329a;
                    c0499a.f41216b = 1;
                    if (this.f41214a.emit(v0Var, c0499a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public a(n0 n0Var) {
            this.f41213a = n0Var;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super v0> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f41213a.collect(new C0498a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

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
    static {
        C2505d c2505dA = Nj.H.a(ei.e.a.C0675a.c(Gj.p.c(), Y.f13596a));
        P9.f.f15333a.getClass();
        a aVar = new a(P9.f.l);
        E5.c cVar = u0.a.f16218a;
        t0 t0VarA = Z.a(aVar, 0);
        o0 o0VarA = q0.a(0, t0VarA.f16212b, t0VarA.f16213c);
        Uj.y yVar = q0.f16186a;
        f41212a = new k0(o0VarA, C1699g.b(c2505dA, t0VarA.f16214d, cVar.equals(cVar) ? Nj.I.DEFAULT : Nj.I.UNDISPATCHED, new Qj.Y(cVar, t0VarA.f16211a, o0VarA, yVar, null)));
    }
}
