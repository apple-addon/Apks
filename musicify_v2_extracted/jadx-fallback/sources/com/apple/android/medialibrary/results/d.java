package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.apple.android.medialibrary.results.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f37818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f37819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f37820h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f37821j;

    public d(com.apple.android.music.model.CollectionItemView r4, com.apple.android.medialibrary.results.l r5, java.lang.String r6, long r7, int r9) {
            r3 = this;
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.ITEMS
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r5.m()
            r2 = 0
            r3.<init>(r0, r1, r2, r6)
            r3.f37818f = r4
            r3.f37819g = r5
            r3.f37820h = r7
            r3.f37821j = r9
            return
    }

    public static com.apple.android.medialibrary.results.d o(com.apple.android.music.model.CollectionItemView r7, com.apple.android.medialibrary.results.l r8, java.lang.String r9) {
            com.apple.android.medialibrary.results.d r0 = new com.apple.android.medialibrary.results.d
            r4 = 0
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r6)
            return r0
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.h()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L10
            com.apple.android.medialibrary.results.l r0 = r1.f37819g     // Catch: java.lang.Throwable -> Le
            B6.f r2 = r0.a(r2)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r2 = move-exception
            goto L13
        L10:
            r2 = 0
        L11:
            monitor-exit(r1)
            return r2
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized int c(long r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.h()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L10
            com.apple.android.medialibrary.results.l r0 = r1.f37819g     // Catch: java.lang.Throwable -> Le
            int r2 = r0.c(r2)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r2 = move-exception
            goto L13
        L10:
            r2 = -1
        L11:
            monitor-exit(r1)
            return r2
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized com.apple.android.music.model.CollectionItemView getItemAtIndex(int r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.h()     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L10
            com.apple.android.medialibrary.results.l r0 = r1.f37819g     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.model.CollectionItemView r2 = r0.getItemAtIndex(r2)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r2 = move-exception
            goto L13
        L10:
            r2 = 0
        L11:
            monitor-exit(r1)
            return r2
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized java.util.Vector<N6.k> n() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.h()     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L17
            com.apple.android.music.model.CollectionItemView r0 = r2.f37818f     // Catch: java.lang.Throwable -> L15
            int r0 = r0.getContentType()     // Catch: java.lang.Throwable -> L15
            r1 = 4
            if (r0 == r1) goto L17
            java.util.Vector r0 = super.n()     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r0 = move-exception
            goto L1a
        L17:
            r0 = 0
        L18:
            monitor-exit(r2)
            return r0
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c
    public final synchronized void release() {
            r1 = this;
            monitor-enter(r1)
            super.release()     // Catch: java.lang.Throwable -> L9
            r0 = 0
            r1.f37819g = r0     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return
        L9:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }
}
