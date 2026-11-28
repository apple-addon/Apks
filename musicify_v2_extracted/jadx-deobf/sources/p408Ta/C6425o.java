package p408Ta;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ta.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6425o {

    /* JADX INFO: renamed from: a */
    public final AbstractC6399b.d f21630a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6399b.d f21631b;

    public C6425o(AbstractC6399b.d dVar, AbstractC6399b.d dVar2) {
        this.f21630a = dVar;
        this.f21631b = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6425o)) {
            return false;
        }
        C6425o c6425o = (C6425o) obj;
        return C19981l.m26521c(this.f21630a, c6425o.f21630a) && C19981l.m26521c(this.f21631b, c6425o.f21631b);
    }

    public final int hashCode() {
        return this.f21631b.hashCode() + (this.f21630a.hashCode() * 31);
    }

    public final String toString() {
        return "HaloProperties(opacity=" + this.f21630a + ", widthCounter=" + this.f21631b + ")";
    }
}
