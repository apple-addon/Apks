package ai;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ai.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8544u<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final A f29533a;

    /* JADX INFO: renamed from: b */
    public final B f29534b;

    /* JADX INFO: renamed from: c */
    public final C f29535c;

    public C8544u(A a10, B b10, C c10) {
        this.f29533a = a10;
        this.f29534b = b10;
        this.f29535c = c10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8544u)) {
            return false;
        }
        C8544u c8544u = (C8544u) obj;
        return C19981l.m26521c(this.f29533a, c8544u.f29533a) && C19981l.m26521c(this.f29534b, c8544u.f29534b) && C19981l.m26521c(this.f29535c, c8544u.f29535c);
    }

    public final int hashCode() {
        A a10 = this.f29533a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f29534b;
        int iHashCode2 = (iHashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.f29535c;
        return iHashCode2 + (c10 != null ? c10.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f29533a + ", " + this.f29534b + ", " + this.f29535c + ')';
    }
}
