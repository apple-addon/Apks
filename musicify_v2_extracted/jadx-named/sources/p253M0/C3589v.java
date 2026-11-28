package p253M0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.AbstractC0733c;

/* JADX INFO: renamed from: M0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3589v<T> extends AbstractC3592y {

    /* JADX INFO: renamed from: c */
    public AbstractC0733c f12092c;

    /* JADX INFO: renamed from: d */
    public int f12093d;

    /* JADX INFO: renamed from: e */
    public int f12094e;

    public C3589v(long j10, AbstractC0733c abstractC0733c) {
        super(j10);
        this.f12092c = abstractC0733c;
    }

    @Override // p253M0.AbstractC3592y
    /* JADX INFO: renamed from: a */
    public final void mo5571a(AbstractC3592y abstractC3592y) {
        synchronized (C3585r.f12061a) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f12092c = ((C3589v) abstractC3592y).f12092c;
            this.f12093d = ((C3589v) abstractC3592y).f12093d;
            this.f12094e = ((C3589v) abstractC3592y).f12094e;
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p253M0.AbstractC3592y
    /* JADX INFO: renamed from: b */
    public final AbstractC3592y mo5572b() {
        return mo5573c(C3581n.m5537j().mo5487g());
    }

    @Override // p253M0.AbstractC3592y
    /* JADX INFO: renamed from: c */
    public final AbstractC3592y mo5573c(long j10) {
        return new C3589v(j10, this.f12092c);
    }
}
