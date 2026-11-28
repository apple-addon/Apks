package O;

/* JADX INFO: renamed from: O.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", l = {1394, 1412, 1436}, m = "invokeSuspend", v = 1)
public final class C1750g extends p150gi.i implements p308oi.r<O.InterfaceC1739b, O.Y<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O.InterfaceC1739b f13997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ O.Y f13998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f14000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f14001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f14002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1274y<java.lang.Float> f14003h;

    public C1750g(O.C1768p r1, I.InterfaceC1249l r2, kotlin.jvm.internal.C r3, I.InterfaceC1274y r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f14000e = r1
            r0.f14001f = r2
            r0.f14002g = r3
            r0.f14003h = r4
            r1 = 4
            r0.<init>(r1, r5)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(O.InterfaceC1739b r7, O.Y<java.lang.Object> r8, java.lang.Object r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r6 = this;
            O.b r7 = (O.InterfaceC1739b) r7
            O.Y r8 = (O.Y) r8
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            O.g r0 = new O.g
            kotlin.jvm.internal.C r3 = r6.f14002g
            I.y<java.lang.Float> r4 = r6.f14003h
            O.p<java.lang.Object> r1 = r6.f14000e
            I.l<java.lang.Float> r2 = r6.f14001f
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f13997b = r7
            r0.f13998c = r8
            r0.f13999d = r9
            kotlin.Unit r6 = kotlin.Unit.f62964a
            java.lang.Object r6 = r0.invokeSuspend(r6)
            return r6
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f13996a
            kotlin.jvm.internal.C r2 = r12.f14002g
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L28
            if (r1 == r3) goto L24
            r12 = 2
            if (r1 == r12) goto L20
            r12 = 3
            if (r1 != r12) goto L18
            p020ai.r.b(r13)
            r2.f62966a = r4
            goto L73
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L20:
            p020ai.r.b(r13)
            goto L73
        L24:
            p020ai.r.b(r13)
            goto L71
        L28:
            p020ai.r.b(r13)
            O.b r7 = r12.f13997b
            O.Y r8 = r12.f13998c
            java.lang.Object r9 = r12.f13999d
            float r13 = r8.c(r9)
            boolean r1 = java.lang.Float.isNaN(r13)
            if (r1 != 0) goto L73
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            O.p<java.lang.Object> r5 = r12.f14000e
            z0.z0 r6 = r5.f14169j
            float r6 = r6.a()
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L50
            r5 = r4
            goto L56
        L50:
            z0.z0 r5 = r5.f14169j
            float r5 = r5.a()
        L56:
            r1.f62966a = r5
            int r13 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r13 != 0) goto L5d
            goto L73
        L5d:
            r6 = 0
            r13 = 0
            r12.f13997b = r13
            r12.f13998c = r13
            r12.f13996a = r3
            O.p<java.lang.Object> r5 = r12.f14000e
            I.l<java.lang.Float> r10 = r12.f14001f
            r11 = r12
            java.lang.Object r12 = O.C1758k.a(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L71
            return r0
        L71:
            r2.f62966a = r4
        L73:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
