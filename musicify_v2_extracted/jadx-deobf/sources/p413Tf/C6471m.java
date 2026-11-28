package p413Tf;

/* JADX INFO: renamed from: Tf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6471m<T> extends AbstractC6466h<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final T f21762a;

    public C6471m(T t9) {
        this.f21762a = t9;
    }

    @Override // p413Tf.AbstractC6466h
    /* JADX INFO: renamed from: a */
    public final T mo8690a() {
        return this.f21762a;
    }

    @Override // p413Tf.AbstractC6466h
    /* JADX INFO: renamed from: b */
    public final boolean mo8691b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6471m) {
            return this.f21762a.equals(((C6471m) obj).f21762a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21762a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21762a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
