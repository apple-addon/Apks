package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC4559a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ A f53674a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C4566b c4566b = this.f53674a.f53382d;
        c6 c6Var = new c6("internal.registerCallback");
        c6Var.f53706c = c4566b;
        return c6Var;
    }
}
