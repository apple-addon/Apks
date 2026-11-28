package p291o1;

/* JADX INFO: renamed from: o1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5577n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p291o1.C5577n.a f66786a = null;

    /* JADX INFO: renamed from: o1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Comparator<p291o1.E> {
        @Override // java.util.Comparator
        public final int compare(p291o1.E r2, p291o1.E r3) {
                r1 = this;
                o1.E r2 = (p291o1.E) r2
                o1.E r3 = (p291o1.E) r3
                int r1 = r2.f66470Q
                int r0 = r3.f66470Q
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

    static {
            o1.n$a r0 = new o1.n$a
            r0.<init>()
            p291o1.C5577n.f66786a = r0
            return
    }
}
