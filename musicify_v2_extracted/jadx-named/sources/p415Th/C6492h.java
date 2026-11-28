package p415Th;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: Th.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6492h<E> extends AtomicReferenceArray<E> implements InterfaceC6490f<E> {

    /* JADX INFO: renamed from: f */
    public static final Integer f21805f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* JADX INFO: renamed from: a */
    public final int f21806a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f21807b;

    /* JADX INFO: renamed from: c */
    public long f21808c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f21809d;

    /* JADX INFO: renamed from: e */
    public final int f21810e;

    public C6492h(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f21806a = length() - 1;
        this.f21807b = new AtomicLong();
        this.f21809d = new AtomicLong();
        this.f21810e = Math.min(i10 / 4, f21805f.intValue());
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
        return this.f21807b.get() == this.f21809d.get();
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.f21807b;
        long j10 = atomicLong.get();
        int i10 = this.f21806a;
        int i11 = ((int) j10) & i10;
        if (j10 >= this.f21808c) {
            long j11 = ((long) this.f21810e) + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.f21808c = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, e10);
        atomicLong.lazySet(j10 + 1);
        return true;
    }

    @Override // p415Th.InterfaceC6491g
    public final E poll() {
        AtomicLong atomicLong = this.f21809d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f21806a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}
