package p101Ed;

import p195J3.C2446B;

/* JADX INFO: renamed from: Ed.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1061c {

    /* JADX INFO: renamed from: a */
    public final String f3371a;

    public C1061c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f3371a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061c)) {
            return false;
        }
        return this.f3371a.equals(((C1061c) obj).f3371a);
    }

    public final int hashCode() {
        return this.f3371a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("Encoding{name=\""), this.f3371a, "\"}");
    }
}
