package p434Uf;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: Uf.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6768H extends AbstractC6837z0<Map.Entry<Object, Object>> {

    /* JADX INFO: renamed from: a */
    public final AbstractC6837z0 f22979a;

    /* JADX INFO: renamed from: b */
    public Object f22980b;

    /* JADX INFO: renamed from: c */
    public AbstractC6837z0 f22981c;

    public C6768H(AbstractC6769I abstractC6769I) {
        C6811m0 c6811m0 = abstractC6769I.f22982e;
        AbstractC6772L abstractC6772LMo9133c = c6811m0.f22968a;
        if (abstractC6772LMo9133c == null) {
            abstractC6772LMo9133c = c6811m0.mo9133c();
            c6811m0.f22968a = abstractC6772LMo9133c;
        }
        this.f22979a = abstractC6772LMo9133c.iterator();
        this.f22980b = null;
        this.f22981c = C6777Q.a.f23006d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22981c.hasNext() || this.f22979a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f22981c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f22979a.next();
            this.f22980b = entry.getKey();
            this.f22981c = ((AbstractC6763C) entry.getValue()).iterator();
        }
        Object obj = this.f22980b;
        Objects.requireNonNull(obj);
        return new C6764D(obj, this.f22981c.next());
    }
}
