package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43744b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f43743a = r2
            r0.f43744b = r1
            r0.<init>()
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r1 = this;
            int r0 = r1.f43743a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f43744b
            com.apple.android.medialibrary.library.MediaLibrary r1 = (com.apple.android.medialibrary.library.MediaLibrary) r1
            boolean r1 = r1.isReady()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L12:
            java.lang.Object r1 = r1.f43744b
            com.apple.android.music.library.LibraryBaseViewModel r1 = (com.apple.android.music.library.LibraryBaseViewModel) r1
            java.lang.Boolean r1 = com.apple.android.music.library.LibraryBaseViewModel.f(r1)
            return r1
    }
}
