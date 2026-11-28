package Xj;

import Nj.AbstractC1704i0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f extends AbstractC1704i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f26484b;

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        a.c(this.f26484b, runnable, 6);
    }

    @Override // Nj.C
    public final void l0(p108ei.e eVar, Runnable runnable) {
        a.c(this.f26484b, runnable, 2);
    }

    @Override // Nj.AbstractC1704i0
    public final Executor z0() {
        return this.f26484b;
    }
}
