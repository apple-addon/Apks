package Qj;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements InterfaceC1833h<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f15990b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {132, BR.errorMode}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public L f15991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f15992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15993c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f15995e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15992b = obj;
            this.f15993c |= Integer.MIN_VALUE;
            return L.this.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public L(InterfaceC1833h interfaceC1833h, p308oi.p pVar) {
        this.f15989a = (p150gi.i) pVar;
        this.f15990b = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r7.emit(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Type inference failed for: r7v2, types: [gi.i, oi.p] */
    @Override // Qj.InterfaceC1833h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Qj.L.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.L$a r0 = (Qj.L.a) r0
            int r1 = r0.f15993c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15993c = r1
            goto L18
        L13:
            Qj.L$a r0 = new Qj.L$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f15992b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15993c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Qj.L r5 = r0.f15991a
            p020ai.r.b(r7)
            goto L67
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r6 = r0.f15995e
            Qj.L r5 = r0.f15991a
            p020ai.r.b(r7)
            goto L4e
        L3c:
            p020ai.r.b(r7)
            r0.f15991a = r5
            r0.f15995e = r6
            r0.f15993c = r4
            gi.i r7 = r5.f15989a
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L4e
            goto L65
        L4e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L66
            Qj.h r7 = r5.f15990b
            r0.f15991a = r5
            r2 = 0
            r0.f15995e = r2
            r0.f15993c = r3
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L67
        L65:
            return r1
        L66:
            r4 = 0
        L67:
            if (r4 == 0) goto L6c
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L6c:
            Rj.a r6 = new Rj.a
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.L.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
