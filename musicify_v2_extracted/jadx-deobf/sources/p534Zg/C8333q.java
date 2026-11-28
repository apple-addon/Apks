package p534Zg;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p179I8.C2316a;

/* JADX INFO: renamed from: Zg.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8333q {

    /* JADX INFO: renamed from: a */
    public final String f28943a;

    /* JADX INFO: renamed from: b */
    public final int f28944b;

    /* JADX INFO: renamed from: c */
    public final int f28945c;

    /* JADX INFO: renamed from: d */
    public final boolean f28946d;

    public C8333q(String str, int i10, int i11, boolean z10) {
        this.f28943a = str;
        this.f28944b = i10;
        this.f28945c = i11;
        this.f28946d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8333q)) {
            return false;
        }
        C8333q c8333q = (C8333q) obj;
        return C19981l.m26521c(this.f28943a, c8333q.f28943a) && this.f28944b == c8333q.f28944b && this.f28945c == c8333q.f28945c && this.f28946d == c8333q.f28946d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f28945c, C2084W.m3470a(this.f28944b, this.f28943a.hashCode() * 31, 31), 31);
        boolean z10 = this.f28946d;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iM3470a + r10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f28943a);
        sb2.append(", pid=");
        sb2.append(this.f28944b);
        sb2.append(", importance=");
        sb2.append(this.f28945c);
        sb2.append(", isDefaultProcess=");
        return C2316a.m3648a(sb2, this.f28946d, ')');
    }
}
