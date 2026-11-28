package com.apple.android.music.player;

import p338q8.AbstractC5977k9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5977k9 f46291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f46292b;

    public X0(AbstractC5977k9 abstractC5977k9, boolean z10, int i10) {
        this.f46291a = abstractC5977k9;
        this.f46292b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC5977k9 abstractC5977k9 = this.f46291a;
        Boolean bool = abstractC5977k9.f72802c0;
        boolean z10 = this.f46292b;
        if (bool == null || bool.booleanValue() != z10) {
            int i10 = V0.f46246D;
            abstractC5977k9.p0(Boolean.valueOf(z10));
        }
    }
}
