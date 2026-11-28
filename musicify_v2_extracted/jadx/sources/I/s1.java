package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s1<V extends AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f6856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f6857b;

    public s1() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s1(AbstractC1262s abstractC1262s, B b10) {
        this.f6856a = abstractC1262s;
        this.f6857b = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return kotlin.jvm.internal.l.c(this.f6856a, s1Var.f6856a) && kotlin.jvm.internal.l.c(this.f6857b, s1Var.f6857b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.f6857b.hashCode() + (this.f6856a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f6856a + ", easing=" + this.f6857b + ", arcMode=ArcMode(value=0))";
    }
}
