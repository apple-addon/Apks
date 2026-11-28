package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final W f54044d = new W();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f54045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f54046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public W f54047c;

    public W() {
        this.f54045a = null;
        this.f54046b = null;
    }

    public W(Runnable runnable, Executor executor) {
        this.f54045a = runnable;
        this.f54046b = executor;
    }
}
