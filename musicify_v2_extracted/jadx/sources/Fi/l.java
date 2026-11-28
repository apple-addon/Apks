package Fi;

import Ei.D;
import Ei.InterfaceC1069b;
import Ei.a0;
import Ni.K;
import Wi.y;
import java.util.ArrayList;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4458b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f4457a = i10;
        this.f4458b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f4457a) {
            case 0:
                g it = (g) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.x((p087dj.c) this.f4458b);
            case 1:
                kotlin.jvm.internal.l.g((InterfaceC1069b) obj, "it");
                return Boolean.valueOf(K.f13501i.containsKey(y.b((a0) this.f4458b)));
            case 2:
                ((ArrayList) this.f4458b).get(((Number) obj).intValue());
                return null;
            default:
                kotlin.jvm.internal.l.g((D) obj, "it");
                return (AbstractC6333z) this.f4458b;
        }
    }
}
