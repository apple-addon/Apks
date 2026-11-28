package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", l = {53, 59, 61, 61}, m = "invokeSuspend")
public final class v0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0 f21122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21124e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v0(r0 r0Var, int i10, p308oi.l<? super Continuation<? super Unit>, ? extends Object> lVar, Continuation<? super v0> continuation) {
        super(2, continuation);
        this.f21122c = r0Var;
        this.f21123d = i10;
        this.f21124e = (p150gi.i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        v0 v0Var = new v0(this.f21122c, this.f21123d, this.f21124e, continuation);
        v0Var.f21121b = obj;
        return v0Var;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((v0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r8 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T4.r0$b] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T4.v0, gi.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T4.v0, gi.c] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r9v14, types: [T4.r0$b] */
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
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f21120a
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            T4.r0 r6 = r8.f21122c
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            java.lang.Object r8 = r8.f21121b
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            p020ai.r.b(r9)
            goto L94
        L25:
            p020ai.r.b(r9)
            goto L95
        L2a:
            java.lang.Object r1 = r8.f21121b
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L32
            goto L78
        L32:
            r9 = move-exception
            goto L86
        L34:
            java.lang.Object r1 = r8.f21121b
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            p020ai.r.b(r9)
            goto L63
        L3c:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f21121b
            Nj.G r9 = (Nj.G) r9
            ei.e r9 = r9.getCoroutineContext()
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r9 = r9.get(r1)
            if (r9 == 0) goto L98
            Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
            T4.r0$b r1 = r6.f21060a
            r8.f21121b = r9
            r8.f21120a = r5
            int r5 = r8.f21123d
            java.lang.Object r1 = r1.b(r5, r9, r8)
            if (r1 != r0) goto L60
            goto L92
        L60:
            r7 = r1
            r1 = r9
            r9 = r7
        L63:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L95
            gi.i r9 = r8.f21124e     // Catch: java.lang.Throwable -> L32
            r8.f21121b = r1     // Catch: java.lang.Throwable -> L32
            r8.f21120a = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
            if (r9 != r0) goto L78
            goto L92
        L78:
            T4.r0$b r9 = r6.f21060a
            r2 = 0
            r8.f21121b = r2
            r8.f21120a = r3
            java.lang.Object r8 = r9.a(r1, r8)
            if (r8 != r0) goto L95
            goto L92
        L86:
            T4.r0$b r3 = r6.f21060a
            r8.f21121b = r9
            r8.f21120a = r2
            java.lang.Object r8 = r3.a(r1, r8)
            if (r8 != r0) goto L93
        L92:
            return r0
        L93:
            r8 = r9
        L94:
            throw r8
        L95:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L98:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Internal error. coroutineScope should've created a job."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
