package com.apple.android.music.player;

import p829q8.AbstractC22569o9;

/* JADX INFO: renamed from: com.apple.android.music.player.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC13901x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC22569o9 f48437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f48438b;

    public /* synthetic */ RunnableC13901x(AbstractC22569o9 abstractC22569o9, boolean z10, int i10) {
        this.f48437a = abstractC22569o9;
        this.f48438b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC22569o9 abstractC22569o9 = this.f48437a;
        Boolean bool = abstractC22569o9.f74839a0;
        boolean z10 = this.f48438b;
        if (bool == null || !bool.equals(Boolean.valueOf(z10))) {
            abstractC22569o9.mo29008p0(Boolean.valueOf(z10));
        }
    }
}
