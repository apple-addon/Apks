package Uf;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends z0<Map.Entry<Object, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f22687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f22688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f22689c;

    public H(I i10) {
        m0 m0Var = i10.f22690e;
        L lC = m0Var.f22676a;
        if (lC == null) {
            lC = m0Var.c();
            m0Var.f22676a = lC;
        }
        this.f22687a = lC.iterator();
        this.f22688b = null;
        this.f22689c = Q.a.f22714d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22689c.hasNext() || this.f22687a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f22689c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f22687a.next();
            this.f22688b = entry.getKey();
            this.f22689c = ((C) entry.getValue()).iterator();
        }
        Object obj = this.f22688b;
        Objects.requireNonNull(obj);
        return new D(obj, this.f22689c.next());
    }
}
