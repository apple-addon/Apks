package Zg;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28539d;

    public q(String str, int i10, int i11, boolean z10) {
        this.f28536a = str;
        this.f28537b = i10;
        this.f28538c = i11;
        this.f28539d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.l.c(this.f28536a, qVar.f28536a) && this.f28537b == qVar.f28537b && this.f28538c == qVar.f28538c && this.f28539d == qVar.f28539d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iA = W.a(this.f28538c, W.a(this.f28537b, this.f28536a.hashCode() * 31, 31), 31);
        boolean z10 = this.f28539d;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iA + r10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f28536a);
        sb2.append(", pid=");
        sb2.append(this.f28537b);
        sb2.append(", importance=");
        sb2.append(this.f28538c);
        sb2.append(", isDefaultProcess=");
        return I8.a.a(sb2, this.f28539d, ')');
    }
}
