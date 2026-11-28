package com.google.android.gms.internal.cast;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16759g6 extends AbstractRunnableC16696Z5 {

    /* JADX INFO: renamed from: c */
    public final Callable f54580c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ RunnableFutureC16768h6 f54581d;

    public C16759g6(RunnableFutureC16768h6 runnableFutureC16768h6, Callable callable) {
        Objects.requireNonNull(runnableFutureC16768h6);
        this.f54581d = runnableFutureC16768h6;
        callable.getClass();
        this.f54580c = callable;
    }
}
