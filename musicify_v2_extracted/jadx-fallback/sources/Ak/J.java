package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements Ak.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ak.J f632a = null;

    static {
            Ak.J r0 = new Ak.J
            r0.<init>()
            Ak.J.f632a = r0
            return
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.Class<? extends java.lang.annotation.Annotation> annotationType() {
            r0 = this;
            java.lang.Class<Ak.I> r0 = Ak.I.class
            return r0
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof Ak.I
            return r0
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "@"
            r1.<init>(r0)
            java.lang.Class<Ak.I> r0 = Ak.I.class
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = "()"
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
