package com.apple.android.medialibrary.operations.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DeorphaningWorker extends androidx.work.Worker implements Dh.e<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {
    public DeorphaningWorker(android.content.Context r1, androidx.work.WorkerParameters r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r5) throws java.lang.Throwable {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r5
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto La
            goto L99
        La:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            r0 = 0
            if (r4 != r5) goto L95
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L94
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r5 = r4.isReady()
            if (r5 == 0) goto L6c
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r4.f37778g
            I6.p r1 = new I6.p
            E5.b r2 = r4.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "p"
            r1.<init>(r2, r3, r4)
            r1.f7333f = r5
            com.apple.android.music.download.b r5 = r4.f37785o
            r1.f7334g = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            r2.<init>(r5)
            Mh.o r5 = r1.l(r2)
            G6.i r2 = new G6.i
            E6.a r4 = r4.f37775d
            r2.<init>(r1, r4)
            Mh.f r3 = new Mh.f
            r3.<init>(r5, r2)
            G6.h r5 = new G6.h
            r5.<init>(r1, r4)
            Mh.d r2 = new Mh.d
            r2.<init>(r3, r5)
            G6.j r5 = new G6.j
            r5.<init>(r1, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r2, r5)
            goto L85
        L6c:
            A6.b r5 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "deorphanLibraryItems error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
        L85:
            Oh.f r5 = Wh.a.f25062c
            Mh.m r4 = r4.i(r5)
            H6.a r5 = new H6.a
            r1 = 0
            r5.<init>(r1)
            r4.b(r5)
        L94:
            throw r0
        L95:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r4 == r5) goto L9a
        L99:
            return
        L9a:
            throw r0
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r0 = this;
            androidx.work.c$a$c r0 = new androidx.work.c$a$c
            r0.<init>()
            return r0
    }
}
