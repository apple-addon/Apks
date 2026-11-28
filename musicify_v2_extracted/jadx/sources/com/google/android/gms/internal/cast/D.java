package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f52882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f52883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f52884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52885e;

    public D(I.v1 v1Var) {
        this.f52885e = v1Var.f6908a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f52881a = jCurrentTimeMillis;
        this.f52882b = jCurrentTimeMillis;
        this.f52884d = new AtomicInteger(1);
    }
}
