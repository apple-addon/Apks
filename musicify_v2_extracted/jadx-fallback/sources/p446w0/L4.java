package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", l = {2766}, m = "invokeSuspend")
public final class L4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.M4 f78359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K.O0 f78360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.C1743c0 f78361d;

    public L4(p446w0.M4 r1, K.O0 r2, O.C1743c0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f78359b = r1
            r0.f78360c = r2
            r0.f78361d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            w0.L4 r3 = new w0.L4
            O.c0 r0 = r2.f78361d
            w0.M4 r1 = r2.f78359b
            K.O0 r2 = r2.f78360c
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.L4 r0 = (p446w0.L4) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f78358a
            w0.M4 r2 = r10.f78359b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r11)
            goto L3b
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L17:
            p020ai.r.b(r11)
            z0.C0 r11 = r2.f78396n
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r11.setValue(r1)
            r10.f78358a = r3
            O.c0 r7 = r10.f78361d
            K.Q0 r6 = r2.f78401s
            r6.getClass()
            K.S0 r4 = new K.S0
            r9 = 0
            K.O0 r5 = r10.f78360c
            w0.M4$a r8 = r2.f78400r
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r10 = Nj.H.e(r4, r10)
            if (r10 != r0) goto L3b
            return r0
        L3b:
            z0.C0 r10 = r2.f78396n
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
