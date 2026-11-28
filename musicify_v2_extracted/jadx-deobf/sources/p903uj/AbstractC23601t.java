package p903uj;

import fj.AbstractC18496n;
import fj.C18499q;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p960xj.InterfaceC25193d;

/* JADX INFO: renamed from: uj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23601t extends AbstractC23594o0 implements InterfaceC25193d {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f78833b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23547H f78834c;

    public AbstractC23601t(AbstractC23547H lowerBound, AbstractC23547H upperBound) {
        C19981l.m26525g(lowerBound, "lowerBound");
        C19981l.m26525g(upperBound, "upperBound");
        this.f78833b = lowerBound;
        this.f78834c = upperBound;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public boolean mo9719I0() {
        return mo8496O0().mo9719I0();
    }

    /* JADX INFO: renamed from: O0 */
    public abstract AbstractC23547H mo8496O0();

    /* JADX INFO: renamed from: P0 */
    public abstract String mo8497P0(C18499q c18499q, C18499q c18499q2);

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public C23561W mo25156U() {
        return mo8496O0().mo25156U();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public InterfaceC20897l mo8499l() {
        return mo8496O0().mo8499l();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return mo8496O0().mo25157n0();
    }

    public String toString() {
        return AbstractC18496n.f59739c.m24665Y(this);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return mo8496O0().mo25158y();
    }
}
