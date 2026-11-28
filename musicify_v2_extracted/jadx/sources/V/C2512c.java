package V;

/* JADX INFO: renamed from: V.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2512c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23115a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2512c) {
            return this.f23115a == ((C2512c) obj).f23115a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23115a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f23115a + ')';
    }
}
