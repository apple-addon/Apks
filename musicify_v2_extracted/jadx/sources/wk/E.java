package wk;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f82387a = new D(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f82388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference<D>[] f82389c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f82388b = iHighestOneBit;
        AtomicReference<D>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f82389c = atomicReferenceArr;
    }

    public static final void a(D segment) {
        kotlin.jvm.internal.l.g(segment, "segment");
        if (segment.f82385f != null || segment.f82386g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f82383d) {
            return;
        }
        AtomicReference<D> atomicReference = f82389c[(int) (Thread.currentThread().getId() & (((long) f82388b) - 1))];
        D d10 = f82387a;
        D andSet = atomicReference.getAndSet(d10);
        if (andSet == d10) {
            return;
        }
        int i10 = andSet != null ? andSet.f82382c : 0;
        if (i10 >= 65536) {
            atomicReference.set(andSet);
            return;
        }
        segment.f82385f = andSet;
        segment.f82381b = 0;
        segment.f82382c = i10 + com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        atomicReference.set(segment);
    }

    public static final D b() {
        AtomicReference<D> atomicReference = f82389c[(int) (Thread.currentThread().getId() & (((long) f82388b) - 1))];
        D d10 = f82387a;
        D andSet = atomicReference.getAndSet(d10);
        if (andSet == d10) {
            return new D();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new D();
        }
        atomicReference.set(andSet.f82385f);
        andSet.f82385f = null;
        andSet.f82382c = 0;
        return andSet;
    }
}
