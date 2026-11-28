package com.apple.android.music.utils;

import java.io.Serializable;

/* JADX INFO: renamed from: com.apple.android.music.utils.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4175t0<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f51435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f51436b;

    /* JADX WARN: Multi-variable type inference failed */
    public C4175t0(Serializable serializable, Object obj) {
        this.f51435a = obj;
        this.f51436b = serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4175t0)) {
            return false;
        }
        C4175t0 c4175t0 = (C4175t0) obj;
        return kotlin.jvm.internal.l.c(this.f51435a, c4175t0.f51435a) && kotlin.jvm.internal.l.c(this.f51436b, c4175t0.f51436b);
    }

    public final int hashCode() {
        F f10 = this.f51435a;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Serializable serializable = this.f51436b;
        return iHashCode + (serializable != null ? serializable.hashCode() : 0);
    }

    public final String toString() {
        return "MutablePair(first=" + this.f51435a + ", second=" + this.f51436b + ")";
    }
}
