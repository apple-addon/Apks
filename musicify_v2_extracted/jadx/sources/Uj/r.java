package Uj;

import Nj.C1709l;
import Nj.InterfaceC1688a0;
import Nj.M;
import Nj.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends Nj.C implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f22956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f22957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22958d;

    /* JADX WARN: Multi-variable type inference failed */
    public r(Nj.C c10, String str) {
        P p8 = c10 instanceof P ? (P) c10 : null;
        this.f22956b = p8 == null ? M.f13573a : p8;
        this.f22957c = c10;
        this.f22958d = str;
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        this.f22957c.c0(eVar, runnable);
    }

    @Override // Nj.P
    public final InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        return this.f22956b.h(j10, runnable, eVar);
    }

    @Override // Nj.C
    public final void l0(p108ei.e eVar, Runnable runnable) {
        this.f22957c.l0(eVar, runnable);
    }

    @Override // Nj.P
    public final void n(long j10, C1709l c1709l) {
        this.f22956b.n(j10, c1709l);
    }

    @Override // Nj.C
    public final boolean o0(p108ei.e eVar) {
        return this.f22957c.o0(eVar);
    }

    @Override // Nj.C
    public final String toString() {
        return this.f22958d;
    }
}
