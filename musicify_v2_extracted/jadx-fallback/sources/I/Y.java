package I;

import Aj.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y<T, E extends Aj.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.B<E> f6691c;

    public Y() {
            r1 = this;
            r1.<init>()
            r0 = 300(0x12c, float:4.2E-43)
            r1.f6689a = r0
            F.B r0 = F.C1104l.f3644a
            F.B r0 = new F.B
            r0.<init>()
            r1.f6691c = r0
            return
    }

    public final Aj.C a(int r2, java.lang.Object r3) {
            r1 = this;
            I.X$a r0 = new I.X$a
            r0.<init>(r3)
            F.B<E extends Aj.C> r1 = r1.f6691c
            r1.i(r2, r0)
            return r0
    }
}
