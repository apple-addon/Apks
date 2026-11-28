package p408Ta;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ta.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6397a<T> {

    /* JADX INFO: renamed from: a */
    public final Enum f21521a;

    /* JADX INFO: renamed from: b */
    public final EnumC6401c f21522b;

    public C6397a(Enum r10, EnumC6401c status) {
        C19981l.m26525g(status, "status");
        this.f21521a = r10;
        this.f21522b = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6397a)) {
            return false;
        }
        C6397a c6397a = (C6397a) obj;
        return C19981l.m26521c(this.f21521a, c6397a.f21521a) && this.f21522b == c6397a.f21522b;
    }

    public final int hashCode() {
        Enum r10 = this.f21521a;
        return this.f21522b.hashCode() + ((r10 == null ? 0 : r10.hashCode()) * 31);
    }

    public final String toString() {
        return "AnimationPhase(state=" + this.f21521a + ", status=" + this.f21522b + ")";
    }
}
