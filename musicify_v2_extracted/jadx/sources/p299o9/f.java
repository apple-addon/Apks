package p299o9;

import F9.h;
import G8.m;
import I.W;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f67107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f67109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f67110e;

    public f(String id2, String jsonValue, int i10, long j10, int i11) {
        l.g(id2, "id");
        l.g(jsonValue, "jsonValue");
        this.f67106a = id2;
        this.f67107b = jsonValue;
        this.f67108c = i10;
        this.f67109d = j10;
        this.f67110e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f67106a, fVar.f67106a) && l.c(this.f67107b, fVar.f67107b) && this.f67108c == fVar.f67108c && this.f67109d == fVar.f67109d && this.f67110e == fVar.f67110e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f67110e) + h.b(W.a(this.f67108c, C.a(this.f67106a.hashCode() * 31, 31, this.f67107b), 31), 31, this.f67109d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CachedAudioAnalysis(id=");
        sb2.append(this.f67106a);
        sb2.append(", jsonValue=");
        sb2.append(this.f67107b);
        sb2.append(", source=");
        sb2.append(this.f67108c);
        sb2.append(", timestamp=");
        sb2.append(this.f67109d);
        sb2.append(", hasFades=");
        return m.b(this.f67110e, ")", sb2);
    }
}
