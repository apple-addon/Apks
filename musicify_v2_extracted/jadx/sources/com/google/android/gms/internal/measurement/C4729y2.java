package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4729y2 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        C2.f53414j.incrementAndGet();
    }
}
