package com.google.android.gms.internal.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16834p0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16852r0 f54678a;

    public C16834p0(C16852r0 c16852r0) {
        Objects.requireNonNull(c16852r0);
        this.f54678a = c16852r0;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f54678a.m20644b();
    }
}
