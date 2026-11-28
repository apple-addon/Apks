package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23593o extends AbstractC23547H {
    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public boolean mo9719I0() {
        return mo9722Q0().mo9719I0();
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract AbstractC23547H mo9722Q0();

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC23547H mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return mo9723S0((AbstractC23547H) kotlinTypeRefiner.mo29925c(mo9722Q0()));
    }

    /* JADX INFO: renamed from: S0 */
    public abstract AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H);

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public C23561W mo25156U() {
        return mo9722Q0().mo25156U();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return mo9722Q0().mo8499l();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return mo9722Q0().mo25157n0();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return mo9722Q0().mo25158y();
    }
}
