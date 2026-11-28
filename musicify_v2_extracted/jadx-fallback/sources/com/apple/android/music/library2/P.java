package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$reinitializeLibrary$1", f = "LibraryTopNavigationFragment.kt", l = {1309}, m = "invokeSuspend")
public final class P extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44217b;

    public P(com.apple.android.music.library2.J r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.P> r2) {
            r0 = this;
            r0.f44217b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.library2.P r1 = new com.apple.android.music.library2.P
            com.apple.android.music.library2.J r0 = r0.f44217b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library2.P r0 = (com.apple.android.music.library2.P) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f44216a
            r2 = 0
            java.lang.String r3 = "LVM_ReInit"
            r4 = 1
            com.apple.android.music.library2.J r5 = r6.f44217b
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L65
            goto L2a
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            com.apple.android.music.library2.LibraryViewModel r7 = r5.getLibraryViewModel()     // Catch: java.lang.Throwable -> L65
            r6.f44216a = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r7 = r7.reinitializeMediaLibraryInstance$app_fuseRelease(r6)     // Catch: java.lang.Throwable -> L65
            if (r7 != r0) goto L2a
            return r0
        L2a:
            com.apple.android.medialibrary.results.SVMediaError r7 = (com.apple.android.medialibrary.results.SVMediaError) r7     // Catch: java.lang.Throwable -> L65
            com.apple.android.medialibrary.results.SVMediaError$a r6 = r7.code()     // Catch: java.lang.Throwable -> L65
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Throwable -> L65
            if (r6 == r0) goto L80
            com.apple.android.medialibrary.results.SVMediaError$a r6 = r7.code()     // Catch: java.lang.Throwable -> L65
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L65
            p080dc.c.d(r3, r6, r2)     // Catch: java.lang.Throwable -> L65
            r5.getClass()     // Catch: java.lang.Throwable -> L65
            com.apple.android.medialibrary.results.SVMediaError$a r6 = r7.code()     // Catch: java.lang.Throwable -> L65
            java.util.Objects.toString(r6)     // Catch: java.lang.Throwable -> L65
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> L65
            if (r6 == 0) goto L58
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6     // Catch: java.lang.Throwable -> L65
            boolean r6 = r6.E()     // Catch: java.lang.Throwable -> L65
            if (r6 != r4) goto L58
            goto L80
        L58:
            com.apple.android.medialibrary.results.SVMediaError$a r6 = r7.code()     // Catch: java.lang.Throwable -> L65
            java.lang.String r7 = "code(...)"
            kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Throwable -> L65
            r5.a1(r6)     // Catch: java.lang.Throwable -> L65
            goto L80
        L65:
            java.lang.String r6 = "Error: "
            p080dc.c.d(r3, r6, r2)
            r5.getClass()
            android.content.Context r6 = r5.getContext()
            if (r6 == 0) goto L80
            boolean r6 = r5.canLoadContent()
            if (r6 != 0) goto L7d
            r5.r()
            goto L80
        L7d:
            r5.U()
        L80:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
