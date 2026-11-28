package p506z0;

import M0.g;
import M0.n;
import M0.o;
import M0.x;
import M0.y;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q1 extends x implements InterfaceC6996r0, o<Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f86174b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86175c;

        public a(long j10, int i10) {
            super(j10);
            this.f86175c = i10;
        }

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f86175c = ((a) yVar).f86175c;
        }

        @Override // M0.y
        public final y b() {
            return c(n.j().g());
        }

        @Override // M0.y
        public final y c(long j10) {
            return new a(j10, this.f86175c);
        }
    }

    @Override // M0.w
    public final y L() {
        return this.f86174b;
    }

    @Override // M0.o
    public final t1<Integer> b() {
        return G1.f85886a;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f86174b = (a) yVar;
    }

    @Override // p506z0.InterfaceC6996r0
    public final void f(int i10) {
        g gVarJ;
        a aVar = (a) n.h(this.f86174b);
        if (aVar.f86175c != i10) {
            a aVar2 = this.f86174b;
            synchronized (n.f11908c) {
                gVarJ = n.j();
                ((a) n.o(aVar2, this, gVarJ, aVar)).f86175c = i10;
                Unit unit = Unit.f62964a;
            }
            n.n(gVarJ, this);
        }
    }

    @Override // p506z0.InterfaceC6996r0
    public final int p() {
        return ((a) n.t(this.f86174b, this)).f86175c;
    }

    public final String toString() {
        return "MutableIntState(value=" + ((a) n.h(this.f86174b)).f86175c + ")@" + hashCode();
    }

    @Override // M0.w
    public final y u(y yVar, y yVar2, y yVar3) {
        if (((a) yVar2).f86175c == ((a) yVar3).f86175c) {
            return yVar2;
        }
        return null;
    }
}
