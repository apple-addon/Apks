package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f39620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39621b;

    public i(h error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f39620a = error;
    }

    public final h a() {
        if (this.f39621b) {
            return null;
        }
        this.f39621b = true;
        return this.f39620a;
    }
}
