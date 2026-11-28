package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$resetAndInitializeLibrary$1", f = "LibraryTopNavigationFragment.kt", l = {1361, 1377}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f44219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44220c;

    public Q(com.apple.android.music.library2.J r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.Q> r2) {
            r0 = this;
            r0.f44220c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.library2.Q r0 = new com.apple.android.music.library2.Q
            com.apple.android.music.library2.J r1 = r1.f44220c
            r0.<init>(r1, r3)
            r0.f44219b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library2.Q r0 = (com.apple.android.music.library2.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f44218a
            r2 = 0
            java.lang.String r3 = "LVM_Reset"
            java.lang.String r4 = "code(...)"
            r5 = 2
            r6 = 1
            com.apple.android.music.library2.J r7 = r11.f44220c
            if (r1 == 0) goto L32
            if (r1 == r6) goto L24
            if (r1 != r5) goto L1c
            java.lang.Object r11 = r11.f44219b
            Nj.G r11 = (Nj.G) r11
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> Lf4
            goto L8f
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L24:
            java.lang.Object r1 = r11.f44219b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L2f
            r10 = r1
            r1 = r12
            r12 = r10
            goto L48
        L2f:
            r11 = r1
            goto Lf4
        L32:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f44219b
            Nj.G r12 = (Nj.G) r12
            com.apple.android.music.library2.LibraryViewModel r1 = r7.getLibraryViewModel()     // Catch: java.lang.Throwable -> L6e
            r11.f44219b = r12     // Catch: java.lang.Throwable -> L6e
            r11.f44218a = r6     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r1 = r1.recreateMediaLibraryInstance$app_fuseRelease(r11)     // Catch: java.lang.Throwable -> L6e
            if (r1 != r0) goto L48
            goto L8b
        L48:
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1     // Catch: java.lang.Throwable -> L6e
            com.apple.android.medialibrary.results.SVMediaError$a r8 = r1.code()     // Catch: java.lang.Throwable -> L6e
            com.apple.android.medialibrary.results.SVMediaError$a r9 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Throwable -> L6e
            if (r8 == r9) goto L71
            r7.getClass()     // Catch: java.lang.Throwable -> L6e
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r1.code()     // Catch: java.lang.Throwable -> L6e
            java.util.Objects.toString(r11)     // Catch: java.lang.Throwable -> L6e
            boolean r11 = Nj.H.g(r12)     // Catch: java.lang.Throwable -> L6e
            if (r11 == 0) goto L136
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r1.code()     // Catch: java.lang.Throwable -> L6e
            kotlin.jvm.internal.l.f(r11, r4)     // Catch: java.lang.Throwable -> L6e
            r7.a1(r11)     // Catch: java.lang.Throwable -> L6e
            goto L136
        L6e:
            r11 = r12
            goto Lf4
        L71:
            r7.getClass()     // Catch: java.lang.Throwable -> L6e
            Ck.D r1 = new Ck.D     // Catch: java.lang.Throwable -> L6e
            r8 = 2
            r1.<init>(r7, r8)     // Catch: java.lang.Throwable -> L6e
            r7.b1(r1)     // Catch: java.lang.Throwable -> L6e
            com.apple.android.music.library2.LibraryViewModel r1 = r7.getLibraryViewModel()     // Catch: java.lang.Throwable -> L6e
            r11.f44219b = r12     // Catch: java.lang.Throwable -> L6e
            r11.f44218a = r5     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r11 = r1.reinitializeMediaLibraryInstance$app_fuseRelease(r11)     // Catch: java.lang.Throwable -> L6e
            if (r11 != r0) goto L8c
        L8b:
            return r0
        L8c:
            r10 = r12
            r12 = r11
            r11 = r10
        L8f:
            com.apple.android.medialibrary.results.SVMediaError r12 = (com.apple.android.medialibrary.results.SVMediaError) r12     // Catch: java.lang.Throwable -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r12.code()     // Catch: java.lang.Throwable -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Throwable -> Lf4
            if (r0 == r1) goto L136
            r7.getClass()     // Catch: java.lang.Throwable -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r12.code()     // Catch: java.lang.Throwable -> Lf4
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r12.code()     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r0 = r0.name()     // Catch: java.lang.Throwable -> Lf4
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> Lf4
            if (r1 == 0) goto Lbc
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1     // Catch: java.lang.Throwable -> Lf4
            boolean r1 = r1.E()     // Catch: java.lang.Throwable -> Lf4
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> Lf4
            goto Lbd
        Lbc:
            r1 = r2
        Lbd:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf4
            r5.<init>()     // Catch: java.lang.Throwable -> Lf4
            r5.append(r0)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r0 = "/ "
            r5.append(r0)     // Catch: java.lang.Throwable -> Lf4
            r5.append(r1)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Lf4
            p080dc.c.d(r3, r0, r6)     // Catch: java.lang.Throwable -> Lf4
            boolean r0 = Nj.H.g(r11)     // Catch: java.lang.Throwable -> Lf4
            if (r0 == 0) goto L136
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> Lf4
            if (r0 == 0) goto Le9
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0     // Catch: java.lang.Throwable -> Lf4
            boolean r0 = r0.E()     // Catch: java.lang.Throwable -> Lf4
            if (r0 != r6) goto Le9
            goto L136
        Le9:
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r12.code()     // Catch: java.lang.Throwable -> Lf4
            kotlin.jvm.internal.l.f(r12, r4)     // Catch: java.lang.Throwable -> Lf4
            r7.a1(r12)     // Catch: java.lang.Throwable -> Lf4
            goto L136
        Lf4:
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 == 0) goto L104
            com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12
            boolean r12 = r12.E()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
        L104:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Error.. "
            r12.<init>(r0)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            p080dc.c.d(r3, r12, r6)
            r7.getClass()
            boolean r11 = Nj.H.g(r11)
            if (r11 == 0) goto L133
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 == 0) goto L12d
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            boolean r11 = r11.E()
            if (r11 != r6) goto L12d
            goto L133
        L12d:
            com.apple.android.medialibrary.results.SVMediaError$a r11 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r7.a1(r11)
            goto L136
        L133:
            r7.U()
        L136:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
