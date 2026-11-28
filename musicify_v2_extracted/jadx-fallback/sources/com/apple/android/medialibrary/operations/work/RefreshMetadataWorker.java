package com.apple.android.medialibrary.operations.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefreshMetadataWorker extends androidx.work.Worker implements Dh.e<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f37798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CountDownLatch f37799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37800c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.operations.work.RefreshMetadataWorker f37801a;

        public a(com.apple.android.medialibrary.operations.work.RefreshMetadataWorker r1) {
                r0 = this;
                r0.<init>()
                r0.f37801a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
                java.lang.String r0 = "mediaError"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()
                java.util.Objects.toString(r0)
                r2.toString()
                com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
                com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r2 != r0) goto L1b
                r2 = 1
                goto L1c
            L1b:
                r2 = 0
            L1c:
                com.apple.android.medialibrary.operations.work.RefreshMetadataWorker r1 = r1.f37801a
                r1.f37800c = r2
                java.util.concurrent.CountDownLatch r1 = r1.f37799b
                r1.countDown()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.operations.work.RefreshMetadataWorker f37802a;

        public b(com.apple.android.medialibrary.operations.work.RefreshMetadataWorker r1) {
                r0 = this;
                r0.<init>()
                r0.f37802a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                r2.getLocalizedMessage()
                com.apple.android.medialibrary.operations.work.RefreshMetadataWorker r1 = r1.f37802a
                java.util.concurrent.CountDownLatch r1 = r1.f37799b
                r1.countDown()
                return
        }
    }

    public RefreshMetadataWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            r3 = 1
            r2.<init>(r3)
            r1.f37799b = r2
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.name()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r2 != r0) goto L19
            r1.h()
            Hh.i r1 = r1.f37798a
            if (r1 == 0) goto L29
            Eh.b.a(r1)
            return
        L19:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r2 != r0) goto L29
            Hh.i r2 = r1.f37798a
            if (r2 == 0) goto L24
            Eh.b.a(r2)
        L24:
            java.util.concurrent.CountDownLatch r1 = r1.f37799b
            r1.countDown()
        L29:
            return
    }

    @Override // androidx.work.Worker
    @android.annotation.SuppressLint({"ApplySharedPref"})
    public final androidx.work.c.a doWork() {
            r7 = this;
            android.content.SharedPreferences r0 = r7.g()
            java.lang.String r1 = "lastExecutedForRevision"
            r2 = 0
            int r0 = r0.getInt(r1, r2)
            android.content.SharedPreferences r3 = r7.g()
            java.lang.String r4 = "inProgressRevision"
            int r2 = r3.getInt(r4, r2)
            r3 = 2
            if (r2 != r3) goto L33
            java.lang.Exception r5 = new java.lang.Exception
            java.lang.String r6 = "RefreshMetadataWorker last execution did not finish "
            java.lang.String r6 = F9.c.a(r2, r6)
            r5.<init>(r6)
            r5.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r6 == 0) goto L33
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r6.recordException(r5)
        L33:
            if (r0 == r3) goto La3
            if (r2 == r3) goto La3
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L43
            r2 = r0
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            goto L44
        L43:
            r2 = 0
        L44:
            java.util.Objects.toString(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r2 == r5) goto L9d
            if (r0 == 0) goto L9d
            if (r2 != 0) goto L50
            goto L9d
        L50:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r2 != r5) goto L58
            r7.h()
            goto L6a
        L58:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Oh.f r2 = Wh.a.f25062c
            Xh.c r0 = r0.f37786p
            Kh.u r0 = r0.l(r2)
            Fh.a$j r2 = Fh.a.f4432e
            Hh.i r0 = r0.j(r7, r2)
            r7.f37798a = r0
        L6a:
            java.util.concurrent.CountDownLatch r0 = r7.f37799b
            r0.await()
            android.content.SharedPreferences r0 = r7.g()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.remove(r4)
            r0.commit()
            boolean r0 = r7.f37800c
            if (r0 == 0) goto L97
            android.content.SharedPreferences r7 = r7.g()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            android.content.SharedPreferences$Editor r7 = r7.putInt(r1, r3)
            r7.commit()
            androidx.work.c$a$c r7 = new androidx.work.c$a$c
            r7.<init>()
            return r7
        L97:
            androidx.work.c$a$b r7 = new androidx.work.c$a$b
            r7.<init>()
            return r7
        L9d:
            androidx.work.c$a$b r7 = new androidx.work.c$a$b
            r7.<init>()
            return r7
        La3:
            androidx.work.c$a$c r7 = new androidx.work.c$a$c
            r7.<init>()
            return r7
    }

    public final android.content.SharedPreferences g() {
            r2 = this;
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "refresh_metadata_prefs"
            r1 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r1)
            java.lang.String r0 = "getSharedPreferences(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public final void h() {
            r5 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Lc
            java.util.concurrent.CountDownLatch r5 = r5.f37799b
            r5.countDown()
            return
        Lc:
            android.content.SharedPreferences r1 = r5.g()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r2 = "inProgressRevision"
            r3 = 2
            android.content.SharedPreferences$Editor r1 = r1.putInt(r2, r3)
            r1.commit()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r1 = r0.isReady()
            if (r1 == 0) goto L69
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r0.f37778g
            I6.x r2 = new I6.x
            E5.b r3 = r0.f37776e
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            java.lang.String r4 = "x"
            r2.<init>(r3, r4, r0)
            r2.f7364f = r1
            java.util.concurrent.ExecutorService r1 = I6.V.f7270e
            Oh.o r3 = Wh.a.f25060a
            Oh.d r3 = new Oh.d
            r3.<init>(r1)
            Mh.o r1 = r2.l(r3)
            G6.i r3 = new G6.i
            E6.a r0 = r0.f37775d
            r3.<init>(r2, r0)
            Mh.f r4 = new Mh.f
            r4.<init>(r1, r3)
            G6.h r1 = new G6.h
            r1.<init>(r2, r0)
            Mh.d r3 = new Mh.d
            r3.<init>(r4, r1)
            G6.j r1 = new G6.j
            r1.<init>(r2, r0)
            Mh.g r0 = new Mh.g
            r0.<init>(r3, r1)
            goto L82
        L69:
            A6.b r1 = new A6.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to Lookup and Refresh Catalog Items in Library because the library is not Ready and Writable yet."
            r2.<init>(r3)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            Mh.h r0 = p522zh.m.e(r1)
        L82:
            Oh.f r1 = Wh.a.f25062c
            Mh.m r0 = r0.i(r1)
            com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$a r1 = new com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$a
            r1.<init>(r5)
            com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$b r2 = new com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$b
            r2.<init>(r5)
            r0.j(r1, r2)
            return
    }
}
