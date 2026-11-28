package com.apple.android.music.utils;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p496yb.d, Unit> f51169b;

    /* JADX WARN: Multi-variable type inference failed */
    public S(String str, p308oi.l<? super p496yb.d, Unit> lVar) {
        this.f51168a = str;
        this.f51169b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return kotlin.jvm.internal.l.c(this.f51168a, s10.f51168a) && kotlin.jvm.internal.l.c(this.f51169b, s10.f51169b);
    }

    public final int hashCode() {
        return this.f51169b.hashCode() + (this.f51168a.hashCode() * 31);
    }

    public final String toString() {
        return "Show(url=" + this.f51168a + ", dialogActionCallback=" + this.f51169b + ")";
    }
}
