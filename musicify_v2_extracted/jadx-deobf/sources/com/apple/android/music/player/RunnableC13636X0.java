package com.apple.android.music.player;

import p829q8.AbstractC22500k9;

/* JADX INFO: renamed from: com.apple.android.music.player.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13636X0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC22500k9 f47561a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f47562b;

    public RunnableC13636X0(AbstractC22500k9 abstractC22500k9, boolean z10, int i10) {
        this.f47561a = abstractC22500k9;
        this.f47562b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC22500k9 abstractC22500k9 = this.f47561a;
        Boolean bool = abstractC22500k9.f74510c0;
        boolean z10 = this.f47562b;
        if (bool == null || bool.booleanValue() != z10) {
            int i10 = C13632V0.f47514D;
            abstractC22500k9.mo28964p0(Boolean.valueOf(z10));
        }
    }
}
