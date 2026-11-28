package Z2;

/* JADX INFO: renamed from: Z2.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$updateReceiver$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2771o0 extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f27839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f27840c;

    public C2771o0(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super Z2.C2771o0> r3) {
            r0 = this;
            r0.f27839b = r1
            r0.f27840c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Z2.o0 r0 = new Z2.o0
            java.lang.String r1 = r2.f27839b
            java.lang.String r2 = r2.f27840c
            r0.<init>(r1, r2, r4)
            r0.f27838a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super O2.e> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.o0 r0 = (Z2.C2771o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f27838a
            O2.e r4 = (O2.e) r4
            O2.a r0 = r4.d()
            O2.e$a<java.util.Set<java.lang.String>> r1 = Z2.C2761j0.f27781g
            java.lang.Object r4 = r4.c(r1)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 != 0) goto L19
            bi.z r4 = p042bi.z.f36260a
        L19:
            java.lang.String r2 = r3.f27839b
            java.util.LinkedHashSet r4 = p042bi.L.v(r4, r2)
            r0.i(r1, r4)
            Z2.j0$a r4 = Z2.C2761j0.f27778d
            O2.e$a r4 = Z2.C2761j0.a.a(r4, r2)
            java.lang.String r3 = r3.f27840c
            r0.i(r4, r3)
            O2.a r3 = r0.e()
            return r3
    }
}
