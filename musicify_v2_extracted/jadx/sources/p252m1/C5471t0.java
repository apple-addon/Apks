package p252m1;

import O0.i;
import kotlin.Unit;
import p291o1.A;
import p308oi.l;

/* JADX INFO: renamed from: m1.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5471t0 extends i.c implements A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public l<? super O1.l, Unit> f65009L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f65010M = true;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f65011Q;

    public C5471t0(l<? super O1.l, Unit> lVar) {
        this.f65009L = lVar;
        long j10 = Integer.MIN_VALUE;
        this.f65011Q = (j10 & 4294967295L) | (j10 << 32);
    }

    @Override // p291o1.A
    public final void f(long j10) {
        if (O1.l.b(this.f65011Q, j10)) {
            return;
        }
        this.f65009L.invoke(new O1.l(j10));
        this.f65011Q = j10;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return this.f65010M;
    }
}
