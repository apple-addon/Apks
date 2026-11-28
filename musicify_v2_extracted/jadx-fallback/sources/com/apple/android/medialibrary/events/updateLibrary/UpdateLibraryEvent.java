package com.apple.android.medialibrary.events.updateLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class UpdateLibraryEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.medialibrary.results.SVMediaError f37762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.medialibrary.results.h f37763c;

    public UpdateLibraryEvent(int r2) {
            r1 = this;
            r1.<init>()
            r1.f37761a = r2
            com.apple.android.medialibrary.results.SVMediaError r2 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r2.<init>(r0)
            r1.f37762b = r2
            com.apple.android.medialibrary.results.h r2 = new com.apple.android.medialibrary.results.h
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.NoReason
            r2.<init>(r0)
            r1.f37763c = r2
            return
    }

    public UpdateLibraryEvent(int r1, com.apple.android.medialibrary.results.SVMediaError r2, com.apple.android.medialibrary.results.h r3) {
            r0 = this;
            r0.<init>()
            r0.f37761a = r1
            r0.f37762b = r2
            r0.f37763c = r3
            return
    }

    public final boolean a() {
            r1 = this;
            r0 = 50
            int r1 = r1.f37761a
            if (r1 == r0) goto L15
            r0 = 51
            if (r1 == r0) goto L15
            r0 = 30
            if (r1 == r0) goto L15
            r0 = 31
            if (r1 != r0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }
}
