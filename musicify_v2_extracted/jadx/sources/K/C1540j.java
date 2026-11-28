package K;

import O.C1755i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: renamed from: K.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1540j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1542k f9700a;

    /* JADX INFO: renamed from: K.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", l = {783, 787}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f9702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1542k f9703c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1542k c1542k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9703c = c1542k;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f9703c, continuation);
            aVar.f9702b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0080  */
        /* JADX WARN: Code duplicated, block: B:28:0x0092 A[LOOP:1: B:24:0x007e->B:28:0x0092, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:30:0x0096 BREAK  A[LOOP:1: B:24:0x007e->B:28:0x0092], SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004e -> B:17:0x0051). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f9701a
                r2 = 0
                r3 = 2
                r4 = 1
                K.k r5 = r12.f9703c
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                java.lang.Object r1 = r12.f9702b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r13)
                goto L51
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.f9702b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r13)
                goto L3a
            L27:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f9702b
                r1 = r13
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                r12.f9702b = r1
                r12.f9701a = r4
                java.lang.Object r13 = O.n1.c(r1, r2, r12, r3)
                if (r13 != r0) goto L3a
                goto L50
            L3a:
                i1.x r13 = (p173i1.x) r13
                long r6 = r13.f59531a
                r5.f9718h = r6
                long r6 = r13.f59533c
                r5.f9712b = r6
            L44:
                r12.f9702b = r1
                r12.f9701a = r3
                i1.p r13 = p173i1.EnumC5059p.Main
                java.lang.Object r13 = r1.H1(r13, r12)
                if (r13 != r0) goto L51
            L50:
                return r0
            L51:
                i1.o r13 = (p173i1.C5058o) r13
                java.lang.Object r13 = r13.f59518a
                java.util.ArrayList r4 = new java.util.ArrayList
                int r6 = r13.size()
                r4.<init>(r6)
                r6 = r13
                java.util.Collection r6 = (java.util.Collection) r6
                int r6 = r6.size()
                r7 = 0
                r8 = r7
            L67:
                if (r8 >= r6) goto L7a
                java.lang.Object r9 = r13.get(r8)
                r10 = r9
                i1.x r10 = (p173i1.x) r10
                boolean r10 = r10.f59534d
                if (r10 == 0) goto L77
                r4.add(r9)
            L77:
                int r8 = r8 + 1
                goto L67
            L7a:
                int r13 = r4.size()
            L7e:
                if (r7 >= r13) goto L95
                java.lang.Object r6 = r4.get(r7)
                r8 = r6
                i1.x r8 = (p173i1.x) r8
                long r8 = r8.f59531a
                long r10 = r5.f9718h
                boolean r8 = p173i1.w.a(r8, r10)
                if (r8 == 0) goto L92
                goto L96
            L92:
                int r7 = r7 + 1
                goto L7e
            L95:
                r6 = r2
            L96:
                i1.x r6 = (p173i1.x) r6
                if (r6 != 0) goto La1
                java.lang.Object r13 = p042bi.v.d0(r4)
                r6 = r13
                i1.x r6 = (p173i1.x) r6
            La1:
                if (r6 == 0) goto Lab
                long r7 = r6.f59531a
                r5.f9718h = r7
                long r6 = r6.f59533c
                r5.f9712b = r6
            Lab:
                boolean r13 = r4.isEmpty()
                if (r13 == 0) goto L44
                r12 = -1
                r5.f9718h = r12
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: K.C1540j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C1540j(C1542k c1542k) {
        this.f9700a = c1542k;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Object objB = C1755i0.b(e10, new a(this.f9700a, null), continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }
}
