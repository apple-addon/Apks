package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC17111a implements Callable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C16930A f55118a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C17119b c17119b = this.f55118a.f54823d;
        C17134c6 c17134c6 = new C17134c6("internal.registerCallback");
        c17134c6.f55150c = c17119b;
        return c17134c6;
    }
}
