package p436Uj;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4100f0;
import p436Uj.InterfaceC6872G;

/* JADX INFO: renamed from: Uj.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6871F<T extends InterfaceC6872G & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23205b = AtomicIntegerFieldUpdater.newUpdater(C6871F.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public T[] f23206a;

    /* JADX INFO: renamed from: a */
    public final void m9240a(AbstractC4100f0.c cVar) {
        cVar.mo6217e((AbstractC4100f0.d) this);
        T[] tArr = this.f23206a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23205b;
        if (tArr == null) {
            tArr = (T[]) new InterfaceC6872G[4];
            this.f23206a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            tArr = (T[]) ((InterfaceC6872G[]) objArrCopyOf);
            this.f23206a = tArr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        tArr[i10] = cVar;
        cVar.f13802b = i10;
        m9242c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[LOOP:0: B:9:0x003c->B:21:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[EDGE_INSN: B:24:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[EDGE_INSN: B:25:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:9:0x003c->B:21:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final T m9241b(int i10) {
        int i11;
        int i12;
        T[] tArr;
        int i13;
        T t9;
        T t10;
        T t11;
        T t12;
        T[] tArr2 = this.f23206a;
        C19981l.m26522d(tArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23205b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i10 < atomicIntegerFieldUpdater.get(this)) {
            m9243d(i10, atomicIntegerFieldUpdater.get(this));
            int i14 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t13 = tArr2[i10];
                C19981l.m26522d(t13);
                T t14 = tArr2[i14];
                C19981l.m26522d(t14);
                if (((Comparable) t13).compareTo(t14) < 0) {
                    m9243d(i10, i14);
                    m9242c(i14);
                } else {
                    while (true) {
                        i11 = i10 * 2;
                        i12 = i11 + 1;
                        if (i12 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        tArr = this.f23206a;
                        C19981l.m26522d(tArr);
                        i13 = i11 + 2;
                        if (i13 < atomicIntegerFieldUpdater.get(this)) {
                            t11 = tArr[i13];
                            C19981l.m26522d(t11);
                            t12 = tArr[i12];
                            C19981l.m26522d(t12);
                            if (((Comparable) t11).compareTo(t12) >= 0) {
                                i13 = i12;
                            }
                        } else {
                            i13 = i12;
                        }
                        t9 = tArr[i10];
                        C19981l.m26522d(t9);
                        t10 = tArr[i13];
                        C19981l.m26522d(t10);
                        if (((Comparable) t9).compareTo(t10) <= 0) {
                            break;
                        }
                        m9243d(i10, i13);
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
                    tArr = this.f23206a;
                    C19981l.m26522d(tArr);
                    i13 = i11 + 2;
                    if (i13 < atomicIntegerFieldUpdater.get(this)) {
                        t11 = tArr[i13];
                        C19981l.m26522d(t11);
                        t12 = tArr[i12];
                        C19981l.m26522d(t12);
                        if (((Comparable) t11).compareTo(t12) >= 0) {
                            i13 = i12;
                        }
                    } else {
                        i13 = i12;
                    }
                    t9 = tArr[i10];
                    C19981l.m26522d(t9);
                    t10 = tArr[i13];
                    C19981l.m26522d(t10);
                    if (((Comparable) t9).compareTo(t10) <= 0) {
                        break;
                        break;
                    }
                    m9243d(i10, i13);
                    i10 = i13;
                }
            }
        }
        T t15 = tArr2[atomicIntegerFieldUpdater.get(this)];
        C19981l.m26522d(t15);
        t15.mo6217e(null);
        t15.setIndex(-1);
        tArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return t15;
    }

    /* JADX INFO: renamed from: c */
    public final void m9242c(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f23206a;
            C19981l.m26522d(tArr);
            int i11 = (i10 - 1) / 2;
            T t9 = tArr[i11];
            C19981l.m26522d(t9);
            T t10 = tArr[i10];
            C19981l.m26522d(t10);
            if (((Comparable) t9).compareTo(t10) <= 0) {
                return;
            }
            m9243d(i10, i11);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9243d(int i10, int i11) {
        T[] tArr = this.f23206a;
        C19981l.m26522d(tArr);
        T t9 = tArr[i11];
        C19981l.m26522d(t9);
        T t10 = tArr[i10];
        C19981l.m26522d(t10);
        tArr[i10] = t9;
        tArr[i11] = t10;
        t9.setIndex(i10);
        t10.setIndex(i11);
    }
}
