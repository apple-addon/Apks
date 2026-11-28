package Sb;

/* JADX INFO: renamed from: Sb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.ComposeDragAndDropKt$rememberDragDropState$1$1", f = "ComposeDragAndDrop.kt", l = {75, 76}, m = "invokeSuspend")
public final class C2251o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.S0 f20350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.L f20351c;

    public C2251o0(Sb.S0 r1, U.L r2, kotlin.coroutines.Continuation<? super Sb.C2251o0> r3) {
            r0 = this;
            r0.f20350b = r1
            r0.f20351c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Sb.o0 r2 = new Sb.o0
            Sb.S0 r0 = r1.f20350b
            U.L r1 = r1.f20351c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Sb.o0 r0 = (Sb.C2251o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f20349a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L19
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            goto L29
        L19:
            p020ai.r.b(r5)
        L1c:
            Sb.S0 r5 = r4.f20350b
            Pj.c r5 = r5.f19780g
            r4.f20349a = r3
            java.lang.Object r5 = r5.F(r4)
            if (r5 != r0) goto L29
            goto L39
        L29:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r4.f20349a = r2
            U.L r1 = r4.f20351c
            java.lang.Object r5 = D1.c.w(r1, r5, r4)
            if (r5 != r0) goto L1c
        L39:
            return r0
    }
}
