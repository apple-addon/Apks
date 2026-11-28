package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, 412}, m = "invokeSuspend")
public final class L extends p150gi.h implements p308oi.p<Fj.k<? super android.view.View>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f82799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f82800c;

    public L(android.view.View r1, kotlin.coroutines.Continuation<? super p468x2.L> r2) {
            r0 = this;
            r0.f82800c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            x2.L r0 = new x2.L
            android.view.View r1 = r1.f82800c
            r0.<init>(r1, r3)
            r0.f82799b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Fj.k<? super android.view.View> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Fj.k r1 = (Fj.k) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x2.L r0 = (p468x2.L) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f82798a
            android.view.View r2 = r5.f82800c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r6)
            goto L5b
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            java.lang.Object r1 = r5.f82799b
            Fj.k r1 = (Fj.k) r1
            p020ai.r.b(r6)
            goto L35
        L22:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f82799b
            r1 = r6
            Fj.k r1 = (Fj.k) r1
            r5.f82799b = r1
            r5.f82798a = r4
            fi.a r6 = r1.a(r2, r5)
            if (r6 != r0) goto L35
            goto L5a
        L35:
            boolean r6 = r2 instanceof android.view.ViewGroup
            if (r6 == 0) goto L5b
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r6 = 0
            r5.f82799b = r6
            r5.f82798a = r3
            r1.getClass()
            x2.x r6 = new x2.x
            x2.J r3 = new x2.J
            r3.<init>(r2)
            x2.I r2 = p468x2.I.f82795a
            r6.<init>(r3, r2)
            java.lang.Object r5 = r1.b(r6, r5)
            if (r5 != r0) goto L56
            goto L58
        L56:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L58:
            if (r5 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
