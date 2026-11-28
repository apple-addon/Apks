package bi;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bi.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10049A<T> {

    /* JADX INFO: renamed from: a */
    public final int f36769a;

    /* JADX INFO: renamed from: b */
    public final T f36770b;

    public C10049A(int i10, T t9) {
        this.f36769a = i10;
        this.f36770b = t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10049A)) {
            return false;
        }
        C10049A c10049a = (C10049A) obj;
        return this.f36769a == c10049a.f36769a && C19981l.m26521c(this.f36770b, c10049a.f36770b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f36769a) * 31;
        T t9 = this.f36770b;
        return iHashCode + (t9 == null ? 0 : t9.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f36769a + ", value=" + this.f36770b + ')';
    }
}
