package p506z0;

import M0.C1639a;
import M0.g;
import M0.n;
import M0.o;
import M0.x;
import M0.y;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s1<T> extends x implements o<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1<T> f86179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a<T> f86180c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f86181c;

        public a(long j10, T t9) {
            super(j10);
            this.f86181c = t9;
        }

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f86181c = ((a) yVar).f86181c;
        }

        @Override // M0.y
        public final y b() {
            return new a(n.j().g(), this.f86181c);
        }

        @Override // M0.y
        public final y c(long j10) {
            return new a(n.j().g(), this.f86181c);
        }
    }

    public s1(T t9, t1<T> t1Var) {
        this.f86179b = t1Var;
        g gVarJ = n.j();
        a<T> aVar = new a<>(gVarJ.g(), t9);
        if (!(gVarJ instanceof C1639a)) {
            aVar.f11956b = new a(1, t9);
        }
        this.f86180c = aVar;
    }

    @Override // M0.w
    public final y L() {
        return this.f86180c;
    }

    @Override // M0.o
    public final t1<T> b() {
        return this.f86179b;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f86180c = (a) yVar;
    }

    @Override // p506z0.D1
    public final T getValue() {
        return ((a) n.t(this.f86180c, this)).f86181c;
    }

    @Override // p506z0.InterfaceC7000t0
    public final void setValue(T t9) {
        g gVarJ;
        a aVar = (a) n.h(this.f86180c);
        if (this.f86179b.a(aVar.f86181c, t9)) {
            return;
        }
        a<T> aVar2 = this.f86180c;
        synchronized (n.f11908c) {
            gVarJ = n.j();
            ((a) n.o(aVar2, this, gVarJ, aVar)).f86181c = t9;
            Unit unit = Unit.f62964a;
        }
        n.n(gVarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((a) n.h(this.f86180c)).f86181c + ")@" + hashCode();
    }

    @Override // M0.w
    public final y u(y yVar, y yVar2, y yVar3) {
        if (this.f86179b.a(((a) yVar2).f86181c, ((a) yVar3).f86181c)) {
            return yVar2;
        }
        return null;
    }
}
