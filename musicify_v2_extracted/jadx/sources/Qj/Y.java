package Qj;

import Rj.AbstractC2044b;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {BR.isCollaborative, BR.isDescriptionEnabled, BR.isDescriptionVisible, BR.isExpanded}, m = "invokeSuspend")
public final class Y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f16044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f16045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC2044b f16046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f16047e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f16048a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f16048a = ((Number) obj).intValue();
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return ((a) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(this.f16048a > 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {BR.isExplicit}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<s0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Object> f16051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AbstractC2044b f16052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f16053e;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16054a;

            static {
                int[] iArr = new int[s0.values().length];
                try {
                    iArr[s0.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[s0.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[s0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16054a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC1832g<Object> interfaceC1832g, i0<Object> i0Var, Object obj, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16051c = interfaceC1832g;
            this.f16052d = (AbstractC2044b) i0Var;
            this.f16053e = obj;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [Qj.i0, Rj.b] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16051c, this.f16052d, this.f16053e, continuation);
            bVar.f16050b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(s0 s0Var, Continuation<? super Unit> continuation) {
            return ((b) create(s0Var, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [Qj.h, Qj.i0, Rj.b] */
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
            int i10 = this.f16049a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                int i11 = a.f16054a[((s0) this.f16050b).ordinal()];
                ?? r10 = this.f16052d;
                if (i11 == 1) {
                    this.f16049a = 1;
                    if (this.f16051c.collect(r10, this) == aVar) {
                        return aVar;
                    }
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        throw new p020ai.n();
                    }
                    Uj.y yVar = q0.f16186a;
                    Object obj2 = this.f16053e;
                    if (obj2 == yVar) {
                        r10.h();
                    } else {
                        r10.a(obj2);
                    }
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
    public Y(u0 u0Var, InterfaceC1832g<Object> interfaceC1832g, i0<Object> i0Var, Object obj, Continuation<? super Y> continuation) {
        super(2, continuation);
        this.f16044b = u0Var;
        this.f16045c = interfaceC1832g;
        this.f16046d = (AbstractC2044b) i0Var;
        this.f16047e = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [Qj.i0, Rj.b] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Y(this.f16044b, this.f16045c, this.f16046d, this.f16047e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r6.collect(r2, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r6.collect(r2, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (com.apple.android.music.library3.Q0.k(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [Qj.h, Qj.i0, Rj.b] */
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
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f16043a
            Rj.b r2 = r8.f16046d
            r3 = 4
            r4 = 3
            r5 = 1
            Qj.g<java.lang.Object> r6 = r8.f16045c
            r7 = 2
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r7) goto L1f
            if (r1 == r4) goto L23
            if (r1 != r3) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            p020ai.r.b(r9)
            goto L50
        L23:
            p020ai.r.b(r9)
            goto L75
        L27:
            p020ai.r.b(r9)
            E5.c r9 = Qj.u0.a.f16218a
            Qj.u0 r1 = r8.f16044b
            if (r1 != r9) goto L39
            r8.f16043a = r5
            java.lang.Object r8 = r6.collect(r2, r8)
            if (r8 != r0) goto L75
            goto L74
        L39:
            Qj.v0 r9 = Qj.u0.a.f16219b
            r5 = 0
            if (r1 != r9) goto L59
            Rj.A r9 = r2.b()
            Qj.Y$a r1 = new Qj.Y$a
            r1.<init>(r7, r5)
            r8.f16043a = r7
            java.lang.Object r9 = com.apple.android.music.library3.Q0.w(r9, r1, r8)
            if (r9 != r0) goto L50
            goto L74
        L50:
            r8.f16043a = r4
            java.lang.Object r8 = r6.collect(r2, r8)
            if (r8 != r0) goto L75
            goto L74
        L59:
            Rj.A r9 = r2.b()
            Qj.g r9 = r1.b(r9)
            Qj.g r9 = com.apple.android.music.library3.Q0.o(r9)
            Qj.Y$b r1 = new Qj.Y$b
            java.lang.Object r4 = r8.f16047e
            r1.<init>(r6, r2, r4, r5)
            r8.f16043a = r3
            java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r9, r1, r8)
            if (r8 != r0) goto L75
        L74:
            return r0
        L75:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.Y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
