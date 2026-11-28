package p415Th;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: Th.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6493i<T> implements InterfaceC6490f<T> {

    /* JADX INFO: renamed from: j */
    public static final int f21811j = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: k */
    public static final Object f21812k = new Object();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f21813a;

    /* JADX INFO: renamed from: b */
    public final int f21814b;

    /* JADX INFO: renamed from: c */
    public long f21815c;

    /* JADX INFO: renamed from: d */
    public final int f21816d;

    /* JADX INFO: renamed from: e */
    public AtomicReferenceArray<Object> f21817e;

    /* JADX INFO: renamed from: f */
    public final int f21818f;

    /* JADX INFO: renamed from: g */
    public AtomicReferenceArray<Object> f21819g;

    /* JADX INFO: renamed from: h */
    public final AtomicLong f21820h;

    public C6493i(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f21813a = atomicLong;
        this.f21820h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iNumberOfLeadingZeros + 1);
        this.f21817e = atomicReferenceArray;
        this.f21816d = i11;
        this.f21814b = Math.min(iNumberOfLeadingZeros / 4, f21811j);
        this.f21819g = atomicReferenceArray;
        this.f21818f = i11;
        this.f21815c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return this.f21813a.get() == this.f21820h.get();
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(T t9) {
        if (t9 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f21817e;
        AtomicLong atomicLong = this.f21813a;
        long j10 = atomicLong.get();
        int i10 = this.f21816d;
        int i11 = ((int) j10) & i10;
        if (j10 < this.f21815c) {
            atomicReferenceArray.lazySet(i11, t9);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j11 = ((long) this.f21814b) + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.f21815c = j11 - 1;
            atomicReferenceArray.lazySet(i11, t9);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j12 = j10 + 1;
        if (atomicReferenceArray.get(((int) j12) & i10) == null) {
            atomicReferenceArray.lazySet(i11, t9);
            atomicLong.lazySet(j12);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f21817e = atomicReferenceArray2;
        this.f21815c = (j10 + ((long) i10)) - 1;
        atomicReferenceArray2.lazySet(i11, t9);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, f21812k);
        atomicLong.lazySet(j12);
        return true;
    }

    @Override // p415Th.InterfaceC6491g
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f21819g;
        AtomicLong atomicLong = this.f21820h;
        long j10 = atomicLong.get();
        int i10 = this.f21818f;
        int i11 = ((int) j10) & i10;
        T t9 = (T) atomicReferenceArray.get(i11);
        boolean z10 = t9 == f21812k;
        if (t9 != null && !z10) {
            atomicReferenceArray.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
            return t9;
        }
        if (!z10) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.f21819g = atomicReferenceArray2;
        T t10 = (T) atomicReferenceArray2.get(i11);
        if (t10 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return t10;
    }
}
