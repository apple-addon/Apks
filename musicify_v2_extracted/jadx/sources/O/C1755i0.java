package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: renamed from: O.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1755i0 {

    /* JADX INFO: renamed from: O.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", l = {102, 105, 110}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f14033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p108ei.e f14034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.h f14035d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p108ei.e eVar, p308oi.p<? super InterfaceC5046c, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14034c = eVar;
            this.f14035d = (p150gi.h) pVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.h, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f14034c, this.f14035d, continuation);
            aVar.f14033b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:38|21|(2:24|25)|34) */
        /* JADX WARN: Code duplicated, block: B:24:0x004e  */
        /* JADX WARN: Code duplicated, block: B:32:0x0066  */
        /* JADX WARN: Code duplicated, block: B:35:0x0073  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:38:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
        
            r1 = r9;
            r9 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [i1.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v3, types: [i1.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7, types: [gi.h, oi.p] */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v9 */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0059 -> B:12:0x0028). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0070 -> B:12:0x0028). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f14032a
                ei.e r2 = r8.f14034c
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L34
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)
                goto L28
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L21:
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            L28:
                r9 = r1
                goto L3b
            L2a:
                r9 = move-exception
                goto L60
            L2c:
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
                goto L4f
            L34:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f14033b
                i1.c r9 = (p173i1.InterfaceC5046c) r9
            L3b:
                boolean r1 = Nj.C1727u0.m(r2)
                if (r1 == 0) goto L74
                gi.h r1 = r8.f14035d     // Catch: java.util.concurrent.CancellationException -> L5c
                r8.f14033b = r9     // Catch: java.util.concurrent.CancellationException -> L5c
                r8.f14032a = r5     // Catch: java.util.concurrent.CancellationException -> L5c
                java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5c
                if (r1 != r0) goto L4e
                goto L72
            L4e:
                r1 = r9
            L4f:
                r8.f14033b = r1     // Catch: java.util.concurrent.CancellationException -> L2a
                r8.f14032a = r4     // Catch: java.util.concurrent.CancellationException -> L2a
                i1.p r9 = p173i1.EnumC5059p.Final     // Catch: java.util.concurrent.CancellationException -> L2a
                java.lang.Object r9 = O.C1755i0.a(r1, r9, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
                if (r9 != r0) goto L28
                goto L72
            L5c:
                r1 = move-exception
                r7 = r1
                r1 = r9
                r9 = r7
            L60:
                boolean r6 = Nj.C1727u0.m(r2)
                if (r6 == 0) goto L73
                r8.f14033b = r1
                r8.f14032a = r3
                i1.p r9 = p173i1.EnumC5059p.Final
                java.lang.Object r9 = O.C1755i0.a(r1, r9, r8)
                if (r9 != r0) goto L28
            L72:
                return r0
            L73:
                throw r9
            L74:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: O.C1755i0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a A[LOOP:0: B:22:0x006d->B:26:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[EDGE_INSN: B:31:0x0054->B:18:0x0054 BREAK  A[LOOP:0: B:22:0x006d->B:26:0x007a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005e -> B:21:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(p173i1.InterfaceC5046c r8, p173i1.EnumC5059p r9, p150gi.a r10) {
        /*
            boolean r0 = r10 instanceof O.C1753h0
            if (r0 == 0) goto L13
            r0 = r10
            O.h0 r0 = (O.C1753h0) r0
            int r1 = r0.f14011d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14011d = r1
            goto L18
        L13:
            O.h0 r0 = new O.h0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f14010c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14011d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            i1.p r8 = r0.f14009b
            i1.c r9 = r0.f14008a
            p020ai.r.b(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L61
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p020ai.r.b(r10)
            i1.o r10 = r8.R0()
            java.lang.Object r10 = r10.f59518a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L48:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L7d
        L54:
            r0.f14008a = r8
            r0.f14009b = r9
            r0.f14011d = r3
            java.lang.Object r10 = r8.H1(r9, r0)
            if (r10 != r1) goto L61
            return r1
        L61:
            i1.o r10 = (p173i1.C5058o) r10
            java.lang.Object r10 = r10.f59518a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L6d:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L7a
            goto L54
        L7a:
            int r5 = r5 + 1
            goto L6d
        L7d:
            int r5 = r5 + 1
            goto L48
        L80:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: O.C1755i0.a(i1.c, i1.p, gi.a):java.lang.Object");
    }

    public static final Object b(p173i1.E e10, p308oi.p<? super InterfaceC5046c, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        Object objF0 = e10.F0(new a(continuation.getContext(), pVar, null), continuation);
        return objF0 == p129fi.a.COROUTINE_SUSPENDED ? objF0 : Unit.f62964a;
    }
}
