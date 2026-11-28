package Th;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> implements f<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f21543j = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f21544k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f21545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray<Object> f21549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray<Object> f21551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f21552h;

    public i(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f21545a = atomicLong;
        this.f21552h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iNumberOfLeadingZeros + 1);
        this.f21549e = atomicReferenceArray;
        this.f21548d = i11;
        this.f21546b = Math.min(iNumberOfLeadingZeros / 4, f21543j);
        this.f21551g = atomicReferenceArray;
        this.f21550f = i11;
        this.f21547c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    @Override // Th.g
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return this.f21545a.get() == this.f21552h.get();
    }

    @Override // Th.g
    public final boolean offer(T t9) {
        if (t9 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f21549e;
        AtomicLong atomicLong = this.f21545a;
        long j10 = atomicLong.get();
        int i10 = this.f21548d;
        int i11 = ((int) j10) & i10;
        if (j10 < this.f21547c) {
            atomicReferenceArray.lazySet(i11, t9);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j11 = ((long) this.f21546b) + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.f21547c = j11 - 1;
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
        this.f21549e = atomicReferenceArray2;
        this.f21547c = (j10 + ((long) i10)) - 1;
        atomicReferenceArray2.lazySet(i11, t9);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, f21544k);
        atomicLong.lazySet(j12);
        return true;
    }

    @Override // Th.g
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f21551g;
        AtomicLong atomicLong = this.f21552h;
        long j10 = atomicLong.get();
        int i10 = this.f21550f;
        int i11 = ((int) j10) & i10;
        T t9 = (T) atomicReferenceArray.get(i11);
        boolean z10 = t9 == f21544k;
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
        this.f21551g = atomicReferenceArray2;
        T t10 = (T) atomicReferenceArray2.get(i11);
        if (t10 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return t10;
    }
}
