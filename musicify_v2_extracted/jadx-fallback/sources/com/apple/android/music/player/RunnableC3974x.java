package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3974x implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC6045o9 f47158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47159b;

    public /* synthetic */ RunnableC3974x(p338q8.AbstractC6045o9 r1, boolean r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f47158a = r1
            r0.f47159b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            q8.o9 r0 = r3.f47158a
            java.lang.Boolean r1 = r0.f73131a0
            boolean r3 = r3.f47159b
            if (r1 == 0) goto L14
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L13
            goto L14
        L13:
            return
        L14:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0.p0(r3)
            return
    }
}
