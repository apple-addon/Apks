package p537Zj;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p436Uj.AbstractC6895v;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Zj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8356k extends AbstractC6895v<C8356k> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f29035e;

    public C8356k(long j10, C8356k c8356k, int i10) {
        super(j10, c8356k, i10);
        this.f29035e = new AtomicReferenceArray(C8355j.f29034f);
    }

    @Override // p436Uj.AbstractC6895v
    /* JADX INFO: renamed from: g */
    public final int mo6974g() {
        return C8355j.f29034f;
    }

    @Override // p436Uj.AbstractC6895v
    /* JADX INFO: renamed from: h */
    public final void mo6975h(int i10, InterfaceC18310e interfaceC18310e) {
        this.f29035e.set(i10, C8355j.f29033e);
        m9272i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f23254c + ", hashCode=" + hashCode() + ']';
    }
}
