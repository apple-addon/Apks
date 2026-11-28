package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", l = {205, 206, 208, 208}, m = "invokeSuspend", v = 1)
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Throwable f58994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p153h0.o f58996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p172i0.i f58997d;

    public n(p153h0.o r1, p172i0.i r2, kotlin.coroutines.Continuation<? super p153h0.n> r3) {
            r0 = this;
            r0.f58996c = r1
            r0.f58997d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            h0.n r2 = new h0.n
            h0.o r0 = r1.f58996c
            i0.i r1 = r1.f58997d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            h0.n r0 = (p153h0.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f58995b
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            h0.o r6 = r7.f58996c
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            java.lang.Throwable r7 = r7.f58994a
            p020ai.r.b(r8)
            goto L6b
        L22:
            p020ai.r.b(r8)
            goto L58
        L26:
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2a
            goto L4b
        L2a:
            r8 = move-exception
            goto L5b
        L2c:
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2a
            goto L40
        L30:
            p020ai.r.b(r8)
            gi.i r8 = r6.f58999T     // Catch: java.lang.Throwable -> L2a
            if (r8 == 0) goto L40
            r7.f58995b = r5     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 != r0) goto L40
            goto L69
        L40:
            i0.i r8 = r7.f58997d     // Catch: java.lang.Throwable -> L2a
            r7.f58995b = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r8 = r8.a(r6, r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 != r0) goto L4b
            goto L69
        L4b:
            gi.i r8 = r6.f59000U
            if (r8 == 0) goto L58
            r7.f58995b = r3
            java.lang.Object r7 = r8.invoke(r7)
            if (r7 != r0) goto L58
            goto L69
        L58:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5b:
            gi.i r1 = r6.f59000U
            if (r1 == 0) goto L6c
            r7.f58994a = r8
            r7.f58995b = r2
            java.lang.Object r7 = r1.invoke(r7)
            if (r7 != r0) goto L6a
        L69:
            return r0
        L6a:
            r7 = r8
        L6b:
            r8 = r7
        L6c:
            throw r8
    }
}
