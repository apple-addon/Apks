package p377S;

import com.google.android.exoplayer2.util.Log;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;

/* JADX INFO: renamed from: S.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5618p0 extends AbstractC5630t0 {

    /* JADX INFO: renamed from: L */
    public EnumC5624r0 f19073L;

    /* JADX INFO: renamed from: M */
    public boolean f19074M;

    @Override // p377S.AbstractC5630t0, p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f19073L == EnumC5624r0.Min ? interfaceC20547u.mo27067o(i10) : interfaceC20547u.mo27066f(i10);
    }

    @Override // p377S.AbstractC5630t0, p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f19073L == EnumC5624r0.Min ? interfaceC20547u.mo27067o(i10) : interfaceC20547u.mo27066f(i10);
    }

    @Override // p377S.AbstractC5630t0
    /* JADX INFO: renamed from: r2 */
    public final long mo8227r2(InterfaceC20506Z interfaceC20506Z, long j10) {
        int iMo27067o = this.f19073L == EnumC5624r0.Min ? interfaceC20506Z.mo27067o(C4287a.m6453h(j10)) : interfaceC20506Z.mo27066f(C4287a.m6453h(j10));
        if (iMo27067o < 0) {
            iMo27067o = 0;
        }
        if (iMo27067o < 0) {
            C4295i.m6479a("height must be >= 0");
        }
        return C4288b.m6466h(0, Log.LOG_LEVEL_OFF, iMo27067o, iMo27067o);
    }

    @Override // p377S.AbstractC5630t0
    /* JADX INFO: renamed from: s2 */
    public final boolean mo8228s2() {
        return this.f19074M;
    }
}
