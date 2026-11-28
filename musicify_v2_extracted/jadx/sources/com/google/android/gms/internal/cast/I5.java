package com.google.android.gms.internal.cast;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I5 f52928d = new I5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f52929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f52930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I5 f52931c;

    public I5() {
        this.f52929a = null;
        this.f52930b = null;
    }

    public I5(Runnable runnable, Executor executor) {
        this.f52929a = runnable;
        this.f52930b = executor;
    }
}
