package Qj;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1847w implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16236b;

    /* JADX INFO: renamed from: Qj.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, BR.drawableResId}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16238b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f16240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1833h f16241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public kotlin.jvm.internal.B f16242f;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16237a = obj;
            this.f16238b |= Integer.MIN_VALUE;
            return C1847w.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1847w(InterfaceC1832g interfaceC1832g, p308oi.p pVar) {
        this.f16235a = interfaceC1832g;
        this.f16236b = (p150gi.i) pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (r6 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Qj.w] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [Qj.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [gi.c] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v7, types: [gi.c] */
    /* JADX WARN: Type inference failed for: r6v3, types: [gi.i, oi.p] */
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
    @Override // Qj.InterfaceC1832g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Qj.C1847w.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.w$a r0 = (Qj.C1847w.a) r0
            int r1 = r0.f16238b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16238b = r1
            goto L18
        L13:
            Qj.w$a r0 = new Qj.w$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f16237a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16238b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f16240d
            Rj.w r5 = (Rj.w) r5
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L85
        L2e:
            r6 = move-exception
            goto L89
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.jvm.internal.B r5 = r0.f16242f
            Qj.h r6 = r0.f16241e
            java.lang.Object r2 = r0.f16240d
            Qj.w r2 = (Qj.C1847w) r2
            p020ai.r.b(r7)
            goto L66
        L44:
            p020ai.r.b(r7)
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            r7.f62965a = r4
            Qj.x r2 = new Qj.x
            r2.<init>(r7, r6)
            r0.f16240d = r5
            r0.f16241e = r6
            r0.f16242f = r7
            r0.f16238b = r4
            Qj.g r4 = r5.f16235a
            java.lang.Object r2 = r4.collect(r2, r0)
            if (r2 != r1) goto L64
            goto L84
        L64:
            r2 = r5
            r5 = r7
        L66:
            boolean r5 = r5.f62965a
            if (r5 == 0) goto L8d
            Rj.w r5 = new Rj.w
            ei.e r7 = r0.getContext()
            r5.<init>(r6, r7)
            gi.i r6 = r2.f16236b     // Catch: java.lang.Throwable -> L2e
            r0.f16240d = r5     // Catch: java.lang.Throwable -> L2e
            r7 = 0
            r0.f16241e = r7     // Catch: java.lang.Throwable -> L2e
            r0.f16242f = r7     // Catch: java.lang.Throwable -> L2e
            r0.f16238b = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r6.invoke(r5, r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L85
        L84:
            return r1
        L85:
            r5.releaseIntercepted()
            goto L8d
        L89:
            r5.releaseIntercepted()
            throw r6
        L8d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C1847w.collect(Qj.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
