package p808p1;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: p1.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21451h1 {

    /* JADX INFO: renamed from: a */
    public final String f69612a;

    /* JADX INFO: renamed from: b */
    public final Object f69613b;

    public C21451h1(Object obj, String str) {
        this.f69612a = str;
        this.f69613b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21451h1)) {
            return false;
        }
        C21451h1 c21451h1 = (C21451h1) obj;
        return C19981l.m26521c(this.f69612a, c21451h1.f69612a) && C19981l.m26521c(this.f69613b, c21451h1.f69613b);
    }

    public final int hashCode() {
        int iHashCode = this.f69612a.hashCode() * 31;
        Object obj = this.f69613b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "ValueElement(name=" + this.f69612a + ", value=" + this.f69613b + ')';
    }
}
