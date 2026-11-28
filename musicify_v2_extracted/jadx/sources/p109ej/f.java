package p109ej;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f57370b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, h.f<?, ?>> f57371a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f57372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57373b;

        public a(int i10, p pVar) {
            this.f57372a = pVar;
            this.f57373b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57372a == aVar.f57372a && this.f57373b == aVar.f57373b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f57372a) * 65535) + this.f57373b;
        }
    }

    static {
        new f(0);
    }

    public f() {
        this.f57371a = new HashMap();
    }

    public final void a(h.f<?, ?> fVar) {
        this.f57371a.put(new a(fVar.f57393d.f57387a, fVar.f57390a), fVar);
    }

    public f(int i10) {
        this.f57371a = Collections.EMPTY_MAP;
    }
}
