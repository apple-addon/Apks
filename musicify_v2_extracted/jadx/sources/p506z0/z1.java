package p506z0;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", l = {68, 69}, m = "invokeSuspend", v = 1)
public final class z1 extends i implements p<M0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f86224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f86225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f86226d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M0<Object> f86227a;

        public a(M0<Object> m10) {
            this.f86227a = m10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            this.f86227a.setValue(t9);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", l = {69}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f86228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Object> f86229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M0<Object> f86230c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ M0<Object> f86231a;

            public a(M0<Object> m10) {
                this.f86231a = m10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                this.f86231a.setValue(t9);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1832g<Object> interfaceC1832g, M0<Object> m10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f86229b = interfaceC1832g;
            this.f86230c = m10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f86229b, this.f86230c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f86228a;
            if (i10 == 0) {
                r.b(obj);
                a aVar2 = new a(this.f86230c);
                this.f86228a = 1;
                if (this.f86229b.collect(aVar2, this) == aVar) {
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
    public z1(p108ei.e eVar, InterfaceC1832g<Object> interfaceC1832g, Continuation<? super z1> continuation) {
        super(2, continuation);
        this.f86225c = eVar;
        this.f86226d = interfaceC1832g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        z1 z1Var = new z1(this.f86225c, this.f86226d, continuation);
        z1Var.f86224b = obj;
        return z1Var;
    }

    @Override // p308oi.p
    public final Object invoke(M0<Object> m10, Continuation<? super Unit> continuation) {
        return ((z1) create(m10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r5.collect(r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (Nj.C1699g.f(r4, r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        return r0;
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
            int r1 = r6.f86223a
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
            goto L49
        L19:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f86224b
            z0.M0 r7 = (p506z0.M0) r7
            ei.f r1 = p108ei.f.f57341a
            ei.e r4 = r6.f86225c
            boolean r1 = kotlin.jvm.internal.l.c(r4, r1)
            Qj.g<java.lang.Object> r5 = r6.f86226d
            if (r1 == 0) goto L3a
            z0.z1$a r1 = new z0.z1$a
            r1.<init>(r7)
            r6.f86223a = r3
            java.lang.Object r6 = r5.collect(r1, r6)
            if (r6 != r0) goto L49
            goto L48
        L3a:
            z0.z1$b r1 = new z0.z1$b
            r3 = 0
            r1.<init>(r5, r7, r3)
            r6.f86223a = r2
            java.lang.Object r6 = Nj.C1699g.f(r4, r1, r6)
            if (r6 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p506z0.z1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
