package p317p6;

import G8.m;
import I.W;
import com.airbnb.epoxy.AbstractC3229f;
import com.airbnb.epoxy.AbstractC3245w;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3229f f68110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f68111b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends AbstractC3245w<?>> f68112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f68113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f68114c;

        public a(int i10, int i11, Class cls) {
            this.f68112a = cls;
            this.f68113b = i10;
            this.f68114c = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f68112a.equals(aVar.f68112a) && this.f68113b == aVar.f68113b && this.f68114c == aVar.f68114c;
        }

        public final int hashCode() {
            return W.a(this.f68114c, W.a(this.f68113b, this.f68112a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CacheKey(epoxyModelClass=");
            sb2.append(this.f68112a);
            sb2.append(", spanSize=");
            sb2.append(this.f68113b);
            sb2.append(", viewType=");
            return m.b(this.f68114c, ", signature=null)", sb2);
        }
    }

    public d(AbstractC3229f adapter) {
        l.g(adapter, "adapter");
        l.g(null, "errorHandler");
        this.f68110a = adapter;
        this.f68111b = new LinkedHashMap();
    }

    public final <T extends AbstractC3245w<?>> a a(p317p6.a<T, ?, ?> aVar, T t9, int i10) {
        AbstractC3229f abstractC3229f = this.f68110a;
        int i11 = abstractC3229f.f37485d;
        return new a(i11 > 1 ? t9.z(i11, i10, abstractC3229f.d()) : 1, t9.n(), t9.getClass());
    }
}
