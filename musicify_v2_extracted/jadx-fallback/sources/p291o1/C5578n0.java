package p291o1;

/* JADX INFO: renamed from: o1.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5578n0 implements java.util.Comparator<p291o1.E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p291o1.C5578n0 f66787a = null;

    static {
            o1.n0 r0 = new o1.n0
            r0.<init>()
            p291o1.C5578n0.f66787a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(p291o1.E r2, p291o1.E r3) {
            r1 = this;
            o1.E r2 = (p291o1.E) r2
            o1.E r3 = (p291o1.E) r3
            int r1 = r3.f66470Q
            int r0 = r2.f66470Q
            int r1 = kotlin.jvm.internal.l.h(r1, r0)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            int r1 = r2.hashCode()
            int r2 = r3.hashCode()
            int r1 = kotlin.jvm.internal.l.h(r1, r2)
            return r1
    }
}
