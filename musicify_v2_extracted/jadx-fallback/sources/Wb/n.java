package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$2$1", f = "SwipeActionsContainer.kt", l = {73}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Wb.s f24930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24931e;

    public n(boolean r1, Wb.A r2, Wb.s r3, int r4, kotlin.coroutines.Continuation<? super Wb.n> r5) {
            r0 = this;
            r0.f24928b = r1
            r0.f24929c = r2
            r0.f24930d = r3
            r0.f24931e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Wb.n r0 = new Wb.n
            Wb.s r3 = r6.f24930d
            int r4 = r6.f24931e
            boolean r1 = r6.f24928b
            Wb.A r2 = r6.f24929c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.n r0 = (Wb.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f24927a
            int r2 = r6.f24931e
            Wb.s r3 = r6.f24930d
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 != r4) goto L13
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L11
            goto L39
        L11:
            r6 = move-exception
            goto L3d
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            boolean r7 = r6.f24928b
            if (r7 != 0) goto L41
            Wb.A r7 = r6.f24929c
            z0.z0 r1 = r7.f24848e
            float r1 = r1.a()
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L30
            goto L41
        L30:
            r6.f24927a = r4     // Catch: java.lang.Throwable -> L11
            java.lang.Object r6 = r7.h(r6)     // Catch: java.lang.Throwable -> L11
            if (r6 != r0) goto L39
            return r0
        L39:
            r3.a(r2)
            goto L41
        L3d:
            r3.a(r2)
            throw r6
        L41:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
