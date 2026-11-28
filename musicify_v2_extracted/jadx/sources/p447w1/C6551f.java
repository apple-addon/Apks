package p447w1;

import O0.i;
import kotlin.Unit;
import p291o1.G0;
import p308oi.l;

/* JADX INFO: renamed from: w1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6551f extends i.c implements G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f80134L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f80135M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public l<? super L, Unit> f80136Q;

    public C6551f(l lVar, boolean z10, boolean z11) {
        this.f80134L = z10;
        this.f80135M = z11;
        this.f80136Q = lVar;
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        this.f80136Q.invoke(l);
    }

    @Override // p291o1.G0
    public final boolean T() {
        return this.f80135M;
    }

    @Override // p291o1.G0
    public final boolean X1() {
        return this.f80134L;
    }
}
