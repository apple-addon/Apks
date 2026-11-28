package p291o1;

import F.G;
import F.O;
import J3.C1336f;
import O1.j;
import O1.n;
import V0.M;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.A;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5436b0;
import p252m1.Y;
import p252m1.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class N extends L implements Z {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final AbstractC5558d0 f66571M;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public LinkedHashMap f66573T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public InterfaceC5436b0 f66575V;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f66572Q = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Y f66574U = new Y(this);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final G<AbstractC5433a> f66576W = O.a();

    public N(AbstractC5558d0 abstractC5558d0) {
        this.f66571M = abstractC5558d0;
    }

    public static final void S0(N n10, InterfaceC5436b0 interfaceC5436b0) {
        LinkedHashMap linkedHashMap;
        if (interfaceC5436b0 != null) {
            n10.Y((((long) interfaceC5436b0.e()) & 4294967295L) | (((long) interfaceC5436b0.g()) << 32));
        } else {
            n10.Y(0L);
        }
        if (!l.c(n10.f66575V, interfaceC5436b0) && interfaceC5436b0 != null && ((((linkedHashMap = n10.f66573T) != null && !linkedHashMap.isEmpty()) || !interfaceC5436b0.j().isEmpty()) && !l.c(interfaceC5436b0.j(), n10.f66573T))) {
            O o10 = n10.f66571M.f66708M.f66496j0.f66544q;
            l.d(o10);
            o10.f66582U.g();
            LinkedHashMap linkedHashMap2 = n10.f66573T;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                n10.f66573T = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC5436b0.j());
        }
        n10.f66575V = interfaceC5436b0;
    }

    @Override // p291o1.L
    public final L A0() {
        AbstractC5558d0 abstractC5558d0 = this.f66571M.f66712V;
        if (abstractC5558d0 != null) {
            return abstractC5558d0.l1();
        }
        return null;
    }

    @Override // p291o1.L
    public final long B0() {
        return this.f66572Q;
    }

    @Override // p291o1.L
    public final void O0() {
        X(this.f66572Q, 0.0f, null);
    }

    @Override // p291o1.L, p291o1.W
    public final E T1() {
        return this.f66571M.f66708M;
    }

    public final long V0() {
        return (((long) this.f65019a) << 32) | (((long) this.f65020b) & 4294967295L);
    }

    public void W0() {
        w0().n();
    }

    @Override // p252m1.y0
    public final void X(long j10, float f10, p308oi.l<? super M, Unit> lVar) {
        X0(j10);
        if (this.f66553k) {
            return;
        }
        W0();
    }

    public final void X0(long j10) {
        if (!j.b(this.f66572Q, j10)) {
            this.f66572Q = j10;
            AbstractC5558d0 abstractC5558d0 = this.f66571M;
            O o10 = abstractC5558d0.f66708M.f66496j0.f66544q;
            if (o10 != null) {
                o10.n0();
            }
            L.J0(abstractC5558d0);
        }
        if (this.l) {
            return;
        }
        n0(w0());
    }

    public final long Y0(N n10, boolean z10) {
        long jD = 0;
        while (!this.equals(n10)) {
            if (!this.f66552j || !z10) {
                jD = j.d(jD, this.f66572Q);
            }
            AbstractC5558d0 abstractC5558d0 = this.f66571M.f66712V;
            l.d(abstractC5558d0);
            this = abstractC5558d0.l1();
            l.d(this);
        }
        return jD;
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final Object d() {
        return this.f66571M.d();
    }

    @Override // p291o1.L
    public final A e1() {
        return this.f66574U;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f66571M.getDensity();
    }

    @Override // p252m1.InterfaceC5474v
    public final n getLayoutDirection() {
        return this.f66571M.f66708M.f66483c0;
    }

    @Override // p291o1.L, p252m1.InterfaceC5474v
    public final boolean k0() {
        return true;
    }

    @Override // p291o1.L
    public final L p0() {
        AbstractC5558d0 abstractC5558d0 = this.f66571M.f66711U;
        if (abstractC5558d0 != null) {
            return abstractC5558d0.l1();
        }
        return null;
    }

    @Override // p291o1.L
    public final boolean u0() {
        return this.f66575V != null;
    }

    @Override // p291o1.L
    public final InterfaceC5436b0 w0() {
        InterfaceC5436b0 interfaceC5436b0 = this.f66575V;
        if (interfaceC5436b0 != null) {
            return interfaceC5436b0;
        }
        throw C1336f.a("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // O1.c
    public final float y1() {
        return this.f66571M.y1();
    }
}
