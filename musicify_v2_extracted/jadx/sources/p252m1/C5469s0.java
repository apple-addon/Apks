package p252m1;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: renamed from: m1.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/s0;", "Lo1/Y;", "Lm1/t0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5469s0 extends Y<C5471t0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<O1.l, Unit> f65001a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5469s0(l<? super O1.l, Unit> lVar) {
        this.f65001a = lVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C5471t0(this.f65001a);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C5471t0 c5471t0 = (C5471t0) cVar;
        c5471t0.f65009L = this.f65001a;
        long j10 = Integer.MIN_VALUE;
        c5471t0.f65011Q = (j10 & 4294967295L) | (j10 << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5469s0) {
            return this.f65001a == ((C5469s0) obj).f65001a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f65001a.hashCode();
    }
}
