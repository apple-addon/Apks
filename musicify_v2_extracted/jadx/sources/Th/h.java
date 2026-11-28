package Th;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<E> extends AtomicReferenceArray<E> implements f<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f21537f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f21539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f21541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21542e;

    public h(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f21538a = length() - 1;
        this.f21539b = new AtomicLong();
        this.f21541d = new AtomicLong();
        this.f21542e = Math.min(i10 / 4, f21537f.intValue());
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
        return this.f21539b.get() == this.f21541d.get();
    }

    @Override // Th.g
    public final boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.f21539b;
        long j10 = atomicLong.get();
        int i10 = this.f21538a;
        int i11 = ((int) j10) & i10;
        if (j10 >= this.f21540c) {
            long j11 = ((long) this.f21542e) + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.f21540c = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, e10);
        atomicLong.lazySet(j10 + 1);
        return true;
    }

    @Override // Th.g
    public final E poll() {
        AtomicLong atomicLong = this.f21541d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f21538a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}
