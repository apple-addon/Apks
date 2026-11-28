package M0;

import Ba.f0;
import kotlin.Unit;

/* JADX INFO: renamed from: M0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1639a extends C1640b {

    /* JADX INFO: renamed from: M0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0109a implements p308oi.l<l, C1640b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Object, Unit> f11862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Object, Unit> f11863b;

        public C0109a(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2) {
            this.f11862a = lVar;
            this.f11863b = lVar2;
        }

        @Override // p308oi.l
        public final C1640b invoke(l lVar) {
            long j10;
            l lVar2 = lVar;
            synchronized (n.f11908c) {
                j10 = n.f11910e;
                n.f11910e = ((long) 1) + j10;
            }
            return new C1640b(j10, lVar2, this.f11862a, this.f11863b);
        }
    }

    /* JADX INFO: renamed from: M0.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<l, f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Object, Unit> f11864a;

        public b(p308oi.l<Object, Unit> lVar) {
            this.f11864a = lVar;
        }

        @Override // p308oi.l
        public final f invoke(l lVar) {
            long j10;
            l lVar2 = lVar;
            synchronized (n.f11908c) {
                j10 = n.f11910e;
                n.f11910e = ((long) 1) + j10;
            }
            return new f(j10, lVar2, this.f11864a);
        }
    }

    @Override // M0.C1640b
    public final C1640b C(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2) {
        return (C1640b) ((g) n.e(new f0(new C0109a(lVar, lVar2), 2)));
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
        synchronized (n.f11908c) {
            o();
            Unit unit = Unit.f62964a;
        }
    }

    @Override // M0.C1640b, M0.g
    public final void k() {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b, M0.g
    public final void l() {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b, M0.g
    public final void m() {
        n.a();
    }

    @Override // M0.C1640b, M0.g
    public final g u(p308oi.l<Object, Unit> lVar) {
        return (f) ((g) n.e(new f0(new b(lVar), 2)));
    }

    @Override // M0.C1640b
    public final i w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
