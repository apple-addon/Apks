package p292Nj;

import bi.C10073l;
import p129G.C1477b;

/* JADX INFO: renamed from: Nj.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4098e0 extends AbstractC4044C {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f13790e = 0;

    /* JADX INFO: renamed from: b */
    public long f13791b;

    /* JADX INFO: renamed from: c */
    public boolean f13792c;

    /* JADX INFO: renamed from: d */
    public C10073l<AbstractC4083W<?>> f13793d;

    /* JADX INFO: renamed from: A0 */
    public final void m6208A0(AbstractC4083W<?> abstractC4083W) {
        C10073l<AbstractC4083W<?>> c10073l = this.f13793d;
        if (c10073l == null) {
            c10073l = new C10073l<>();
            this.f13793d = c10073l;
        }
        c10073l.addLast(abstractC4083W);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m6209D0(boolean z10) {
        this.f13791b = (z10 ? 4294967296L : 1L) + this.f13791b;
        if (z10) {
            return;
        }
        this.f13792c = true;
    }

    /* JADX INFO: renamed from: L0 */
    public long mo6210L0() {
        return !m6211M0() ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m6211M0() {
        C10073l<AbstractC4083W<?>> c10073l = this.f13793d;
        if (c10073l == null) {
            return false;
        }
        AbstractC4083W<?> abstractC4083WRemoveFirst = c10073l.isEmpty() ? null : c10073l.removeFirst();
        if (abstractC4083WRemoveFirst == null) {
            return false;
        }
        abstractC4083WRemoveFirst.run();
        return true;
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        return this;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m6212z0(boolean z10) {
        long j10 = this.f13791b - (z10 ? 4294967296L : 1L);
        this.f13791b = j10;
        if (j10 <= 0 && this.f13792c) {
            shutdown();
        }
    }

    public void shutdown() {
    }
}
