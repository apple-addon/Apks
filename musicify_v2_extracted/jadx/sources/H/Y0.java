package H;

import I.C1231c;
import I.C1257p;
import I.InterfaceC1249l;
import I.i1;
import Nj.C1699g;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends U0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public InterfaceC1249l<O1.l> f5713L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public O0.e f5714M;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f5717U;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f5715Q = W.f5706a;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f5716T = O1.b.b(0, 0, 15);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p506z0.C0 f5718V = C4.f.h(null);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1231c<O1.l, C1257p> f5719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5720b;

        public a() {
            throw null;
        }

        public a(C1231c c1231c, long j10) {
            this.f5719a = c1231c;
            this.f5720b = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f5719a, aVar.f5719a) && O1.l.b(this.f5720b, aVar.f5720b);
        }

        public final int hashCode() {
            return Long.hashCode(this.f5720b) + (this.f5719a.hashCode() * 31);
        }

        public final String toString() {
            return "AnimData(anim=" + this.f5719a + ", startSize=" + ((Object) O1.l.c(this.f5720b)) + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f5724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5440d0 f5725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5726f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, int i10, int i11, InterfaceC5440d0 interfaceC5440d0, p252m1.y0 y0Var) {
            super(1);
            this.f5722b = j10;
            this.f5723c = i10;
            this.f5724d = i11;
            this.f5725e = interfaceC5440d0;
            this.f5726f = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            m1.y0.a.j(aVar, this.f5726f, Y0.this.f5714M.a(this.f5722b, (((long) this.f5724d) & 4294967295L) | (((long) this.f5723c) << 32), this.f5725e.getLayoutDirection()));
            return Unit.f62964a;
        }
    }

    public Y0(InterfaceC1249l interfaceC1249l, O0.e eVar) {
        this.f5713L = interfaceC1249l;
        this.f5714M = eVar;
    }

    @Override // O0.i.c
    public final void j2() {
        this.f5715Q = W.f5706a;
        this.f5717U = false;
    }

    @Override // O0.i.c
    public final void l2() {
        this.f5718V.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        p252m1.y0 y0VarZ;
        char c10;
        a aVar;
        long jD;
        a aVar2;
        if (interfaceC5440d0.k0()) {
            this.f5716T = j10;
            this.f5717U = true;
            y0VarZ = z10.z(j10);
        } else {
            y0VarZ = z10.z(this.f5717U ? this.f5716T : j10);
        }
        p252m1.y0 y0Var = y0VarZ;
        long j11 = (((long) y0Var.f65020b) & 4294967295L) | (((long) y0Var.f65019a) << 32);
        if (interfaceC5440d0.k0()) {
            this.f5715Q = j11;
            c10 = ' ';
            jD = j11;
            j11 = jD;
        } else {
            long j12 = !O1.l.b(this.f5715Q, W.f5706a) ? this.f5715Q : j11;
            p506z0.C0 c11 = this.f5718V;
            a aVar3 = (a) c11.getValue();
            if (aVar3 != null) {
                C1231c<O1.l, C1257p> c1231c = aVar3.f5719a;
                c10 = ' ';
                boolean z11 = (O1.l.b(j12, c1231c.d().f14406a) || ((Boolean) c1231c.f6718d.getValue()).booleanValue()) ? false : true;
                if (!O1.l.b(j12, ((O1.l) c1231c.f6719e.getValue()).f14406a) || z11) {
                    aVar3.f5720b = c1231c.d().f14406a;
                    aVar2 = aVar3;
                    C1699g.c(f2(), null, null, new Z0(aVar2, j12, this, null), 3);
                } else {
                    aVar2 = aVar3;
                }
                aVar = aVar2;
            } else {
                c10 = ' ';
                long j13 = 1;
                aVar = new a(new C1231c(new O1.l(j12), i1.f6775h, new O1.l((j13 << 32) | (j13 & 4294967295L)), 8), j12);
            }
            c11.setValue(aVar);
            jD = O1.b.d(j10, aVar.f5719a.d().f14406a);
        }
        int i10 = (int) (jD >> c10);
        int i11 = (int) (jD & 4294967295L);
        return interfaceC5440d0.G0(i10, i11, p042bi.y.f36259a, new b(j11, i10, i11, interfaceC5440d0, y0Var));
    }
}
