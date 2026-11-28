package Qj;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1850z implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16273b;

    /* JADX INFO: renamed from: Qj.z$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {109, 110}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16275b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C1850z f16277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1833h f16278e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16274a = obj;
            this.f16275b |= Integer.MIN_VALUE;
            return C1850z.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1850z(InterfaceC1832g interfaceC1832g, p308oi.q qVar) {
        this.f16272a = interfaceC1832g;
        this.f16273b = (p150gi.i) qVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r5.invoke(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Type inference failed for: r5v2, types: [gi.i, oi.q] */
    @Override // Qj.InterfaceC1832g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Qj.C1850z.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.z$a r0 = (Qj.C1850z.a) r0
            int r1 = r0.f16275b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16275b = r1
            goto L18
        L13:
            Qj.z$a r0 = new Qj.z$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f16274a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16275b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L60
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            Qj.h r6 = r0.f16278e
            Qj.z r5 = r0.f16277d
            p020ai.r.b(r7)
            goto L4c
        L3a:
            p020ai.r.b(r7)
            r0.f16277d = r5
            r0.f16278e = r6
            r0.f16275b = r4
            Qj.g r7 = r5.f16272a
            java.io.Serializable r7 = com.apple.android.music.library3.Q0.i(r7, r6, r0)
            if (r7 != r1) goto L4c
            goto L5f
        L4c:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L60
            gi.i r5 = r5.f16273b
            r2 = 0
            r0.f16277d = r2
            r0.f16278e = r2
            r0.f16275b = r3
            java.lang.Object r5 = r5.invoke(r6, r7, r0)
            if (r5 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C1850z.collect(Qj.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
