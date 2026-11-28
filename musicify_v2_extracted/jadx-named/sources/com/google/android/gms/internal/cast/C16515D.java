package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicInteger;
import p170I.C2157v1;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16515D {

    /* JADX INFO: renamed from: a */
    public final long f54317a;

    /* JADX INFO: renamed from: b */
    public long f54318b;

    /* JADX INFO: renamed from: c */
    public long f54319c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f54320d;

    /* JADX INFO: renamed from: e */
    public final int f54321e;

    public C16515D(C2157v1 c2157v1) {
        this.f54321e = c2157v1.f6976a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f54317a = jCurrentTimeMillis;
        this.f54318b = jCurrentTimeMillis;
        this.f54320d = new AtomicInteger(1);
    }
}
