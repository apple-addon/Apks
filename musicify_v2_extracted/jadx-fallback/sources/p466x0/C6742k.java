package p466x0;

/* JADX INFO: renamed from: x0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {682}, m = "invokeSuspend")
public final class C6742k extends p150gi.i implements p308oi.r<p466x0.InterfaceC6738i, p466x0.V<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ p466x0.InterfaceC6738i f82623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ p466x0.V f82624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f82625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f82627f;

    public C6742k(p466x0.C6752v<java.lang.Object> r1, float r2, kotlin.coroutines.Continuation<? super p466x0.C6742k> r3) {
            r0 = this;
            r0.f82626e = r1
            r0.f82627f = r2
            r1 = 4
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(p466x0.InterfaceC6738i r3, p466x0.V<java.lang.Object> r4, java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            x0.i r3 = (p466x0.InterfaceC6738i) r3
            x0.V r4 = (p466x0.V) r4
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            x0.k r0 = new x0.k
            x0.v<java.lang.Object> r1 = r2.f82626e
            float r2 = r2.f82627f
            r0.<init>(r1, r2, r6)
            r0.f82623b = r3
            r0.f82624c = r4
            r0.f82625d = r5
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f82622a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r11)
            goto L63
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p020ai.r.b(r11)
            x0.i r11 = r10.f82623b
            x0.V r1 = r10.f82624c
            java.lang.Object r3 = r10.f82625d
            float r5 = r1.c(r3)
            boolean r1 = java.lang.Float.isNaN(r5)
            if (r1 != 0) goto L63
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            x0.v<java.lang.Object> r3 = r10.f82626e
            z0.z0 r4 = r3.f82718j
            float r4 = r4.a()
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L3d
            r4 = 0
            goto L43
        L3d:
            z0.z0 r4 = r3.f82718j
            float r4 = r4.a()
        L43:
            r1.f62966a = r4
            I.A0 r3 = r3.f82711c
            java.lang.Object r3 = r3.f6557b
            w0.n4 r3 = (p446w0.C6461n4) r3
            I.l<java.lang.Float> r7 = r3.f79431c
            x0.j r8 = new x0.j
            r8.<init>(r11, r1)
            r11 = 0
            r10.f82623b = r11
            r10.f82624c = r11
            r10.f82622a = r2
            float r6 = r10.f82627f
            r9 = r10
            java.lang.Object r10 = I.C1269v0.a(r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L63
            return r0
        L63:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
