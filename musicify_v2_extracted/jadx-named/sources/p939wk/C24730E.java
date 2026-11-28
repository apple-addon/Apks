package p939wk;

import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24730E {

    /* JADX INFO: renamed from: a */
    public static final C24729D f84231a = new C24729D(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b */
    public static final int f84232b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference<C24729D>[] f84233c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f84232b = iHighestOneBit;
        AtomicReference<C24729D>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f84233c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30753a(C24729D segment) {
        C19981l.m26525g(segment, "segment");
        if (segment.f84229f != null || segment.f84230g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f84227d) {
            return;
        }
        AtomicReference<C24729D> atomicReference = f84233c[(int) (Thread.currentThread().getId() & (((long) f84232b) - 1))];
        C24729D c24729d = f84231a;
        C24729D andSet = atomicReference.getAndSet(c24729d);
        if (andSet == c24729d) {
            return;
        }
        int i10 = andSet != null ? andSet.f84226c : 0;
        if (i10 >= 65536) {
            atomicReference.set(andSet);
            return;
        }
        segment.f84229f = andSet;
        segment.f84225b = 0;
        segment.f84226c = i10 + C16311C.ROLE_FLAG_EASY_TO_READ;
        atomicReference.set(segment);
    }

    /* JADX INFO: renamed from: b */
    public static final C24729D m30754b() {
        AtomicReference<C24729D> atomicReference = f84233c[(int) (Thread.currentThread().getId() & (((long) f84232b) - 1))];
        C24729D c24729d = f84231a;
        C24729D andSet = atomicReference.getAndSet(c24729d);
        if (andSet == c24729d) {
            return new C24729D();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new C24729D();
        }
        atomicReference.set(andSet.f84229f);
        andSet.f84229f = null;
        andSet.f84226c = 0;
        return andSet;
    }
}
