package Z2;

/* JADX INFO: renamed from: Z2.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$addAllReceiversAndProvidersToPreferences$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2763k0 extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f27793b;

    public C2763k0(java.util.ArrayList r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f27793b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Z2.k0 r0 = new Z2.k0
            java.util.ArrayList r1 = r1.f27793b
            r0.<init>(r1, r3)
            r0.f27792a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super O2.e> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.k0 r0 = (Z2.C2763k0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f27792a
            O2.e r5 = (O2.e) r5
            O2.a r5 = r5.d()
            O2.e$a<java.util.Set<java.lang.String>> r0 = Z2.C2761j0.f27781g
            java.util.ArrayList r4 = r4.f27793b
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r4, r2)
            r1.<init>(r2)
            java.util.Iterator r2 = r4.iterator()
        L20:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r2.next()
            androidx.glance.appwidget.a r3 = (androidx.glance.appwidget.a) r3
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            r1.add(r3)
            goto L20
        L38:
            java.util.Set r1 = p042bi.v.R0(r1)
            r5.h(r0, r1)
            java.util.Iterator r4 = r4.iterator()
        L43:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r4.next()
            androidx.glance.appwidget.a r0 = (androidx.glance.appwidget.a) r0
            Z2.j0$a r1 = Z2.C2761j0.f27778d
            r1.getClass()
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            if (r2 == 0) goto L7c
            O2.e$a r1 = Z2.C2761j0.a.a(r1, r2)
            Z2.f0 r0 = r0.e()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            if (r0 == 0) goto L74
            r5.i(r1, r0)
            goto L43
        L74:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "no provider name"
            r4.<init>(r5)
            throw r4
        L7c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "no receiver name"
            r4.<init>(r5)
            throw r4
        L84:
            O2.a r4 = r5.e()
            return r4
    }
}
