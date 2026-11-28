package com.airbnb.epoxy;

import android.os.Handler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncEpoxyController extends AbstractC10449r {
    public AsyncEpoxyController() {
        this(true);
    }

    private static Handler getHandler(boolean z10) {
        return z10 ? C10447q.m14964a() : C10447q.f38107a;
    }

    public AsyncEpoxyController(boolean z10) {
        this(z10, z10);
    }

    public AsyncEpoxyController(boolean z10, boolean z11) {
        super(getHandler(z10), getHandler(z11));
    }
}
