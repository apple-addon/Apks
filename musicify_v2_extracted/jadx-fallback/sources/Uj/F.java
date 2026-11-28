package Uj;

import Uj.G;
import java.lang.Comparable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class F<T extends Uj.G & java.lang.Comparable<? super T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f22913b = null;
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f22914a;

    static {
            java.lang.Class<Uj.F> r0 = Uj.F.class
            java.lang.String r1 = "_size$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Uj.F.f22913b = r0
            return
    }

    public F() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void a(Nj.AbstractC1698f0.c r5) {
            r4 = this;
            r0 = r4
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
            r5.e(r0)
            T extends Uj.G & java.lang.Comparable<? super T>[] r0 = r4.f22914a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.F.f22913b
            if (r0 != 0) goto L12
            r0 = 4
            Uj.G[] r0 = new Uj.G[r0]
            r4.f22914a = r0
            goto L2c
        L12:
            int r2 = r1.get(r4)
            int r3 = r0.length
            if (r2 < r3) goto L2c
            int r2 = r1.get(r4)
            int r2 = r2 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            Uj.G[] r0 = (Uj.G[]) r0
            r4.f22914a = r0
        L2c:
            int r2 = r1.get(r4)
            int r3 = r2 + 1
            r1.set(r4, r3)
            r0[r2] = r5
            r5.f13628b = r2
            r4.c(r2)
            return
    }

    public final T b(int r9) {
            r8 = this;
            T extends Uj.G & java.lang.Comparable<? super T>[] r0 = r8.f22914a
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.F.f22913b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L80
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3c
            r4 = r0[r9]
            kotlin.jvm.internal.l.d(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r0[r2]
            kotlin.jvm.internal.l.d(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3c
            r8.d(r9, r2)
            r8.c(r2)
            goto L80
        L3c:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L47
            goto L80
        L47:
            T extends Uj.G & java.lang.Comparable<? super T>[] r5 = r8.f22914a
            kotlin.jvm.internal.l.d(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L67
            r6 = r5[r2]
            kotlin.jvm.internal.l.d(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            r7 = r5[r4]
            kotlin.jvm.internal.l.d(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L67
            goto L68
        L67:
            r2 = r4
        L68:
            r4 = r5[r9]
            kotlin.jvm.internal.l.d(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r5[r2]
            kotlin.jvm.internal.l.d(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L7b
            goto L80
        L7b:
            r8.d(r9, r2)
            r9 = r2
            goto L3c
        L80:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.l.d(r9)
            r2 = 0
            r9.e(r2)
            r9.setIndex(r3)
            int r8 = r1.get(r8)
            r0[r8] = r2
            return r9
    }

    public final void c(int r4) {
            r3 = this;
        L0:
            if (r4 > 0) goto L3
            goto L1e
        L3:
            T extends Uj.G & java.lang.Comparable<? super T>[] r0 = r3.f22914a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r4 + (-1)
            int r1 = r1 / 2
            r2 = r0[r1]
            kotlin.jvm.internal.l.d(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r0 = r0[r4]
            kotlin.jvm.internal.l.d(r0)
            int r0 = r2.compareTo(r0)
            if (r0 > 0) goto L1f
        L1e:
            return
        L1f:
            r3.d(r4, r1)
            r4 = r1
            goto L0
    }

    public final void d(int r3, int r4) {
            r2 = this;
            T extends Uj.G & java.lang.Comparable<? super T>[] r2 = r2.f22914a
            kotlin.jvm.internal.l.d(r2)
            r0 = r2[r4]
            kotlin.jvm.internal.l.d(r0)
            r1 = r2[r3]
            kotlin.jvm.internal.l.d(r1)
            r2[r3] = r0
            r2[r4] = r1
            r0.setIndex(r3)
            r1.setIndex(r4)
            return
    }
}
