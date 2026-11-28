package p970y7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p389Sb.EnumC5891J5;

/* JADX INFO: renamed from: y7.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25306Q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25295F f86828a;

    /* JADX INFO: renamed from: b */
    public final boolean f86829b;

    /* JADX INFO: renamed from: c */
    public final EnumC5891J5 f86830c;

    public C25306Q(InterfaceC25295F mode, boolean z10, EnumC5891J5 selectionState) {
        C19981l.m26525g(mode, "mode");
        C19981l.m26525g(selectionState, "selectionState");
        this.f86828a = mode;
        this.f86829b = z10;
        this.f86830c = selectionState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25306Q)) {
            return false;
        }
        C25306Q c25306q = (C25306Q) obj;
        return C19981l.m26521c(this.f86828a, c25306q.f86828a) && this.f86829b == c25306q.f86829b && this.f86830c == c25306q.f86830c;
    }

    public final int hashCode() {
        return this.f86830c.hashCode() + C1364j.m2296b(this.f86828a.hashCode() * 31, 31, this.f86829b);
    }

    public final String toString() {
        return "TrackRowSignals(mode=" + this.f86828a + ", isPlaying=" + this.f86829b + ", selectionState=" + this.f86830c + ")";
    }
}
