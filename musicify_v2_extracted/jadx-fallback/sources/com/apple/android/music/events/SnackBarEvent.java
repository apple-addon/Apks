package com.apple.android.music.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackBarEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f43087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W7.d.c f43089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.view.View.OnClickListener> f43091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.ref.WeakReference<com.google.android.material.snackbar.Snackbar.a> f43092g;

    public SnackBarEvent(int r2) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r0.getResourceEntryName(r2)
            r1.f43086a = r2
            return
    }

    public SnackBarEvent(int r1, int r2, android.view.View.OnClickListener r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f43088c = r2
            if (r3 == 0) goto Le
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r3)
            r0.f43091f = r1
        Le:
            return
    }

    public SnackBarEvent(W7.d.c r3) {
            r2 = this;
            r2.<init>()
            r2.f43089d = r3
            r0 = 0
            r1 = 0
            java.lang.String r3 = r3.g(r1, r0)
            r2.f43087b = r3
            return
    }

    public SnackBarEvent(W7.d.c r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f43089d = r1
            r0.f43090e = r2
            return
    }

    public SnackBarEvent(W7.d.c r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r1.f43089d = r2
            r0 = 0
            java.lang.String r2 = r2.g(r0, r3)
            r1.f43087b = r2
            return
    }

    public SnackBarEvent(W7.d.c r1, java.lang.String r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f43089d = r1
            java.lang.String r1 = r1.g(r3, r2)
            r0.f43087b = r1
            return
    }

    public SnackBarEvent(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f43087b = r1
            return
    }
}
