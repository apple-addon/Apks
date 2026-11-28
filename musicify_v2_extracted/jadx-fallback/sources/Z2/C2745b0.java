package Z2;

/* JADX INFO: renamed from: Z2.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2", f = "GlanceAppWidget.kt", l = {238, 240, 243}, m = "invokeSuspend", v = 1)
public final class C2745b0 extends p150gi.i implements p308oi.p<p195j3.t, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f27727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z2.C2758i f27728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z2.AbstractC2753f0 f27729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f27730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f27731h;

    public C2745b0(android.content.Context r1, Z2.C2758i r2, Z2.AbstractC2753f0 r3, android.os.Bundle r4, p308oi.r<? super p195j3.t, ? super Z2.C2764l, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super Z2.C2745b0> r6) {
            r0 = this;
            r0.f27727d = r1
            r0.f27728e = r2
            r0.f27729f = r3
            r0.f27730g = r4
            gi.i r5 = (p150gi.i) r5
            r0.f27731h = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            Z2.b0 r0 = new Z2.b0
            gi.i r5 = r7.f27731h
            Z2.i r2 = r7.f27728e
            Z2.f0 r3 = r7.f27729f
            android.content.Context r1 = r7.f27727d
            android.os.Bundle r4 = r7.f27730g
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f27726c = r8
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p195j3.t r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            j3.t r1 = (p195j3.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.b0 r0 = (Z2.C2745b0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f27725b
            Z2.i r2 = r10.f27728e
            android.content.Context r3 = r10.f27727d
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L31
            if (r1 == r6) goto L29
            if (r1 == r5) goto L1f
            if (r1 != r4) goto L17
            p020ai.r.b(r11)
            return r11
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1f:
            boolean r1 = r10.f27724a
            java.lang.Object r3 = r10.f27726c
            j3.t r3 = (p195j3.t) r3
            p020ai.r.b(r11)
            goto L6f
        L29:
            java.lang.Object r1 = r10.f27726c
            j3.t r1 = (p195j3.t) r1
            p020ai.r.b(r11)
            goto L4c
        L31:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f27726c
            j3.t r11 = (p195j3.t) r11
            int r1 = r2.f27770a
            java.lang.String r1 = Z2.C2781u.a(r1)
            r10.f27726c = r11
            r10.f27725b = r6
            java.lang.Object r1 = r11.c(r3, r1, r10)
            if (r1 != r0) goto L49
            goto L93
        L49:
            r9 = r1
            r1 = r11
            r11 = r9
        L4c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L71
            Z2.f0 r6 = r10.f27729f
            r6.getClass()
            Z2.l r7 = new Z2.l
            android.os.Bundle r8 = r10.f27730g
            r7.<init>(r6, r2, r8)
            r10.f27726c = r1
            r10.f27724a = r11
            r10.f27725b = r5
            java.lang.Object r3 = r1.e(r3, r7, r10)
            if (r3 != r0) goto L6d
            goto L93
        L6d:
            r3 = r1
            r1 = r11
        L6f:
            r11 = r1
            r1 = r3
        L71:
            int r2 = r2.f27770a
            java.lang.String r2 = Z2.C2781u.a(r2)
            j3.j r2 = r1.d(r2)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
            kotlin.jvm.internal.l.e(r2, r3)
            Z2.l r2 = (Z2.C2764l) r2
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r3 = 0
            r10.f27726c = r3
            r10.f27725b = r4
            gi.i r3 = r10.f27731h
            java.lang.Object r10 = r3.invoke(r1, r2, r11, r10)
            if (r10 != r0) goto L94
        L93:
            return r0
        L94:
            return r10
    }
}
