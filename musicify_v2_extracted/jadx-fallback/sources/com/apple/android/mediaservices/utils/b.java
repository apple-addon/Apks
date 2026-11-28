package com.apple.android.mediaservices.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f37835a;

    public b() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public b(M r1) {
            r0 = this;
            r0.<init>()
            r0.f37835a = r1
            return
    }

    public final M a() {
            r1 = this;
            M r1 = r1.f37835a
            if (r1 == 0) goto L5
            return r1
        L5:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "No value present"
            r1.<init>(r0)
            throw r1
    }

    public final boolean b() {
            r0 = this;
            M r0 = r0.f37835a
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
