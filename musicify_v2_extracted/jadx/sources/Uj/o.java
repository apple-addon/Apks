package Uj;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22947e = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f22948f = AtomicLongFieldUpdater.newUpdater(o.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f22949g = new y("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f22953d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22954a;

        public a(int i10) {
            this.f22954a = i10;
        }
    }

    public o(int i10, boolean z10) {
        this.f22950a = i10;
        this.f22951b = z10;
        int i11 = i10 - 1;
        this.f22952c = i11;
        this.f22953d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f22948f;
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return (2305843009213693952L & j10) != 0 ? 2 : 1;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f22952c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f22953d;
            if (this.f22951b || atomicReferenceArray.get(i11 & i12) == null) {
                o<E> oVar = this;
                if (atomicLongFieldUpdater.compareAndSet(oVar, j10, ((-1152921503533105153L) & j10) | (((long) ((i11 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i11 & i12, runnable);
                    o<E> oVarC = oVar;
                    while ((atomicLongFieldUpdater.get(oVarC) & 1152921504606846976L) != 0) {
                        oVarC = oVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = oVarC.f22953d;
                        int i13 = oVarC.f22952c & i11;
                        Object obj = atomicReferenceArray2.get(i13);
                        if ((obj instanceof a) && ((a) obj).f22954a == i11) {
                            atomicReferenceArray2.set(i13, runnable);
                        } else {
                            oVarC = null;
                        }
                        if (oVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = oVar;
            } else {
                int i14 = this.f22950a;
                if (i14 < 1024 || ((i11 - i10) & 1073741823) > (i14 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f22948f;
            long j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
            o<E> oVar = this;
            if (atomicLongFieldUpdater.compareAndSet(oVar, j10, 2305843009213693952L | j10)) {
                return true;
            }
            this = oVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o<E> c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        o<E> oVar;
        while (true) {
            atomicLongFieldUpdater = f22948f;
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                oVar = this;
                break;
            }
            long j11 = 1152921504606846976L | j10;
            oVar = this;
            if (atomicLongFieldUpdater.compareAndSet(oVar, j10, j11)) {
                j10 = j11;
                break;
            }
            this = oVar;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22947e;
            o<E> oVar2 = (o) atomicReferenceFieldUpdater.get(oVar);
            if (oVar2 != null) {
                return oVar2;
            }
            o oVar3 = new o(oVar.f22950a * 2, oVar.f22951b);
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            while (true) {
                int i12 = oVar.f22952c;
                int i13 = i10 & i12;
                if (i13 == (i12 & i11)) {
                    break;
                }
                Object aVar = oVar.f22953d.get(i13);
                if (aVar == null) {
                    aVar = new a(i10);
                }
                oVar3.f22953d.set(oVar3.f22952c & i10, aVar);
                i10++;
            }
            atomicLongFieldUpdater.set(oVar3, (-1152921504606846977L) & j10);
            while (!atomicReferenceFieldUpdater.compareAndSet(oVar, null, oVar3) && atomicReferenceFieldUpdater.get(oVar) == null) {
            }
        }
    }

    public final Object d() {
        o<E> oVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f22948f;
            long j10 = atomicLongFieldUpdater.get(oVarC);
            if ((j10 & 1152921504606846976L) != 0) {
                return f22949g;
            }
            int i10 = (int) (j10 & 1073741823);
            int i11 = oVarC.f22952c;
            int i12 = ((int) ((1152921503533105152L & j10) >> 30)) & i11;
            int i13 = i11 & i10;
            if (i12 != i13) {
                AtomicReferenceArray atomicReferenceArray = oVarC.f22953d;
                Object obj = atomicReferenceArray.get(i13);
                boolean z10 = oVarC.f22951b;
                if (obj == null) {
                    if (z10) {
                    }
                } else if (!(obj instanceof a)) {
                    long j11 = (i10 + 1) & 1073741823;
                    if (atomicLongFieldUpdater.compareAndSet(oVarC, j10, (j10 & (-1073741824)) | j11)) {
                        atomicReferenceArray.set(i13, null);
                        return obj;
                    }
                    oVarC = this;
                    if (z10) {
                        while (true) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f22948f;
                            long j12 = atomicLongFieldUpdater2.get(oVarC);
                            int i14 = (int) (j12 & 1073741823);
                            if ((j12 & 1152921504606846976L) != 0) {
                                oVarC = oVarC.c();
                            } else {
                                o<E> oVar = oVarC;
                                oVarC = oVar;
                                if (atomicLongFieldUpdater2.compareAndSet(oVar, j12, (j12 & (-1073741824)) | j11)) {
                                    oVarC.f22953d.set(oVarC.f22952c & i14, null);
                                    oVarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (oVarC == null) {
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
