package p020ai;

import java.io.Serializable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f29119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f29120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f29121c;

    public u(A a10, B b10, C c10) {
        this.f29119a = a10;
        this.f29120b = b10;
        this.f29121c = c10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return l.c(this.f29119a, uVar.f29119a) && l.c(this.f29120b, uVar.f29120b) && l.c(this.f29121c, uVar.f29121c);
    }

    public final int hashCode() {
        A a10 = this.f29119a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f29120b;
        int iHashCode2 = (iHashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.f29121c;
        return iHashCode2 + (c10 != null ? c10.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f29119a + ", " + this.f29120b + ", " + this.f29121c + ')';
    }
}
