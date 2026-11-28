package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.a f51161a;

    public P(p139g7.a aVar) {
        this.f51161a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P) && kotlin.jvm.internal.l.c(this.f51161a, ((P) obj).f51161a);
    }

    public final int hashCode() {
        p139g7.a aVar = this.f51161a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "Show(dialogState=" + this.f51161a + ")";
    }
}
