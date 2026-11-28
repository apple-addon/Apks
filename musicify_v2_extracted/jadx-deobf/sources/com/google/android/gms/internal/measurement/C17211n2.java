package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17211n2 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17190k2 f55271a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17211n2(C17190k2 c17190k2) {
        super(null);
        this.f55271a = c17190k2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f55271a.f55238a.set(true);
    }
}
