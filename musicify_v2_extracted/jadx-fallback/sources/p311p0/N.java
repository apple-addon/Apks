package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", l = {195}, m = "invokeSuspend", v = 1)
public final class N extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super p311p0.EnumC5632o>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f67545d;

    public N(long r1, kotlin.jvm.internal.E r3, kotlin.coroutines.Continuation<? super p311p0.N> r4) {
            r0 = this;
            r0.f67544c = r1
            r0.f67545d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            p0.N r0 = new p0.N
            long r1 = r3.f67544c
            kotlin.jvm.internal.E r3 = r3.f67545d
            r0.<init>(r1, r3, r5)
            r0.f67543b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super p311p0.EnumC5632o> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.N r0 = (p311p0.N) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f67542a
            kotlin.jvm.internal.E r2 = r6.f67545d
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L13
            java.lang.Object r6 = r6.f67543b
            i1.c r6 = (p173i1.InterfaceC5046c) r6
            p020ai.r.b(r7)
            goto L38
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f67543b
            i1.c r7 = (p173i1.InterfaceC5046c) r7
            l0.W0 r1 = new l0.W0
            r4 = 1
            r1.<init>(r2, r4)
            r6.f67543b = r7
            r6.f67542a = r3
            long r3 = r6.f67544c
            java.lang.Object r6 = O.S.d(r7, r3, r1, r6)
            if (r6 != r0) goto L35
            return r0
        L35:
            r5 = r7
            r7 = r6
            r6 = r5
        L38:
            i1.x r7 = (p173i1.x) r7
            if (r7 == 0) goto L50
            long r0 = r2.f62968a
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L50
            p0.o r6 = p311p0.EnumC5632o.Drag
            return r6
        L50:
            i1.o r6 = r6.R0()
            java.lang.Object r6 = r6.f59518a
            java.lang.Object r6 = p042bi.v.b0(r6)
            i1.x r6 = (p173i1.x) r6
            boolean r7 = Oc.c.g(r6)
            if (r7 == 0) goto L68
            r6.a()
            p0.o r6 = p311p0.EnumC5632o.Up
            return r6
        L68:
            p0.o r6 = p311p0.EnumC5632o.Cancel
            return r6
    }
}
