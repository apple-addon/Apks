package p355Qj;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import p376Rj.AbstractC5487b;
import p376Rj.AbstractC5489d;
import p376Rj.C5488c;

/* JADX INFO: renamed from: Qj.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4823A0 extends AbstractC5489d<C4901y0<?>> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<Object> f16119a = new AtomicReference<>(null);

    @Override // p376Rj.AbstractC5489d
    /* JADX INFO: renamed from: a */
    public final boolean mo7094a(AbstractC5487b abstractC5487b) {
        AtomicReference<Object> atomicReference = this.f16119a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(C4903z0.f16479a);
        return true;
    }

    @Override // p376Rj.AbstractC5489d
    /* JADX INFO: renamed from: b */
    public final Continuation[] mo7095b(AbstractC5487b abstractC5487b) {
        this.f16119a.set(null);
        return C5488c.f18707a;
    }
}
