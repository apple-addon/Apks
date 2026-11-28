package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends Tf.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Tf.a<java.lang.Object> f21469a = null;
    private static final long serialVersionUID = 0;

    static {
            Tf.a r0 = new Tf.a
            r0.<init>()
            Tf.a.f21469a = r0
            return
    }

    private java.lang.Object readResolve() {
            r0 = this;
            Tf.a<java.lang.Object> r0 = Tf.a.f21469a
            return r0
    }

    @Override // Tf.h
    public final T a() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Optional.get() cannot be called on an absent value"
            r1.<init>(r0)
            throw r1
    }

    @Override // Tf.h
    public final boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 2040732332(0x79a31aac, float:1.0586067E35)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Optional.absent()"
            return r0
    }
}
