package p626ej;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ej.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18318f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f58891b = 0;

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC18320h.f<?, ?>> f58892a;

    /* JADX INFO: renamed from: ej.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18328p f58893a;

        /* JADX INFO: renamed from: b */
        public final int f58894b;

        public a(int i10, InterfaceC18328p interfaceC18328p) {
            this.f58893a = interfaceC18328p;
            this.f58894b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f58893a == aVar.f58893a && this.f58894b == aVar.f58894b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f58893a) * 65535) + this.f58894b;
        }
    }

    static {
        new C18318f(0);
    }

    public C18318f() {
        this.f58892a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m24399a(AbstractC18320h.f<?, ?> fVar) {
        this.f58892a.put(new a(fVar.f58914d.f58908a, fVar.f58911a), fVar);
    }

    public C18318f(int i10) {
        this.f58892a = Collections.EMPTY_MAP;
    }
}
