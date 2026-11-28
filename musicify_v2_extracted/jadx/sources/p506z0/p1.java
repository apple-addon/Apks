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
public class p1 extends x implements InterfaceC6995q0, o<Float> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f86119b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f86120c;

        public a(long j10, float f10) {
            super(j10);
            this.f86120c = f10;
        }

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f86120c = ((a) yVar).f86120c;
        }

        @Override // M0.y
        public final y b() {
            return c(n.j().g());
        }

        @Override // M0.y
        public final y c(long j10) {
            return new a(j10, this.f86120c);
        }
    }

    @Override // M0.w
    public final y L() {
        return this.f86119b;
    }

    @Override // p506z0.InterfaceC6995q0, p506z0.W
    public final float a() {
        return ((a) n.t(this.f86119b, this)).f86120c;
    }

    @Override // M0.o
    public final t1<Float> b() {
        return G1.f85886a;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f86119b = (a) yVar;
    }

    @Override // p506z0.InterfaceC6995q0
    public final void o(float f10) {
        g gVarJ;
        a aVar = (a) n.h(this.f86119b);
        if (aVar.f86120c == f10) {
            return;
        }
        a aVar2 = this.f86119b;
        synchronized (n.f11908c) {
            gVarJ = n.j();
            ((a) n.o(aVar2, this, gVarJ, aVar)).f86120c = f10;
            Unit unit = Unit.f62964a;
        }
        n.n(gVarJ, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((a) n.h(this.f86119b)).f86120c + ")@" + hashCode();
    }

    @Override // M0.w
    public final y u(y yVar, y yVar2, y yVar3) {
        if (((a) yVar2).f86120c == ((a) yVar3).f86120c) {
            return yVar2;
        }
        return null;
    }
}
