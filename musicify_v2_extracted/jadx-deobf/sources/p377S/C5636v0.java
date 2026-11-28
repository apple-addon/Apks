package p377S;

import com.google.android.exoplayer2.util.Log;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;

/* JADX INFO: renamed from: S.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5636v0 extends AbstractC5630t0 {

    /* JADX INFO: renamed from: L */
    public EnumC5624r0 f19101L;

    /* JADX INFO: renamed from: M */
    public boolean f19102M;

    @Override // p377S.AbstractC5630t0, p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f19101L == EnumC5624r0.Min ? interfaceC20547u.mo27068v(i10) : interfaceC20547u.mo27069x(i10);
    }

    @Override // p377S.AbstractC5630t0
    /* JADX INFO: renamed from: r2 */
    public final long mo8227r2(InterfaceC20506Z interfaceC20506Z, long j10) {
        int iMo27068v = this.f19101L == EnumC5624r0.Min ? interfaceC20506Z.mo27068v(C4287a.m6452g(j10)) : interfaceC20506Z.mo27069x(C4287a.m6452g(j10));
        if (iMo27068v < 0) {
            iMo27068v = 0;
        }
        if (iMo27068v < 0) {
            C4295i.m6479a("width must be >= 0");
        }
        return C4288b.m6466h(iMo27068v, iMo27068v, 0, Log.LOG_LEVEL_OFF);
    }

    @Override // p377S.AbstractC5630t0, p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f19101L == EnumC5624r0.Min ? interfaceC20547u.mo27068v(i10) : interfaceC20547u.mo27069x(i10);
    }

    @Override // p377S.AbstractC5630t0
    /* JADX INFO: renamed from: s2 */
    public final boolean mo8228s2() {
        return this.f19102M;
    }
}
