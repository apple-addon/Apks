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
public class r1 extends x implements InterfaceC6998s0, o<Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f86177b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f86178c;

        public a(long j10, long j11) {
            super(j10);
            this.f86178c = j11;
        }

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.f86178c = ((a) yVar).f86178c;
        }

        @Override // M0.y
        public final y b() {
            return c(n.j().g());
        }

        @Override // M0.y
        public final y c(long j10) {
            return new a(j10, this.f86178c);
        }
    }

    @Override // M0.w
    public final y L() {
        return this.f86177b;
    }

    @Override // M0.o
    public final t1<Long> b() {
        return G1.f85886a;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f86177b = (a) yVar;
    }

    @Override // p506z0.InterfaceC6998s0
    public final long m() {
        return ((a) n.t(this.f86177b, this)).f86178c;
    }

    @Override // p506z0.InterfaceC6998s0
    public final void r(long j10) {
        g gVarJ;
        a aVar = (a) n.h(this.f86177b);
        if (aVar.f86178c != j10) {
            a aVar2 = this.f86177b;
            synchronized (n.f11908c) {
                gVarJ = n.j();
                ((a) n.o(aVar2, this, gVarJ, aVar)).f86178c = j10;
                Unit unit = Unit.f62964a;
            }
            n.n(gVarJ, this);
        }
    }

    public final String toString() {
        return "MutableLongState(value=" + ((a) n.h(this.f86177b)).f86178c + ")@" + hashCode();
    }

    @Override // M0.w
    public final y u(y yVar, y yVar2, y yVar3) {
        if (((a) yVar2).f86178c == ((a) yVar3).f86178c) {
            return yVar2;
        }
        return null;
    }
}
