package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends h<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f21496a;

    public m(T t9) {
        this.f21496a = t9;
    }

    @Override // Tf.h
    public final T a() {
        return this.f21496a;
    }

    @Override // Tf.h
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f21496a.equals(((m) obj).f21496a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21496a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21496a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
