package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K9.a f39644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f39645c;

    public t(String str, K9.a aVar, Integer num) {
        this.f39643a = str;
        this.f39644b = aVar;
        this.f39645c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.l.c(this.f39643a, tVar.f39643a) && this.f39644b == tVar.f39644b && kotlin.jvm.internal.l.c(this.f39645c, tVar.f39645c);
    }

    public final int hashCode() {
        String str = this.f39643a;
        int iHashCode = (this.f39644b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Integer num = this.f39645c;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "QueryMetricsEvent(query=" + this.f39643a + ", action=" + this.f39644b + ", index=" + this.f39645c + ")";
    }
}
