package com.apple.android.music.player;

import p338q8.AbstractC6045o9;

/* JADX INFO: renamed from: com.apple.android.music.player.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3974x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC6045o9 f47158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47159b;

    public /* synthetic */ RunnableC3974x(AbstractC6045o9 abstractC6045o9, boolean z10, int i10) {
        this.f47158a = abstractC6045o9;
        this.f47159b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC6045o9 abstractC6045o9 = this.f47158a;
        Boolean bool = abstractC6045o9.f73131a0;
        boolean z10 = this.f47159b;
        if (bool == null || !bool.equals(Boolean.valueOf(z10))) {
            abstractC6045o9.p0(Boolean.valueOf(z10));
        }
    }
}
