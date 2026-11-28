package p233l0;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C extends i implements p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f63007b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", l = {72, 77, 79, 81}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1721r0 f63009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ D f63010c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1721r0 interfaceC1721r0, D d10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f63009b = interfaceC1721r0;
            this.f63010c = d10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f63009b, this.f63010c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0063  */
        /* JADX WARN: Code duplicated, block: B:33:0x0064 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:8:0x0019, B:36:0x0072, B:30:0x005b, B:33:0x0064, B:14:0x0027, B:15:0x002b, B:28:0x0055, B:29:0x005a, B:23:0x0043, B:25:0x004c), top: B:40:0x000f }] */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
        
            if (Nj.S.b(500, r11) == r0) goto L35;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x006f -> B:36:0x0072). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f63008a
                r2 = 0
                r3 = 500(0x1f4, double:2.47E-321)
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 4
                r7 = 3
                r8 = 2
                r9 = 1
                l0.D r10 = r11.f63010c
                if (r1 == 0) goto L33
                if (r1 == r9) goto L2f
                if (r1 == r8) goto L2b
                if (r1 == r7) goto L27
                if (r1 != r6) goto L1f
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L72
            L1d:
                r11 = move-exception
                goto L78
            L1f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L27:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L64
            L2b:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L55
            L2f:
                p020ai.r.b(r12)
                goto L43
            L33:
                p020ai.r.b(r12)
                Nj.r0 r12 = r11.f63009b
                if (r12 == 0) goto L43
                r11.f63008a = r9
                java.lang.Object r12 = Nj.C1727u0.g(r12, r11)
                if (r12 != r0) goto L43
                goto L71
            L43:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r5)     // Catch: java.lang.Throwable -> L1d
                boolean r12 = r10.f63023a     // Catch: java.lang.Throwable -> L1d
                if (r12 != 0) goto L5b
                r11.f63008a = r8     // Catch: java.lang.Throwable -> L1d
                fi.a r11 = Nj.S.a(r11)     // Catch: java.lang.Throwable -> L1d
                if (r11 != r0) goto L55
                goto L71
            L55:
                ai.h r11 = new ai.h     // Catch: java.lang.Throwable -> L1d
                r11.<init>()     // Catch: java.lang.Throwable -> L1d
                throw r11     // Catch: java.lang.Throwable -> L1d
            L5b:
                r11.f63008a = r7     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r12 = Nj.S.b(r3, r11)     // Catch: java.lang.Throwable -> L1d
                if (r12 != r0) goto L64
                goto L71
            L64:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r2)     // Catch: java.lang.Throwable -> L1d
                r11.f63008a = r6     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r12 = Nj.S.b(r3, r11)     // Catch: java.lang.Throwable -> L1d
                if (r12 != r0) goto L72
            L71:
                return r0
            L72:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r5)     // Catch: java.lang.Throwable -> L1d
                goto L5b
            L78:
                z0.z0 r12 = r10.f63025c
                r12.o(r2)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: l0.C.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d10, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f63007b = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C c10 = new C(this.f63007b, continuation);
        c10.f63006a = obj;
        return c10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f63006a;
        D d10 = this.f63007b;
        InterfaceC1721r0 andSet = d10.f63024b.getAndSet(null);
        AtomicReference<InterfaceC1721r0> atomicReference = d10.f63024b;
        J0 j0C = C1699g.c(g10, null, null, new a(andSet, d10, null), 3);
        while (!atomicReference.compareAndSet(null, j0C)) {
            if (atomicReference.get() != null) {
                z10 = false;
                return Boolean.valueOf(z10);
            }
        }
        z10 = true;
        return Boolean.valueOf(z10);
    }
}
