package p292Nj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: renamed from: Nj.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4128t0 extends C4136x0 {

    /* JADX INFO: renamed from: c */
    public final boolean f13834c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4128t0(InterfaceC4124r0 interfaceC4124r0) {
        super(true);
        boolean z10 = true;
        m6289j0(interfaceC4124r0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4136x0.f13841b;
        InterfaceC4119p interfaceC4119p = (InterfaceC4119p) atomicReferenceFieldUpdater.get(this);
        C4121q c4121q = interfaceC4119p instanceof C4121q ? (C4121q) interfaceC4119p : null;
        if (c4121q == null) {
            z10 = false;
            break;
        }
        C4136x0 c4136x0M6275h = c4121q.m6275h();
        while (!c4136x0M6275h.mo6255a0()) {
            InterfaceC4119p interfaceC4119p2 = (InterfaceC4119p) atomicReferenceFieldUpdater.get(c4136x0M6275h);
            C4121q c4121q2 = interfaceC4119p2 instanceof C4121q ? (C4121q) interfaceC4119p2 : null;
            if (c4121q2 == null) {
                z10 = false;
                break;
            }
            c4136x0M6275h = c4121q2.m6275h();
        }
        this.f13834c = z10;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: a0 */
    public final boolean mo6255a0() {
        return this.f13834c;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: b0 */
    public final boolean mo6256b0() {
        return true;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m6257z0() {
        return m6292m0(Unit.f64582a);
    }
}
