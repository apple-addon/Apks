package Z2;

/* JADX INFO: renamed from: Z2.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager$cleanReceivers$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2765l0 extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.String> f27810b;

    public C2765l0(java.util.Set<java.lang.String> r1, kotlin.coroutines.Continuation<? super Z2.C2765l0> r2) {
            r0 = this;
            r0.f27810b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Z2.l0 r0 = new Z2.l0
            java.util.Set<java.lang.String> r1 = r1.f27810b
            r0.<init>(r1, r3)
            r0.f27809a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super O2.e> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.l0 r0 = (Z2.C2765l0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f27809a
            O2.e r7 = (O2.e) r7
            O2.e$a<java.util.Set<java.lang.String>> r0 = Z2.C2761j0.f27781g
            java.lang.Object r0 = r7.c(r0)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 != 0) goto L14
            goto L3f
        L14:
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L20:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r1.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            java.util.Set<java.lang.String> r5 = r6.f27810b
            boolean r4 = r5.contains(r4)
            if (r4 != 0) goto L20
            r2.add(r3)
            goto L20
        L39:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L40
        L3f:
            return r7
        L40:
            O2.a r6 = r7.d()
            O2.e$a<java.util.Set<java.lang.String>> r7 = Z2.C2761j0.f27781g
            java.util.Set r0 = p042bi.L.s(r0, r2)
            r6.h(r7, r0)
            java.util.Iterator r7 = r2.iterator()
        L51:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            Z2.j0$a r1 = Z2.C2761j0.f27778d
            O2.e$a r0 = Z2.C2761j0.a.a(r1, r0)
            r6.g(r0)
            goto L51
        L67:
            O2.a r6 = r6.e()
            return r6
    }
}
