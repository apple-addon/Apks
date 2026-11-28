package Nj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: renamed from: Nj.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1725t0 extends C1733x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13660c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1725t0(InterfaceC1721r0 interfaceC1721r0) {
        super(true);
        boolean z10 = true;
        j0(interfaceC1721r0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1733x0.f13667b;
        InterfaceC1717p interfaceC1717p = (InterfaceC1717p) atomicReferenceFieldUpdater.get(this);
        C1719q c1719q = interfaceC1717p instanceof C1719q ? (C1719q) interfaceC1717p : null;
        if (c1719q == null) {
            z10 = false;
            break;
        }
        C1733x0 c1733x0H = c1719q.h();
        while (!c1733x0H.a0()) {
            InterfaceC1717p interfaceC1717p2 = (InterfaceC1717p) atomicReferenceFieldUpdater.get(c1733x0H);
            C1719q c1719q2 = interfaceC1717p2 instanceof C1719q ? (C1719q) interfaceC1717p2 : null;
            if (c1719q2 == null) {
                z10 = false;
                break;
            }
            c1733x0H = c1719q2.h();
        }
        this.f13660c = z10;
    }

    @Override // Nj.C1733x0
    public final boolean a0() {
        return this.f13660c;
    }

    @Override // Nj.C1733x0
    public final boolean b0() {
        return true;
    }

    public final boolean z0() {
        return m0(Unit.f62964a);
    }
}
