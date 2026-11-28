package p251m0;

import Nj.G;
import Nj.H;
import O.E0;
import Q.k;
import Q.m;
import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", l = {1795}, m = "invokeSuspend", v = 1)
public final class E extends i implements q<E0, c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ E0 f64648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f64649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f64650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f64651e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1", f = "TextFieldSelectionState.kt", l = {1808, 1816}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f64653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E0 f64654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ q f64655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f64656e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ k f64657f;

        /* JADX INFO: renamed from: m0.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1", f = "TextFieldSelectionState.kt", l = {1800, 1805}, m = "invokeSuspend", v = 1)
        public static final class C0766a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f64658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f64659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q f64660c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f64661d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ k f64662e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0766a(q qVar, long j10, k kVar, Continuation<? super C0766a> continuation) {
                super(2, continuation);
                this.f64660c = qVar;
                this.f64661d = j10;
                this.f64662e = kVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0766a(this.f64660c, this.f64661d, this.f64662e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0766a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0055  */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                q qVar;
                m.b bVar;
                m.b bVar2;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f64659b;
                k kVar = this.f64662e;
                q qVar2 = this.f64660c;
                if (i10 != 0) {
                    if (i10 == 1) {
                        qVar = (q) this.f64658a;
                        r.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (m.b) this.f64658a;
                        r.b(obj);
                    }
                    qVar2.f64761x = bVar2;
                    return Unit.f62964a;
                }
                r.b(obj);
                m.b bVar3 = qVar2.f64761x;
                if (bVar3 != null) {
                    m.a aVar2 = new m.a(bVar3);
                    this.f64658a = qVar2;
                    this.f64659b = 1;
                    if (kVar.b(aVar2, this) != aVar) {
                        qVar = qVar2;
                    }
                } else {
                    bVar = new m.b(this.f64661d);
                    this.f64658a = bVar;
                    this.f64659b = 2;
                    if (kVar.b(bVar, this) != aVar) {
                        bVar2 = bVar;
                        qVar2.f64761x = bVar2;
                        return Unit.f62964a;
                    }
                }
                return aVar;
                qVar.f64761x = null;
                bVar = new m.b(this.f64661d);
                this.f64658a = bVar;
                this.f64659b = 2;
                if (kVar.b(bVar, this) != aVar) {
                    bVar2 = bVar;
                    qVar2.f64761x = bVar2;
                    return Unit.f62964a;
                }
                return aVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E0 e10, q qVar, long j10, k kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64654c = e10;
            this.f64655d = qVar;
            this.f64656e = j10;
            this.f64657f = kVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f64654c, this.f64655d, this.f64656e, this.f64657f, continuation);
            aVar.f64653b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r12.f64657f.b(r13, r12) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f64652a
                r2 = 0
                m0.q r3 = r12.f64655d
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L1f
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r13)
                goto L63
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                p020ai.r.b(r13)
                goto L41
            L1f:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f64653b
                Nj.G r13 = (Nj.G) r13
                m0.E$a$a r6 = new m0.E$a$a
                m0.q r7 = r12.f64655d
                long r8 = r12.f64656e
                Q.k r10 = r12.f64657f
                r11 = 0
                r6.<init>(r7, r8, r10, r11)
                r1 = 3
                Nj.C1699g.c(r13, r2, r2, r6, r1)
                r12.f64652a = r5
                O.E0 r13 = r12.f64654c
                java.lang.Object r13 = r13.m0(r12)
                if (r13 != r0) goto L41
                goto L62
            L41:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                Q.m$b r1 = r3.f64761x
                if (r1 == 0) goto L63
                if (r13 == 0) goto L53
                Q.m$c r13 = new Q.m$c
                r13.<init>(r1)
                goto L58
            L53:
                Q.m$a r13 = new Q.m$a
                r13.<init>(r1)
            L58:
                r12.f64652a = r4
                Q.k r1 = r12.f64657f
                java.lang.Object r12 = r1.b(r13, r12)
                if (r12 != r0) goto L63
            L62:
                return r0
            L63:
                r3.f64761x = r2
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.E.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(k kVar, q qVar, Continuation<? super E> continuation) {
        super(3, continuation);
        this.f64650d = kVar;
        this.f64651e = qVar;
    }

    @Override // p308oi.q
    public final Object invoke(E0 e10, c cVar, Continuation<? super Unit> continuation) {
        long j10 = cVar.f21743a;
        E e11 = new E(this.f64650d, this.f64651e, continuation);
        e11.f64648b = e10;
        e11.f64649c = j10;
        return e11.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f64647a;
        if (i10 == 0) {
            r.b(obj);
            E0 e10 = this.f64648b;
            long j10 = this.f64649c;
            k kVar = this.f64650d;
            if (kVar != null) {
                a aVar2 = new a(e10, this.f64651e, j10, kVar, null);
                this.f64647a = 1;
                if (H.e(aVar2, this) == aVar) {
                    return aVar;
                }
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
