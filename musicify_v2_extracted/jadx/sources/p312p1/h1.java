package p312p1;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f67928b;

    public h1(Object obj, String str) {
        this.f67927a = str;
        this.f67928b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return l.c(this.f67927a, h1Var.f67927a) && l.c(this.f67928b, h1Var.f67928b);
    }

    public final int hashCode() {
        int iHashCode = this.f67927a.hashCode() * 31;
        Object obj = this.f67928b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "ValueElement(name=" + this.f67927a + ", value=" + this.f67928b + ')';
    }
}
