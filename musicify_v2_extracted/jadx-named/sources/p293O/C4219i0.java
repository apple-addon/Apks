package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p625ei.InterfaceC18310e;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4219i0 {

    /* JADX INFO: renamed from: O.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", m24904f = "ForEachGesture.kt", m24905l = {102, 105, 110}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14208a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14209b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC18310e f14210c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC18780h f14211d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC18310e interfaceC18310e, InterfaceC21237p<? super InterfaceC19060c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14210c = interfaceC18310e;
            this.f14211d = (AbstractC18780h) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.h, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f14210c, this.f14211d, continuation);
            aVar.f14209b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ?? r10;
            ?? r11;
            ?? r12;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r13 = this.f14208a;
            InterfaceC18310e interfaceC18310e = this.f14210c;
            try {
                if (r13 == 0) {
                    C8541r.m11034b(obj);
                    r10 = (InterfaceC19060c) this.f14209b;
                    if (C4130u0.m6269m(interfaceC18310e)) {
                        return Unit.f64582a;
                    }
                    r11 = this.f14211d;
                    this.f14209b = r10;
                    this.f14208a = 1;
                    if (r11.invoke(r10, this) != enumC18475a) {
                        r13 = r10;
                        this.f14209b = r13;
                        this.f14208a = 2;
                        Object objM6372a = C4219i0.m6372a(r13, EnumC19073p.Final, this);
                        r12 = r13;
                    }
                    return enumC18475a;
                }
                if (r13 == 1) {
                    InterfaceC19060c interfaceC19060c = (InterfaceC19060c) this.f14209b;
                    C8541r.m11034b(obj);
                    r13 = interfaceC19060c;
                    this.f14209b = r13;
                    this.f14208a = 2;
                    Object objM6372a2 = C4219i0.m6372a(r13, EnumC19073p.Final, this);
                    r12 = r13;
                } else if (r13 == 2) {
                    InterfaceC19060c interfaceC19060c2 = (InterfaceC19060c) this.f14209b;
                    C8541r.m11034b(obj);
                    r12 = interfaceC19060c2;
                } else {
                    if (r13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC19060c interfaceC19060c3 = (InterfaceC19060c) this.f14209b;
                    C8541r.m11034b(obj);
                    r12 = interfaceC19060c3;
                }
            } catch (CancellationException e10) {
                e = e10;
                if (!C4130u0.m6269m(interfaceC18310e)) {
                    throw e;
                }
                this.f14209b = r13;
                this.f14208a = 3;
                Object objM6372a3 = C4219i0.m6372a(r13, EnumC19073p.Final, this);
                r12 = r13;
            }
            r10 = r12;
            if (C4130u0.m6269m(interfaceC18310e)) {
                return Unit.f64582a;
            }
            r11 = this.f14211d;
            this.f14209b = r10;
            this.f14208a = 1;
            if (r11.invoke(r10, this) != enumC18475a) {
                r13 = r10;
                this.f14209b = r13;
                this.f14208a = 2;
                Object objM6372a4 = C4219i0.m6372a(r13, EnumC19073p.Final, this);
                r12 = r13;
            }
            return enumC18475a;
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
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m6372a(p683i1.InterfaceC19060c r8, p683i1.EnumC19073p r9, gi.AbstractC18773a r10) {
        /*
            boolean r0 = r10 instanceof p293O.C4216h0
            if (r0 == 0) goto L13
            r0 = r10
            O.h0 r0 = (p293O.C4216h0) r0
            int r1 = r0.f14187d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14187d = r1
            goto L18
        L13:
            O.h0 r0 = new O.h0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f14186c
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f14187d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            i1.p r8 = r0.f14185b
            i1.c r9 = r0.f14184a
            ai.C8541r.m11034b(r10)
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
            ai.C8541r.m11034b(r10)
            i1.o r10 = r8.mo25271R0()
            java.lang.Object r10 = r10.f61080a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L48:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p683i1.C19081x) r6
            boolean r6 = r6.f61096d
            if (r6 == 0) goto L7d
        L54:
            r0.f14184a = r8
            r0.f14185b = r9
            r0.f14187d = r3
            java.lang.Object r10 = r8.mo25269H1(r9, r0)
            if (r10 != r1) goto L61
            return r1
        L61:
            i1.o r10 = (p683i1.C19072o) r10
            java.lang.Object r10 = r10.f61080a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L6d:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p683i1.C19081x) r6
            boolean r6 = r6.f61096d
            if (r6 == 0) goto L7a
            goto L54
        L7a:
            int r5 = r5 + 1
            goto L6d
        L7d:
            int r5 = r5 + 1
            goto L48
        L80:
            kotlin.Unit r8 = kotlin.Unit.f64582a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4219i0.m6372a(i1.c, i1.p, gi.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static final Object m6373b(InterfaceC19043E interfaceC19043E, InterfaceC21237p<? super InterfaceC19060c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        Object objMo25258F0 = interfaceC19043E.mo25258F0(new a(continuation.getContext(), interfaceC21237p, null), continuation);
        return objMo25258F0 == EnumC18475a.COROUTINE_SUSPENDED ? objMo25258F0 : Unit.f64582a;
    }
}
