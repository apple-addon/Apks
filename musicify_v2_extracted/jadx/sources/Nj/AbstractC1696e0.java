package Nj;

import p042bi.C3148l;

/* JADX INFO: renamed from: Nj.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1696e0 extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13616e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3148l<W<?>> f13619d;

    public final void A0(W<?> w) {
        C3148l<W<?>> c3148l = this.f13619d;
        if (c3148l == null) {
            c3148l = new C3148l<>();
            this.f13619d = c3148l;
        }
        c3148l.addLast(w);
    }

    public final void D0(boolean z10) {
        this.f13617b = (z10 ? 4294967296L : 1L) + this.f13617b;
        if (z10) {
            return;
        }
        this.f13618c = true;
    }

    public long L0() {
        return !M0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean M0() {
        C3148l<W<?>> c3148l = this.f13619d;
        if (c3148l == null) {
            return false;
        }
        W<?> wRemoveFirst = c3148l.isEmpty() ? null : c3148l.removeFirst();
        if (wRemoveFirst == null) {
            return false;
        }
        wRemoveFirst.run();
        return true;
    }

    @Override // Nj.C
    public final C v0(int i10, String str) {
        G.b.f(i10);
        return this;
    }

    public final void z0(boolean z10) {
        long j10 = this.f13617b - (z10 ? 4294967296L : 1L);
        this.f13617b = j10;
        if (j10 <= 0 && this.f13618c) {
            shutdown();
        }
    }

    public void shutdown() {
    }
}
