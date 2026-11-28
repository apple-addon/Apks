package com.google.android.gms.internal.cast;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4407g6 extends Z5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f53141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RunnableFutureC4415h6 f53142d;

    public C4407g6(RunnableFutureC4415h6 runnableFutureC4415h6, Callable callable) {
        Objects.requireNonNull(runnableFutureC4415h6);
        this.f53142d = runnableFutureC4415h6;
        callable.getClass();
        this.f53141c = callable;
    }
}
