package p333q3;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.P;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", l = {BR.highlightScale}, m = "invokeSuspend", v = 1)
public final class a extends i implements p<M0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f69353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f69354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u.b f69355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f69356e;

    /* JADX INFO: renamed from: q3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", l = {BR.hometown, BR.horizontalMarginOverride}, m = "invokeSuspend", v = 1)
    public static final class C0810a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Object> f69358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M0<Object> f69359c;

        /* JADX INFO: renamed from: q3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0811a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ M0<T> f69360a;

            public C0811a(M0<T> m10) {
                this.f69360a = m10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                this.f69360a.setValue(t9);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: q3.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", l = {BR.horizontalPadding}, m = "invokeSuspend", v = 1)
        public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f69361a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g<Object> f69362b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ M0<Object> f69363c;

            /* JADX INFO: renamed from: q3.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0812a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ M0<T> f69364a;

                public C0812a(M0<T> m10) {
                    this.f69364a = m10;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(T t9, Continuation<? super Unit> continuation) {
                    this.f69364a.setValue(t9);
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC1832g<Object> interfaceC1832g, M0<Object> m10, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f69362b = interfaceC1832g;
                this.f69363c = m10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f69362b, this.f69363c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f69361a;
                if (i10 == 0) {
                    r.b(obj);
                    C0812a c0812a = new C0812a(this.f69363c);
                    this.f69361a = 1;
                    if (this.f69362b.collect(c0812a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0810a(InterfaceC1832g interfaceC1832g, M0 m10, Continuation continuation) {
            super(2, continuation);
            this.f69358b = interfaceC1832g;
            this.f69359c = m10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0810a(this.f69358b, this.f69359c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0810a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (r5.collect(r7, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        
            if (Nj.C1699g.f(r7, r1, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        
            return r0;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f69357a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                goto L45
            L19:
                p020ai.r.b(r7)
                ei.f r7 = p108ei.f.f57341a
                boolean r1 = r7.equals(r7)
                z0.M0<java.lang.Object> r4 = r6.f69359c
                Qj.g<java.lang.Object> r5 = r6.f69358b
                if (r1 == 0) goto L36
                q3.a$a$a r7 = new q3.a$a$a
                r7.<init>(r4)
                r6.f69357a = r3
                java.lang.Object r6 = r5.collect(r7, r6)
                if (r6 != r0) goto L45
                goto L44
            L36:
                q3.a$a$b r1 = new q3.a$a$b
                r3 = 0
                r1.<init>(r5, r4, r3)
                r6.f69357a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r1, r6)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p333q3.a.C0810a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AbstractC2922u abstractC2922u, AbstractC2922u.b bVar, InterfaceC1832g interfaceC1832g, Continuation continuation) {
        super(2, continuation);
        this.f69354c = abstractC2922u;
        this.f69355d = bVar;
        this.f69356e = interfaceC1832g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.f69354c, this.f69355d, this.f69356e, continuation);
        aVar.f69353b = obj;
        return aVar;
    }

    @Override // p308oi.p
    public final Object invoke(M0<Object> m10, Continuation<? super Unit> continuation) {
        return ((a) create(m10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f69352a;
        if (i10 == 0) {
            r.b(obj);
            C0810a c0810a = new C0810a(this.f69356e, (M0) this.f69353b, null);
            this.f69352a = 1;
            if (P.a(this.f69354c, this.f69355d, c0810a, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
