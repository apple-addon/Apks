package Bi;

import Ri.C2042v;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p503yi.AbstractC6943p;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1456b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f1455a = i10;
        this.f1456b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f1456b;
        switch (this.f1455a) {
            case 0:
                m mVar = (m) obj;
                return Arrays.asList(mVar.l().o0(s.l), mVar.l().o0(s.f1489n), mVar.l().o0(s.f1490o), mVar.l().o0(s.f1488m));
            case 1:
                return p042bi.v.R0(((C2042v) obj).f18434o.t());
            default:
                List<p445vi.k> parameters = ((AbstractC6943p) obj).getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        if (p0.h(((p445vi.k) it.next()).getType())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
