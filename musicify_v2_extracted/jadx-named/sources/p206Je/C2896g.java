package p206Je;

/* JADX INFO: renamed from: Je.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2896g extends AbstractC2898i {

    /* JADX INFO: renamed from: a */
    public static final C2896g f9466a = new C2896g();

    @Override // p206Je.AbstractC2898i
    /* JADX INFO: renamed from: a */
    public final Object mo4730a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p206Je.AbstractC2898i
    /* JADX INFO: renamed from: b */
    public final boolean mo4731b() {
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
