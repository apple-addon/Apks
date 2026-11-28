package L;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11307b = new a("text/*");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11308c = new a("*/*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11309a;

    public a(String str) {
        this.f11309a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return l.c(this.f11309a, ((a) obj).f11309a);
    }

    public final int hashCode() {
        return this.f11309a.hashCode();
    }

    public final String toString() {
        return B.a(new StringBuilder("MediaType(representation='"), this.f11309a, "')");
    }
}
