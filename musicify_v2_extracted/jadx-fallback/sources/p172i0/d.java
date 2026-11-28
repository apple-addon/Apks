package p172i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", f = "BasicTextContextMenuProvider.kt", l = {130}, m = "invokeSuspend", v = 1)
public final class d extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p172i0.c f59399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0.c.a f59400c;

    public d(p172i0.c r1, i0.c.a r2, kotlin.coroutines.Continuation<? super p172i0.d> r3) {
            r0 = this;
            r0.f59399b = r1
            r0.f59400c = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            i0.d r0 = new i0.d
            i0.c r1 = r2.f59399b
            i0.c$a r2 = r2.f59400c
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            i0.d r0 = (p172i0.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            i0.c$a r0 = r6.f59400c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.f59398a
            r3 = 0
            r4 = 1
            i0.c r5 = r6.f59399b
            if (r2 == 0) goto L1c
            if (r2 != r4) goto L14
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L12
            goto L34
        L12:
            r6 = move-exception
            goto L3c
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)
            z0.C0 r7 = r5.f59395c     // Catch: java.lang.Throwable -> L12
            r7.setValue(r0)     // Catch: java.lang.Throwable -> L12
            r6.f59398a = r4     // Catch: java.lang.Throwable -> L12
            Pj.c r7 = r0.f59397b     // Catch: java.lang.Throwable -> L12
            java.lang.Object r6 = r7.F(r6)     // Catch: java.lang.Throwable -> L12
            if (r6 != r1) goto L2f
            goto L31
        L2f:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12
        L31:
            if (r6 != r1) goto L34
            return r1
        L34:
            z0.C0 r6 = r5.f59395c
            r6.setValue(r3)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3c:
            z0.C0 r7 = r5.f59395c
            r7.setValue(r3)
            throw r6
    }
}
