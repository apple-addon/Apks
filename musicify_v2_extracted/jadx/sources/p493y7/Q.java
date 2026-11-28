package p493y7;

import F9.j;
import Sb.J5;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f84941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f84942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J5 f84943c;

    public Q(F mode, boolean z10, J5 selectionState) {
        l.g(mode, "mode");
        l.g(selectionState, "selectionState");
        this.f84941a = mode;
        this.f84942b = z10;
        this.f84943c = selectionState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return l.c(this.f84941a, q2.f84941a) && this.f84942b == q2.f84942b && this.f84943c == q2.f84943c;
    }

    public final int hashCode() {
        return this.f84943c.hashCode() + j.b(this.f84941a.hashCode() * 31, 31, this.f84942b);
    }

    public final String toString() {
        return "TrackRowSignals(mode=" + this.f84941a + ", isPlaying=" + this.f84942b + ", selectionState=" + this.f84943c + ")";
    }
}
