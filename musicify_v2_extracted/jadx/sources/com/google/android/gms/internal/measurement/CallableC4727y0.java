package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC4727y0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        e6 e6Var = new e6("internal.platform");
        e6Var.f53815b.put("getVersion", new C4573c("getVersion", 0));
        return e6Var;
    }
}
