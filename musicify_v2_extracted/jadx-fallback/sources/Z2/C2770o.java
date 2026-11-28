package Z2;

/* JADX INFO: renamed from: Z2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession$provideGlance$1$1$configIsReady$2$1", f = "AppWidgetSession.kt", l = {128}, m = "invokeSuspend", v = 1)
public final class C2770o extends p150gi.i implements p308oi.p<p506z0.M0<java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z2.C2764l f27835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f27836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<O1.h> f27837e;

    public C2770o(Z2.C2764l r1, android.content.Context r2, p506z0.InterfaceC7000t0<O1.h> r3, kotlin.coroutines.Continuation<? super Z2.C2770o> r4) {
            r0 = this;
            r0.f27835c = r1
            r0.f27836d = r2
            r0.f27837e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            Z2.o r0 = new Z2.o
            android.content.Context r1 = r3.f27836d
            z0.t0<O1.h> r2 = r3.f27837e
            Z2.l r3 = r3.f27835c
            r0.<init>(r3, r1, r2, r5)
            r0.f27834b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p506z0.M0<java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            z0.M0 r1 = (p506z0.M0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.o r0 = (Z2.C2770o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f27833a
            android.content.Context r2 = r13.f27836d
            Z2.l r3 = r13.f27835c
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1e
            if (r1 != r4) goto L16
            java.lang.Object r0 = r13.f27834b
            z0.M0 r0 = (p506z0.M0) r0
            p020ai.r.b(r14)
            goto L47
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1e:
            p020ai.r.b(r14)
            java.lang.Object r14 = r13.f27834b
            z0.M0 r14 = (p506z0.M0) r14
            z0.C0 r1 = r3.f27801j
            java.lang.Object r1 = r1.getValue()
            if (r1 != 0) goto L45
            Z2.f0 r1 = r3.f27796e
            k3.h r1 = r1.f27754b
            if (r1 == 0) goto L45
            r13.f27834b = r14
            r13.f27833a = r4
            java.lang.String r6 = r3.f60082a
            k3.a r7 = r3.f27798g
            java.lang.Object r1 = r7.a(r2, r1, r6, r13)
            if (r1 != r0) goto L42
            return r0
        L42:
            r0 = r14
            r14 = r1
            goto L47
        L45:
            r0 = r14
            r14 = r5
        L47:
            z0.t0<O1.h> r13 = r13.f27837e
            M0.g r1 = M0.n.j()
            boolean r6 = r1 instanceof M0.C1640b
            if (r6 == 0) goto L54
            M0.b r1 = (M0.C1640b) r1
            goto L55
        L54:
            r1 = r5
        L55:
            if (r1 == 0) goto Lf9
            M0.b r1 = r1.C(r5, r5)
            if (r1 == 0) goto Lf9
            M0.g r5 = r1.j()     // Catch: java.lang.Throwable -> Lef
            Z2.i r6 = r3.f27797f     // Catch: java.lang.Throwable -> Lcf
            z0.C0 r7 = r3.f27802k
            boolean r8 = Z2.C2781u.b(r6)     // Catch: java.lang.Throwable -> Lcf
            if (r8 == 0) goto Ld1
            java.lang.String r8 = "appwidget"
            java.lang.Object r8 = r2.getSystemService(r8)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r9 = "null cannot be cast to non-null type android.appwidget.AppWidgetManager"
            kotlin.jvm.internal.l.e(r8, r9)     // Catch: java.lang.Throwable -> Lcf
            android.appwidget.AppWidgetManager r8 = (android.appwidget.AppWidgetManager) r8     // Catch: java.lang.Throwable -> Lcf
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> Lcf
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lcf
            int r9 = r6.f27770a     // Catch: java.lang.Throwable -> Lcf
            android.appwidget.AppWidgetProviderInfo r9 = r8.getAppWidgetInfo(r9)     // Catch: java.lang.Throwable -> Lcf
            if (r9 != 0) goto L8b
            r9 = 0
            goto Lb5
        L8b:
            int r10 = r9.minWidth     // Catch: java.lang.Throwable -> Lcf
            int r11 = r9.resizeMode     // Catch: java.lang.Throwable -> Lcf
            r4 = r4 & r11
            r11 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == 0) goto L98
            int r4 = r9.minResizeWidth     // Catch: java.lang.Throwable -> Lcf
            goto L99
        L98:
            r4 = r11
        L99:
            int r4 = java.lang.Math.min(r10, r4)     // Catch: java.lang.Throwable -> Lcf
            int r10 = r9.minHeight     // Catch: java.lang.Throwable -> Lcf
            int r12 = r9.resizeMode     // Catch: java.lang.Throwable -> Lcf
            r12 = r12 & 2
            if (r12 == 0) goto La7
            int r11 = r9.minResizeHeight     // Catch: java.lang.Throwable -> Lcf
        La7:
            int r9 = java.lang.Math.min(r10, r11)     // Catch: java.lang.Throwable -> Lcf
            float r4 = (float) r4     // Catch: java.lang.Throwable -> Lcf
            float r2 = r2.density     // Catch: java.lang.Throwable -> Lcf
            float r4 = r4 / r2
            float r9 = (float) r9     // Catch: java.lang.Throwable -> Lcf
            float r9 = r9 / r2
            long r9 = Ei.k0.b(r4, r9)     // Catch: java.lang.Throwable -> Lcf
        Lb5:
            O1.h r2 = new O1.h     // Catch: java.lang.Throwable -> Lcf
            r2.<init>(r9)     // Catch: java.lang.Throwable -> Lcf
            r13.setValue(r2)     // Catch: java.lang.Throwable -> Lcf
            java.lang.Object r13 = r7.getValue()     // Catch: java.lang.Throwable -> Lcf
            android.os.Bundle r13 = (android.os.Bundle) r13     // Catch: java.lang.Throwable -> Lcf
            if (r13 != 0) goto Ld1
            int r13 = r6.f27770a     // Catch: java.lang.Throwable -> Lcf
            android.os.Bundle r13 = r8.getAppWidgetOptions(r13)     // Catch: java.lang.Throwable -> Lcf
            r7.setValue(r13)     // Catch: java.lang.Throwable -> Lcf
            goto Ld1
        Lcf:
            r13 = move-exception
            goto Lf1
        Ld1:
            if (r14 == 0) goto Ld8
            z0.C0 r13 = r3.f27801j     // Catch: java.lang.Throwable -> Lcf
            r13.setValue(r14)     // Catch: java.lang.Throwable -> Lcf
        Ld8:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lcf
            r0.setValue(r13)     // Catch: java.lang.Throwable -> Lcf
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lcf
            M0.g.q(r5)     // Catch: java.lang.Throwable -> Lef
            M0.i r13 = r1.w()     // Catch: java.lang.Throwable -> Lef
            r13.a()     // Catch: java.lang.Throwable -> Lef
            r1.c()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lef:
            r13 = move-exception
            goto Lf5
        Lf1:
            M0.g.q(r5)     // Catch: java.lang.Throwable -> Lef
            throw r13     // Catch: java.lang.Throwable -> Lef
        Lf5:
            r1.c()
            throw r13
        Lf9:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Cannot create a mutable snapshot of an read-only snapshot"
            r13.<init>(r14)
            throw r13
    }
}
