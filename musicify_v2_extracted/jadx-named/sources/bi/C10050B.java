package bi;

import dk.C18179g;
import fk.C18583x;
import java.util.Iterator;
import p803oi.InterfaceC21222a;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10050B implements Iterable, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36771a;

    /* JADX INFO: renamed from: b */
    public final Object f36772b;

    public /* synthetic */ C10050B(Object obj, int i10) {
        this.f36771a = i10;
        this.f36772b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f36771a) {
            case 0:
                return new C10051C((Iterator) ((InterfaceC21222a) this.f36772b).invoke());
            default:
                return new C18179g((C18583x) this.f36772b);
        }
    }
}
