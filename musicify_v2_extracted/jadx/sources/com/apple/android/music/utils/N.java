package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.a f51154a;

    public N(p139g7.a aVar) {
        this.f51154a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N) && kotlin.jvm.internal.l.c(this.f51154a, ((N) obj).f51154a);
    }

    public final int hashCode() {
        return this.f51154a.hashCode();
    }

    public final String toString() {
        return "Show(dialogState=" + this.f51154a + ")";
    }
}
