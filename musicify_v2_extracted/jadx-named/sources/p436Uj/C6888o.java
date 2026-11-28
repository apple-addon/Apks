package p436Uj;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Uj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6888o<E> {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23239e = AtomicReferenceFieldUpdater.newUpdater(C6888o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f23240f = AtomicLongFieldUpdater.newUpdater(C6888o.class, "_state$volatile");

    /* JADX INFO: renamed from: g */
    public static final C6898y f23241g = new C6898y("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f23242a;

    /* JADX INFO: renamed from: b */
    public final boolean f23243b;

    /* JADX INFO: renamed from: c */
    public final int f23244c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f23245d;

    /* JADX INFO: renamed from: Uj.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f23246a;

        public a(int i10) {
            this.f23246a = i10;
        }
    }

    public C6888o(int i10, boolean z10) {
        this.f23242a = i10;
        this.f23243b = z10;
        int i11 = i10 - 1;
        this.f23244c = i11;
        this.f23245d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m9264a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f23240f;
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return (2305843009213693952L & j10) != 0 ? 2 : 1;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f23244c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f23245d;
            if (this.f23243b || atomicReferenceArray.get(i11 & i12) == null) {
                C6888o<E> c6888o = this;
                if (atomicLongFieldUpdater.compareAndSet(c6888o, j10, ((-1152921503533105153L) & j10) | (((long) ((i11 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i11 & i12, runnable);
                    C6888o<E> c6888oM9266c = c6888o;
                    while ((atomicLongFieldUpdater.get(c6888oM9266c) & 1152921504606846976L) != 0) {
                        c6888oM9266c = c6888oM9266c.m9266c();
                        AtomicReferenceArray atomicReferenceArray2 = c6888oM9266c.f23245d;
                        int i13 = c6888oM9266c.f23244c & i11;
                        Object obj = atomicReferenceArray2.get(i13);
                        if ((obj instanceof a) && ((a) obj).f23246a == i11) {
                            atomicReferenceArray2.set(i13, runnable);
                        } else {
                            c6888oM9266c = null;
                        }
                        if (c6888oM9266c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = c6888o;
            } else {
                int i14 = this.f23242a;
                if (i14 < 1024 || ((i11 - i10) & 1073741823) > (i14 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9265b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f23240f;
            long j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
            C6888o<E> c6888o = this;
            if (atomicLongFieldUpdater.compareAndSet(c6888o, j10, 2305843009213693952L | j10)) {
                return true;
            }
            this = c6888o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final C6888o<E> m9266c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        C6888o<E> c6888o;
        while (true) {
            atomicLongFieldUpdater = f23240f;
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                c6888o = this;
                break;
            }
            long j11 = 1152921504606846976L | j10;
            c6888o = this;
            if (atomicLongFieldUpdater.compareAndSet(c6888o, j10, j11)) {
                j10 = j11;
                break;
            }
            this = c6888o;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23239e;
            C6888o<E> c6888o2 = (C6888o) atomicReferenceFieldUpdater.get(c6888o);
            if (c6888o2 != null) {
                return c6888o2;
            }
            C6888o c6888o3 = new C6888o(c6888o.f23242a * 2, c6888o.f23243b);
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            while (true) {
                int i12 = c6888o.f23244c;
                int i13 = i10 & i12;
                if (i13 == (i12 & i11)) {
                    break;
                }
                Object aVar = c6888o.f23245d.get(i13);
                if (aVar == null) {
                    aVar = new a(i10);
                }
                c6888o3.f23245d.set(c6888o3.f23244c & i10, aVar);
                i10++;
            }
            atomicLongFieldUpdater.set(c6888o3, (-1152921504606846977L) & j10);
            while (!atomicReferenceFieldUpdater.compareAndSet(c6888o, null, c6888o3) && atomicReferenceFieldUpdater.get(c6888o) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m9267d() {
        C6888o<E> c6888oM9266c = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f23240f;
            long j10 = atomicLongFieldUpdater.get(c6888oM9266c);
            if ((j10 & 1152921504606846976L) != 0) {
                return f23241g;
            }
            int i10 = (int) (j10 & 1073741823);
            int i11 = c6888oM9266c.f23244c;
            int i12 = ((int) ((1152921503533105152L & j10) >> 30)) & i11;
            int i13 = i11 & i10;
            if (i12 != i13) {
                AtomicReferenceArray atomicReferenceArray = c6888oM9266c.f23245d;
                Object obj = atomicReferenceArray.get(i13);
                boolean z10 = c6888oM9266c.f23243b;
                if (obj == null) {
                    if (z10) {
                    }
                } else if (!(obj instanceof a)) {
                    long j11 = (i10 + 1) & 1073741823;
                    if (atomicLongFieldUpdater.compareAndSet(c6888oM9266c, j10, (j10 & (-1073741824)) | j11)) {
                        atomicReferenceArray.set(i13, null);
                        return obj;
                    }
                    c6888oM9266c = this;
                    if (z10) {
                        while (true) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f23240f;
                            long j12 = atomicLongFieldUpdater2.get(c6888oM9266c);
                            int i14 = (int) (j12 & 1073741823);
                            if ((j12 & 1152921504606846976L) != 0) {
                                c6888oM9266c = c6888oM9266c.m9266c();
                            } else {
                                C6888o<E> c6888o = c6888oM9266c;
                                c6888oM9266c = c6888o;
                                if (atomicLongFieldUpdater2.compareAndSet(c6888o, j12, (j12 & (-1073741824)) | j11)) {
                                    c6888oM9266c.f23245d.set(c6888oM9266c.f23244c & i14, null);
                                    c6888oM9266c = null;
                                } else {
                                    continue;
                                }
                            }
                            if (c6888oM9266c == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
