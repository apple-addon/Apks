package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends Tf.h<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f21496a;

    public m(T r1) {
            r0 = this;
            r0.<init>()
            r0.f21496a = r1
            return
    }

    @Override // Tf.h
    public final T a() {
            r0 = this;
            T r0 = r0.f21496a
            return r0
    }

    @Override // Tf.h
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Tf.m
            if (r0 == 0) goto Lf
            Tf.m r2 = (Tf.m) r2
            T r1 = r1.f21496a
            T r2 = r2.f21496a
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            T r1 = r1.f21496a
            int r1 = r1.hashCode()
            r0 = 1502476572(0x598df91c, float:4.995234E15)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            T r2 = r2.f21496a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r0 = r2.length()
            int r0 = r0 + 13
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Optional.of("
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
