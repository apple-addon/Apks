package com.apple.android.mediaservices.utils;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.apple.android.mediaservices.utils.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10530b<M> {

    /* JADX INFO: renamed from: a */
    public final M f38430a;

    public C10530b() {
        this(null);
    }

    /* JADX INFO: renamed from: a */
    public final M m15174a() {
        M m10 = this.f38430a;
        if (m10 != null) {
            return m10;
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15175b() {
        return this.f38430a == null;
    }

    public C10530b(M m10) {
        this.f38430a = m10;
    }
}
