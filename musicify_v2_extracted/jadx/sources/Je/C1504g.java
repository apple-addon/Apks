package Je;

/* JADX INFO: renamed from: Je.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1504g extends AbstractC1506i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1504g f9354a = new C1504g();

    @Override // Je.AbstractC1506i
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // Je.AbstractC1506i
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
