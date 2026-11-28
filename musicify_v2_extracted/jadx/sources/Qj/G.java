package Qj;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f15959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<T> f15960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15961c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public G f15962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f15963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f15964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ G<T> f15965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15966e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(G<? super T> g10, Continuation<? super a> continuation) {
            super(continuation);
            this.f15965d = g10;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15964c = obj;
            this.f15966e |= Integer.MIN_VALUE;
            return this.f15965d.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public G(kotlin.jvm.internal.B b10, InterfaceC1833h<? super T> interfaceC1833h, p308oi.p<? super T, ? super Continuation<? super Boolean>, ? extends Object> pVar) {
        this.f15959a = b10;
        this.f15960b = interfaceC1833h;
        this.f15961c = (p150gi.i) pVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r6.f15960b.emit(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r6.f15960b.emit(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Type inference failed for: r8v4, types: [gi.i, oi.p] */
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
    @Override // Qj.InterfaceC1833h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Qj.G.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.G$a r0 = (Qj.G.a) r0
            int r1 = r0.f15966e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15966e = r1
            goto L18
        L13:
            Qj.G$a r0 = new Qj.G$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f15964c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15966e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r8)
            goto L83
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r7 = r0.f15963b
            Qj.G r6 = r0.f15962a
            p020ai.r.b(r8)
            goto L67
        L3d:
            p020ai.r.b(r8)
            goto L55
        L41:
            p020ai.r.b(r8)
            kotlin.jvm.internal.B r8 = r6.f15959a
            boolean r8 = r8.f62965a
            if (r8 == 0) goto L58
            r0.f15966e = r5
            Qj.h<T> r6 = r6.f15960b
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L55
            goto L82
        L55:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L58:
            r0.f15962a = r6
            r0.f15963b = r7
            r0.f15966e = r4
            gi.i r8 = r6.f15961c
            java.lang.Object r8 = r8.invoke(r7, r0)
            if (r8 != r1) goto L67
            goto L82
        L67:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L86
            kotlin.jvm.internal.B r8 = r6.f15959a
            r8.f62965a = r5
            r8 = 0
            r0.f15962a = r8
            r0.f15963b = r8
            r0.f15966e = r3
            Qj.h<T> r6 = r6.f15960b
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L86:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.G.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
