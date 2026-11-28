package M0;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v<T> extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D0.c f11951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11953e;

    public v(long j10, D0.c cVar) {
        super(j10);
        this.f11951c = cVar;
    }

    @Override // M0.y
    public final void a(y yVar) {
        synchronized (r.f11921a) {
            kotlin.jvm.internal.l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f11951c = ((v) yVar).f11951c;
            this.f11952d = ((v) yVar).f11952d;
            this.f11953e = ((v) yVar).f11953e;
            Unit unit = Unit.f62964a;
        }
    }

    @Override // M0.y
    public final y b() {
        return c(n.j().g());
    }

    @Override // M0.y
    public final y c(long j10) {
        return new v(j10, this.f11951c);
    }
}
