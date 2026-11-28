package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.viewmodel.h f39620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39621b;

    public i(com.apple.android.music.collection.mediaapi.viewmodel.h r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f39620a = r2
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.h a() {
            r1 = this;
            boolean r0 = r1.f39621b
            if (r0 == 0) goto L6
            r1 = 0
            return r1
        L6:
            r0 = 1
            r1.f39621b = r0
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = r1.f39620a
            return r1
    }
}
