package E1;

import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f3105b;

    public Y(C7015c c7015c, B b10) {
        this.f3104a = c7015c;
        this.f3105b = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y10 = (Y) obj;
        return kotlin.jvm.internal.l.c(this.f3104a, y10.f3104a) && kotlin.jvm.internal.l.c(this.f3105b, y10.f3105b);
    }

    public final int hashCode() {
        return this.f3105b.hashCode() + (this.f3104a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f3104a) + ", offsetMapping=" + this.f3105b + ')';
    }
}
