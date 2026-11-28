package Uj;

import Nj.AbstractC1698f0;
import Uj.G;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class F<T extends G & Comparable<? super T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f22913b = AtomicIntegerFieldUpdater.newUpdater(F.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f22914a;

    public final void a(AbstractC1698f0.c cVar) {
        cVar.e((AbstractC1698f0.d) this);
        T[] tArr = this.f22914a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22913b;
        if (tArr == null) {
            tArr = (T[]) new G[4];
            this.f22914a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            tArr = (T[]) ((G[]) objArrCopyOf);
            this.f22914a = tArr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        tArr[i10] = cVar;
        cVar.f13628b = i10;
        c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[LOOP:0: B:9:0x003c->B:21:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[EDGE_INSN: B:24:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[EDGE_INSN: B:25:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final T b(int i10) {
        int i11;
        int i12;
        T[] tArr;
        int i13;
        T t9;
        T t10;
        T t11;
        T t12;
        T[] tArr2 = this.f22914a;
        kotlin.jvm.internal.l.d(tArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f22913b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i10 < atomicIntegerFieldUpdater.get(this)) {
            d(i10, atomicIntegerFieldUpdater.get(this));
            int i14 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t13 = tArr2[i10];
                kotlin.jvm.internal.l.d(t13);
                T t14 = tArr2[i14];
                kotlin.jvm.internal.l.d(t14);
                if (((Comparable) t13).compareTo(t14) < 0) {
                    d(i10, i14);
                    c(i14);
                } else {
                    while (true) {
                        i11 = i10 * 2;
                        i12 = i11 + 1;
                        if (i12 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        tArr = this.f22914a;
                        kotlin.jvm.internal.l.d(tArr);
                        i13 = i11 + 2;
                        if (i13 < atomicIntegerFieldUpdater.get(this)) {
                            t11 = tArr[i13];
                            kotlin.jvm.internal.l.d(t11);
                            t12 = tArr[i12];
                            kotlin.jvm.internal.l.d(t12);
                            if (((Comparable) t11).compareTo(t12) >= 0) {
                                i13 = i12;
                            }
                        } else {
                            i13 = i12;
                        }
                        t9 = tArr[i10];
                        kotlin.jvm.internal.l.d(t9);
                        t10 = tArr[i13];
                        kotlin.jvm.internal.l.d(t10);
                        if (((Comparable) t9).compareTo(t10) <= 0) {
                            break;
                        }
                        d(i10, i13);
                        i10 = i13;
                    }
                }
            } else {
                while (true) {
                    i11 = i10 * 2;
                    i12 = i11 + 1;
                    if (i12 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    tArr = this.f22914a;
                    kotlin.jvm.internal.l.d(tArr);
                    i13 = i11 + 2;
                    if (i13 < atomicIntegerFieldUpdater.get(this)) {
                        t11 = tArr[i13];
                        kotlin.jvm.internal.l.d(t11);
                        t12 = tArr[i12];
                        kotlin.jvm.internal.l.d(t12);
                        if (((Comparable) t11).compareTo(t12) >= 0) {
                            i13 = i12;
                        }
                    } else {
                        i13 = i12;
                    }
                    t9 = tArr[i10];
                    kotlin.jvm.internal.l.d(t9);
                    t10 = tArr[i13];
                    kotlin.jvm.internal.l.d(t10);
                    if (((Comparable) t9).compareTo(t10) <= 0) {
                        break;
                        break;
                    }
                    d(i10, i13);
                    i10 = i13;
                }
            }
        }
        T t15 = tArr2[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.l.d(t15);
        t15.e(null);
        t15.setIndex(-1);
        tArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return t15;
    }

    public final void c(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f22914a;
            kotlin.jvm.internal.l.d(tArr);
            int i11 = (i10 - 1) / 2;
            T t9 = tArr[i11];
            kotlin.jvm.internal.l.d(t9);
            T t10 = tArr[i10];
            kotlin.jvm.internal.l.d(t10);
            if (((Comparable) t9).compareTo(t10) <= 0) {
                return;
            }
            d(i10, i11);
            i10 = i11;
        }
    }

    public final void d(int i10, int i11) {
        T[] tArr = this.f22914a;
        kotlin.jvm.internal.l.d(tArr);
        T t9 = tArr[i11];
        kotlin.jvm.internal.l.d(t9);
        T t10 = tArr[i10];
        kotlin.jvm.internal.l.d(t10);
        tArr[i10] = t9;
        tArr[i11] = t10;
        t9.setIndex(i10);
        t10.setIndex(i11);
    }
}
