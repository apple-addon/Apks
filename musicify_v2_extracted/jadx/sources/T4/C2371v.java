package T4;

import Qj.C1849y;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", l = {54, 55}, m = "invokeSuspend")
public final class C2371v extends p150gi.i implements p308oi.p<InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f21107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1849y f21110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.G.b f21111e;

    /* JADX INFO: renamed from: T4.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f21112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.G.b f21113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Object> f21114c;

        /* JADX INFO: renamed from: T4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.FlowExtKt$simpleScan$1$1", f = "FlowExt.kt", l = {56, 57}, m = "emit")
        public static final class C0218a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f21115a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.F f21116b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f21117c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f21118d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f21119e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0218a(a<? super T> aVar, Continuation<? super C0218a> continuation) {
                super(continuation);
                this.f21118d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f21117c = obj;
                this.f21119e |= Integer.MIN_VALUE;
                return this.f21118d.emit(null, this);
            }
        }

        public a(kotlin.jvm.internal.F f10, androidx.paging.G.b bVar, InterfaceC1833h interfaceC1833h) {
            this.f21112a = f10;
            this.f21113b = bVar;
            this.f21114c = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L22;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Qj.InterfaceC1833h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof T4.C2371v.a.C0218a
                if (r0 == 0) goto L13
                r0 = r8
                T4.v$a$a r0 = (T4.C2371v.a.C0218a) r0
                int r1 = r0.f21119e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21119e = r1
                goto L18
            L13:
                T4.v$a$a r0 = new T4.v$a$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f21117c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21119e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r8)
                goto L6a
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                kotlin.jvm.internal.F r6 = r0.f21116b
                T4.v$a r7 = r0.f21115a
                p020ai.r.b(r8)
                goto L54
            L3a:
                p020ai.r.b(r8)
                kotlin.jvm.internal.F<java.lang.Object> r8 = r6.f21112a
                T r2 = r8.f62969a
                r0.f21115a = r6
                r0.f21116b = r8
                r0.f21119e = r4
                androidx.paging.G$b r4 = r6.f21113b
                java.lang.Object r7 = r4.invoke(r2, r7, r0)
                if (r7 != r1) goto L50
                goto L69
            L50:
                r5 = r7
                r7 = r6
                r6 = r8
                r8 = r5
            L54:
                r6.f62969a = r8
                Qj.h<java.lang.Object> r6 = r7.f21114c
                kotlin.jvm.internal.F<java.lang.Object> r7 = r7.f21112a
                T r7 = r7.f62969a
                r8 = 0
                r0.f21115a = r8
                r0.f21116b = r8
                r0.f21119e = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L6a
            L69:
                return r1
            L6a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: T4.C2371v.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2371v(C1849y c1849y, androidx.paging.G.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f21110d = c1849y;
        this.f21111e = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2371v c2371v = new C2371v(this.f21110d, this.f21111e, continuation);
        c2371v.f21109c = obj;
        return c2371v;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C2371v) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (r6.f21110d.collect(r7, r6) == r0) goto L16;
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
            int r1 = r6.f21108b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r7)
            goto L55
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            kotlin.jvm.internal.F r1 = r6.f21107a
            java.lang.Object r4 = r6.f21109c
            Qj.h r4 = (Qj.InterfaceC1833h) r4
            p020ai.r.b(r7)
            goto L3f
        L23:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f21109c
            Qj.h r7 = (Qj.InterfaceC1833h) r7
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r1.f62969a = r2
            r6.f21109c = r7
            r6.f21107a = r1
            r6.f21108b = r4
            java.lang.Object r4 = r7.emit(r2, r6)
            if (r4 != r0) goto L3e
            goto L54
        L3e:
            r4 = r7
        L3f:
            T4.v$a r7 = new T4.v$a
            androidx.paging.G$b r5 = r6.f21111e
            r7.<init>(r1, r5, r4)
            r6.f21109c = r2
            r6.f21107a = r2
            r6.f21108b = r3
            Qj.y r1 = r6.f21110d
            java.lang.Object r6 = r1.collect(r7, r6)
            if (r6 != r0) goto L55
        L54:
            return r0
        L55:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.C2371v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
