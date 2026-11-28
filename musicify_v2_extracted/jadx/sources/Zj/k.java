package Zj;

import Uj.v;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends v<k> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f28627e;

    public k(long j10, k kVar, int i10) {
        super(j10, kVar, i10);
        this.f28627e = new AtomicReferenceArray(j.f28626f);
    }

    @Override // Uj.v
    public final int g() {
        return j.f28626f;
    }

    @Override // Uj.v
    public final void h(int i10, p108ei.e eVar) {
        this.f28627e.set(i10, j.f28625e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f22962c + ", hashCode=" + hashCode() + ']';
    }
}
