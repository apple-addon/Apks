package p311p0;

import F9.h;
import I8.a;
import U0.c;
import p024b0.F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f67550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P f67552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f67553d;

    public Q(F0 f10, long j10, P p8, boolean z10) {
        this.f67550a = f10;
        this.f67551b = j10;
        this.f67552c = p8;
        this.f67553d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return this.f67550a == q2.f67550a && c.b(this.f67551b, q2.f67551b) && this.f67552c == q2.f67552c && this.f67553d == q2.f67553d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f67553d) + ((this.f67552c.hashCode() + h.b(this.f67550a.hashCode() * 31, 31, this.f67551b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f67550a);
        sb2.append(", position=");
        sb2.append((Object) c.h(this.f67551b));
        sb2.append(", anchor=");
        sb2.append(this.f67552c);
        sb2.append(", visible=");
        return a.a(sb2, this.f67553d, ')');
    }
}
