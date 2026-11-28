package p413Tf;

/* JADX INFO: renamed from: Tf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6459a<T> extends AbstractC6466h<T> {

    /* JADX INFO: renamed from: a */
    public static final C6459a<Object> f21735a = new C6459a<>();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f21735a;
    }

    @Override // p413Tf.AbstractC6466h
    /* JADX INFO: renamed from: a */
    public final T mo8690a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p413Tf.AbstractC6466h
    /* JADX INFO: renamed from: b */
    public final boolean mo8691b() {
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
