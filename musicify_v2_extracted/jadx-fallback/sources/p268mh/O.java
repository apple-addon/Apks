package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "dev.chrisbanes.haze.RenderScriptBlurEffect$drawEffect$2$2", f = "RenderScriptBlurEffect.kt", l = {96}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p268mh.M f65518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0.e f65519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f65520d;

    public O(p268mh.M r1, Y0.e r2, kotlin.jvm.internal.C r3, kotlin.coroutines.Continuation<? super p268mh.O> r4) {
            r0 = this;
            r0.f65518b = r1
            r0.f65519c = r2
            r0.f65520d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            mh.O r3 = new mh.O
            Y0.e r0 = r2.f65519c
            kotlin.jvm.internal.C r1 = r2.f65520d
            mh.M r2 = r2.f65518b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mh.O r0 = (p268mh.O) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f65517a
            Y0.e r2 = r5.f65519c
            r3 = 1
            mh.M r4 = r5.f65518b
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r6)
            goto L29
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            p020ai.r.b(r6)
            kotlin.jvm.internal.C r6 = r5.f65520d
            float r6 = r6.f62966a
            r5.f65517a = r3
            java.lang.Object r5 = p268mh.M.c(r4, r2, r6, r5)
            if (r5 != r0) goto L29
            return r0
        L29:
            mh.M$a r5 = p268mh.M.f65504h
            r4.getClass()
            z0.E1 r5 = p312p1.C5675o0.f67965g
            mh.k r6 = r4.f65506a
            java.lang.Object r5 = p291o1.C5567i.a(r6, r5)
            V0.I r5 = (V0.I) r5
            r5.a(r2)
            boolean r5 = r4.f65511f
            if (r5 == 0) goto L42
            p291o1.C5583s.a(r6)
        L42:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
