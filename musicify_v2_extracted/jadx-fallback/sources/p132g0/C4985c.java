package p132g0;

/* JADX INFO: renamed from: g0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", l = {181}, m = "invokeSuspend", v = 1)
public final class C4985c extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p132g0.C4984b f58408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p172i0.h f58409c;

    public C4985c(p132g0.C4984b r1, p172i0.h r2, kotlin.coroutines.Continuation<? super p132g0.C4985c> r3) {
            r0 = this;
            r0.f58408b = r1
            r0.f58409c = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            g0.c r0 = new g0.c
            g0.b r1 = r2.f58408b
            i0.h r2 = r2.f58409c
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            g0.c r0 = (p132g0.C4985c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f58407a
            r2 = 1
            r3 = 0
            g0.b r4 = r9.f58408b
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L11
            goto L8c
        L11:
            r9 = move-exception
            goto Lc8
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1c:
            p020ai.r.b(r10)
            g0.b$b r10 = new g0.b$b
            r10.<init>()
            r4.getClass()
            g0.b$a r1 = new g0.b$a
            Sa.q r5 = new Sa.q
            i0.h r6 = r9.f58409c
            r7 = 4
            r5.<init>(r4, r7, r6)
            K.x r7 = new K.x
            r8 = 3
            r7.<init>(r4, r8, r6)
            android.view.View r6 = r4.f58392a
            r1.<init>(r10, r5, r7, r6)
            oi.l<g0.v, g0.v> r5 = r4.f58393b
            if (r5 == 0) goto L4a
            java.lang.Object r5 = r5.invoke(r1)
            g0.v r5 = (p132g0.v) r5
            if (r5 != 0) goto L49
            goto L4a
        L49:
            r1 = r5
        L4a:
            android.os.Looper r5 = android.os.Looper.myLooper()
            android.os.Handler r7 = r6.getHandler()
            if (r7 == 0) goto L59
            android.os.Looper r7 = r7.getLooper()
            goto L5a
        L59:
            r7 = r3
        L5a:
            if (r5 == r7) goto L6c
            J4.g4 r5 = r4.f58400i
            if (r5 != 0) goto L68
            J4.g4 r5 = new J4.g4
            r7 = 2
            r5.<init>(r4, r1, r10, r7)
            r4.f58400i = r5
        L68:
            r6.post(r5)
            goto L7c
        L6c:
            g0.p r5 = new g0.p
            r5.<init>(r1)
            android.view.ActionMode r1 = r6.startActionMode(r5, r2)
            if (r1 != 0) goto L7a
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L7a:
            r4.f58399h = r1
        L7c:
            r9.f58407a = r2     // Catch: java.lang.Throwable -> L11
            Pj.c r10 = r10.f58406a     // Catch: java.lang.Throwable -> L11
            java.lang.Object r9 = r10.F(r9)     // Catch: java.lang.Throwable -> L11
            if (r9 != r0) goto L87
            goto L89
        L87:
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
        L89:
            if (r9 != r0) goto L8c
            return r0
        L8c:
            M0.t r9 = r4.f58396e
            r9.a()
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.view.View r10 = r4.f58392a
            android.os.Handler r0 = r10.getHandler()
            if (r0 == 0) goto La2
            android.os.Looper r0 = r0.getLooper()
            goto La3
        La2:
            r0 = r3
        La3:
            if (r9 == r0) goto Lb5
            java.lang.Runnable r9 = r4.f58401j
            if (r9 != 0) goto Lb1
            com.apple.android.music.commerce.fragments.L r9 = new com.apple.android.music.commerce.fragments.L
            r0 = 2
            r9.<init>(r4, r0)
            r4.f58401j = r9
        Lb1:
            r10.post(r9)
            goto Lbc
        Lb5:
            android.view.ActionMode r9 = r4.f58399h
            if (r9 == 0) goto Lbc
            r9.finish()
        Lbc:
            J4.g4 r9 = r4.f58400i
            if (r9 == 0) goto Lc3
            r10.removeCallbacks(r9)
        Lc3:
            r4.f58399h = r3
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc8:
            M0.t r10 = r4.f58396e
            r10.a()
            android.os.Looper r10 = android.os.Looper.myLooper()
            android.view.View r0 = r4.f58392a
            android.os.Handler r1 = r0.getHandler()
            if (r1 == 0) goto Lde
            android.os.Looper r1 = r1.getLooper()
            goto Ldf
        Lde:
            r1 = r3
        Ldf:
            if (r10 == r1) goto Lf1
            java.lang.Runnable r10 = r4.f58401j
            if (r10 != 0) goto Led
            com.apple.android.music.commerce.fragments.L r10 = new com.apple.android.music.commerce.fragments.L
            r1 = 2
            r10.<init>(r4, r1)
            r4.f58401j = r10
        Led:
            r0.post(r10)
            goto Lf8
        Lf1:
            android.view.ActionMode r10 = r4.f58399h
            if (r10 == 0) goto Lf8
            r10.finish()
        Lf8:
            J4.g4 r10 = r4.f58400i
            if (r10 == 0) goto Lff
            r0.removeCallbacks(r10)
        Lff:
            r4.f58399h = r3
            throw r9
    }
}
