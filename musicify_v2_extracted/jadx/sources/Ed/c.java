package Ed;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3365a;

    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f3365a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f3365a.equals(((c) obj).f3365a);
    }

    public final int hashCode() {
        return this.f3365a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return B.a(new StringBuilder("Encoding{name=\""), this.f3365a, "\"}");
    }
}
