package com.apple.android.mediaservices.utils;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f37835a;

    public b() {
        this(null);
    }

    public final M a() {
        M m10 = this.f37835a;
        if (m10 != null) {
            return m10;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean b() {
        return this.f37835a == null;
    }

    public b(M m10) {
        this.f37835a = m10;
    }
}
