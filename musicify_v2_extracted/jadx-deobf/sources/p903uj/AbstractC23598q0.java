package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;

/* JADX INFO: renamed from: uj.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23598q0 extends AbstractC23607z {
    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return mo29873L0().mo9719I0();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: K0 */
    public final AbstractC23594o0 mo29958K0() {
        AbstractC23607z abstractC23607zMo29873L0 = mo29873L0();
        while (abstractC23607zMo29873L0 instanceof AbstractC23598q0) {
            abstractC23607zMo29873L0 = ((AbstractC23598q0) abstractC23607zMo29873L0).mo29873L0();
        }
        C19981l.m26523e(abstractC23607zMo29873L0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (AbstractC23594o0) abstractC23607zMo29873L0;
    }

    /* JADX INFO: renamed from: L0 */
    public abstract AbstractC23607z mo29873L0();

    /* JADX INFO: renamed from: M0 */
    public boolean mo29874M0() {
        return true;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        return mo29873L0().mo25156U();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return mo29873L0().mo8499l();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return mo29873L0().mo25157n0();
    }

    public final String toString() {
        return mo29874M0() ? mo29873L0().toString() : "<Not computed yet>";
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return mo29873L0().mo25158y();
    }
}
