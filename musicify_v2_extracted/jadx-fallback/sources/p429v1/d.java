package p429v1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", l = {90}, m = "invokeSuspend", v = 1)
public final class d extends p150gi.i implements p308oi.p<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ float f77171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p429v1.a f77172c;

    public d(p429v1.a r1, kotlin.coroutines.Continuation<? super p429v1.d> r2) {
            r0 = this;
            r0.f77172c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            v1.d r0 = new v1.d
            v1.a r1 = r1.f77172c
            r0.<init>(r1, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            float r1 = r2.floatValue()
            r0.f77171b = r1
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Float r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            v1.d r0 = (p429v1.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f77170a
            r2 = 1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r11)
            goto L59
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            p020ai.r.b(r11)
            float r11 = r10.f77171b
            v1.a r1 = r10.f77172c
            w1.y r5 = r1.f77148a
            w1.q r5 = r5.f80189d
            w1.K<oi.p<U0.c, kotlin.coroutines.Continuation<? super U0.c>, java.lang.Object>> r6 = p447w1.C6561p.f80157e
            java.lang.Object r5 = p447w1.r.a(r5, r6)
            oi.p r5 = (p308oi.p) r5
            if (r5 == 0) goto L69
            w1.y r1 = r1.f77148a
            w1.q r1 = r1.f80189d
            w1.K<w1.n> r6 = p447w1.D.f80086v
            java.lang.Object r1 = r1.g(r6)
            w1.n r1 = (p447w1.C6559n) r1
            r1 = 0
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r6 = (long) r1
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r8 = (long) r11
            r11 = 32
            long r6 = r6 << r11
            long r8 = r8 & r3
            long r6 = r6 | r8
            U0.c r11 = new U0.c
            r11.<init>(r6)
            r10.f77170a = r2
            java.lang.Object r11 = r5.invoke(r11, r10)
            if (r11 != r0) goto L59
            return r0
        L59:
            U0.c r11 = (U0.c) r11
            long r10 = r11.f21743a
            long r10 = r10 & r3
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r10)
            return r11
        L69:
            java.lang.String r10 = "Required value was null."
            ai.h r10 = J3.C1336f.a(r10)
            throw r10
    }
}
