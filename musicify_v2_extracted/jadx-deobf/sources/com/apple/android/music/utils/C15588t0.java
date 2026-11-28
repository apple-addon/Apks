package com.apple.android.music.utils;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.utils.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15588t0<F, S> {

    /* JADX INFO: renamed from: a */
    public final F f52818a;

    /* JADX INFO: renamed from: b */
    public Serializable f52819b;

    /* JADX WARN: Multi-variable type inference failed */
    public C15588t0(Serializable serializable, Object obj) {
        this.f52818a = obj;
        this.f52819b = serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15588t0)) {
            return false;
        }
        C15588t0 c15588t0 = (C15588t0) obj;
        return C19981l.m26521c(this.f52818a, c15588t0.f52818a) && C19981l.m26521c(this.f52819b, c15588t0.f52819b);
    }

    public final int hashCode() {
        F f10 = this.f52818a;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Serializable serializable = this.f52819b;
        return iHashCode + (serializable != null ? serializable.hashCode() : 0);
    }

    public final String toString() {
        return "MutablePair(first=" + this.f52818a + ", second=" + this.f52819b + ")";
    }
}
