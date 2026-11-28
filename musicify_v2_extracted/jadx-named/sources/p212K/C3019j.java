package p212K;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4219i0;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3019j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3022k f9812a;

    /* JADX INFO: renamed from: K.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", m24904f = "AndroidOverscroll.android.kt", m24905l = {783, 787}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9813a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f9814b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3022k f9815c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3022k c3022k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9815c = c3022k;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f9815c, continuation);
            aVar.f9814b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r12.f9813a
                r2 = 0
                r3 = 2
                r4 = 1
                K.k r5 = r12.f9815c
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                java.lang.Object r1 = r12.f9814b
                i1.c r1 = (p683i1.InterfaceC19060c) r1
                ai.C8541r.m11034b(r13)
                goto L51
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.f9814b
                i1.c r1 = (p683i1.InterfaceC19060c) r1
                ai.C8541r.m11034b(r13)
                goto L3a
            L27:
                ai.C8541r.m11034b(r13)
                java.lang.Object r13 = r12.f9814b
                r1 = r13
                i1.c r1 = (p683i1.InterfaceC19060c) r1
                r12.f9814b = r1
                r12.f9813a = r4
                java.lang.Object r13 = p293O.C4235n1.m6397c(r1, r2, r12, r3)
                if (r13 != r0) goto L3a
                goto L50
            L3a:
                i1.x r13 = (p683i1.C19081x) r13
                long r6 = r13.f61093a
                r5.f9830h = r6
                long r6 = r13.f61095c
                r5.f9824b = r6
            L44:
                r12.f9814b = r1
                r12.f9813a = r3
                i1.p r13 = p683i1.EnumC19073p.Main
                java.lang.Object r13 = r1.mo25269H1(r13, r12)
                if (r13 != r0) goto L51
            L50:
                return r0
            L51:
                i1.o r13 = (p683i1.C19072o) r13
                java.lang.Object r13 = r13.f61080a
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
                i1.x r10 = (p683i1.C19081x) r10
                boolean r10 = r10.f61096d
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
                i1.x r8 = (p683i1.C19081x) r8
                long r8 = r8.f61093a
                long r10 = r5.f9830h
                boolean r8 = p683i1.C19080w.m25295a(r8, r10)
                if (r8 == 0) goto L92
                goto L96
            L92:
                int r7 = r7 + 1
                goto L7e
            L95:
                r6 = r2
            L96:
                i1.x r6 = (p683i1.C19081x) r6
                if (r6 != 0) goto La1
                java.lang.Object r13 = bi.C10083v.m14448d0(r4)
                r6 = r13
                i1.x r6 = (p683i1.C19081x) r6
            La1:
                if (r6 == 0) goto Lab
                long r7 = r6.f61093a
                r5.f9830h = r7
                long r6 = r6.f61095c
                r5.f9824b = r6
            Lab:
                boolean r13 = r4.isEmpty()
                if (r13 == 0) goto L44
                r12 = -1
                r5.f9830h = r12
                kotlin.Unit r12 = kotlin.Unit.f64582a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: p212K.C3019j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C3019j(C3022k c3022k) {
        this.f9812a = c3022k;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new a(this.f9812a, null), continuation);
        return objM6373b == EnumC18475a.COROUTINE_SUSPENDED ? objM6373b : Unit.f64582a;
    }
}
