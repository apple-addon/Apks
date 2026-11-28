package p024b0;

import Nj.C1699g;
import Nj.G;
import O.E0;
import O.n1;
import Q.j;
import Q.k;
import Q.m;
import U0.c;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f34197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<m.b> f34198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f34199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34200d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", l = {67}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements q<E0, c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ E0 f34202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f34203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ G f34204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<m.b> f34205e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ k f34206f;

        /* JADX INFO: renamed from: b0.E1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", l = {60, 64}, m = "invokeSuspend", v = 1)
        public static final class C0414a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f34207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f34208b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<m.b> f34209c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f34210d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ k f34211e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0414a(InterfaceC7000t0<m.b> interfaceC7000t0, long j10, k kVar, Continuation<? super C0414a> continuation) {
                super(2, continuation);
                this.f34209c = interfaceC7000t0;
                this.f34210d = j10;
                this.f34211e = kVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0414a(this.f34209c, this.f34210d, this.f34211e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0414a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:24:0x005e  */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
            
                if (r2.b(r1, r8) == r0) goto L23;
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
                    int r1 = r8.f34208b
                    Q.k r2 = r8.f34211e
                    r3 = 2
                    r4 = 1
                    z0.t0<Q.m$b> r5 = r8.f34209c
                    if (r1 == 0) goto L28
                    if (r1 == r4) goto L20
                    if (r1 != r3) goto L18
                    java.lang.Object r8 = r8.f34207a
                    Q.m$b r8 = (Q.m.b) r8
                    p020ai.r.b(r9)
                    goto L5f
                L18:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L20:
                    java.lang.Object r1 = r8.f34207a
                    z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
                    p020ai.r.b(r9)
                    goto L46
                L28:
                    p020ai.r.b(r9)
                    java.lang.Object r9 = r5.getValue()
                    Q.m$b r9 = (Q.m.b) r9
                    if (r9 == 0) goto L4a
                    Q.m$a r1 = new Q.m$a
                    r1.<init>(r9)
                    if (r2 == 0) goto L45
                    r8.f34207a = r5
                    r8.f34208b = r4
                    java.lang.Object r9 = r2.b(r1, r8)
                    if (r9 != r0) goto L45
                    goto L5d
                L45:
                    r1 = r5
                L46:
                    r9 = 0
                    r1.setValue(r9)
                L4a:
                    Q.m$b r9 = new Q.m$b
                    long r6 = r8.f34210d
                    r9.<init>(r6)
                    if (r2 == 0) goto L60
                    r8.f34207a = r9
                    r8.f34208b = r3
                    java.lang.Object r8 = r2.b(r9, r8)
                    if (r8 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    r8 = r9
                L5f:
                    r9 = r8
                L60:
                    r5.setValue(r9)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: b0.E1.a.C0414a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", l = {76}, m = "invokeSuspend", v = 1)
        public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public InterfaceC7000t0 f34212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f34213b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<m.b> f34214c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f34215d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ k f34216e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC7000t0<m.b> interfaceC7000t0, boolean z10, k kVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f34214c = interfaceC7000t0;
                this.f34215d = z10;
                this.f34216e = kVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f34214c, this.f34215d, this.f34216e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                InterfaceC7000t0<m.b> interfaceC7000t0;
                InterfaceC7000t0<m.b> interfaceC7000t1;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f34213b;
                if (i10 == 0) {
                    r.b(obj);
                    interfaceC7000t0 = this.f34214c;
                    m.b value = interfaceC7000t0.getValue();
                    if (value != null) {
                        j cVar = this.f34215d ? new m.c(value) : new m.a(value);
                        k kVar = this.f34216e;
                        if (kVar != null) {
                            this.f34212a = interfaceC7000t0;
                            this.f34213b = 1;
                            if (kVar.b(cVar, this) == aVar) {
                                return aVar;
                            }
                            interfaceC7000t1 = interfaceC7000t0;
                        }
                        interfaceC7000t0.setValue(null);
                    }
                    return Unit.f62964a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7000t1 = this.f34212a;
                r.b(obj);
                interfaceC7000t0 = interfaceC7000t1;
                interfaceC7000t0.setValue(null);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(G g10, InterfaceC7000t0<m.b> interfaceC7000t0, k kVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f34204d = g10;
            this.f34205e = interfaceC7000t0;
            this.f34206f = kVar;
        }

        @Override // p308oi.q
        public final Object invoke(E0 e10, c cVar, Continuation<? super Unit> continuation) {
            long j10 = cVar.f21743a;
            a aVar = new a(this.f34204d, this.f34205e, this.f34206f, continuation);
            aVar.f34202b = e10;
            aVar.f34203c = j10;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34201a;
            G g10 = this.f34204d;
            if (i10 == 0) {
                r.b(obj);
                E0 e10 = this.f34202b;
                C1699g.c(g10, null, null, new C0414a(this.f34205e, this.f34203c, this.f34206f, null), 3);
                this.f34201a = 1;
                obj = e10.m0(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            C1699g.c(g10, null, null, new b(this.f34205e, ((Boolean) obj).booleanValue(), this.f34206f, null), 3);
            return Unit.f62964a;
        }
    }

    public E1(G g10, InterfaceC7000t0 interfaceC7000t0, k kVar, InterfaceC7000t0 interfaceC7000t1) {
        this.f34197a = g10;
        this.f34198b = interfaceC7000t0;
        this.f34199c = kVar;
        this.f34200d = interfaceC7000t1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objD = n1.d(e10, new a(this.f34197a, this.f34198b, this.f34199c, null), new D1(this.f34200d, 0), continuation);
        return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
    }
}
