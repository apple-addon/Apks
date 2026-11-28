package p813p6;

import com.airbnb.epoxy.AbstractC10420f;
import com.airbnb.epoxy.AbstractC10469w;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p170I.C2084W;

/* JADX INFO: renamed from: p6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21526d {

    /* JADX INFO: renamed from: a */
    public final AbstractC10420f f69797a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f69798b;

    /* JADX INFO: renamed from: p6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Class<? extends AbstractC10469w<?>> f69799a;

        /* JADX INFO: renamed from: b */
        public final int f69800b;

        /* JADX INFO: renamed from: c */
        public final int f69801c;

        public a(int i10, int i11, Class cls) {
            this.f69799a = cls;
            this.f69800b = i10;
            this.f69801c = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f69799a.equals(aVar.f69799a) && this.f69800b == aVar.f69800b && this.f69801c == aVar.f69801c;
        }

        public final int hashCode() {
            return C2084W.m3470a(this.f69801c, C2084W.m3470a(this.f69800b, this.f69799a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CacheKey(epoxyModelClass=");
            sb2.append(this.f69799a);
            sb2.append(", spanSize=");
            sb2.append(this.f69800b);
            sb2.append(", viewType=");
            return C1592m.m2677b(this.f69801c, ", signature=null)", sb2);
        }
    }

    public C21526d(AbstractC10420f adapter) {
        C19981l.m26525g(adapter, "adapter");
        C19981l.m26525g(null, "errorHandler");
        this.f69797a = adapter;
        this.f69798b = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC10469w<?>> a m28224a(AbstractC21523a<T, ?, ?> abstractC21523a, T t9, int i10) {
        AbstractC10420f abstractC10420f = this.f69797a;
        int i11 = abstractC10420f.f38073d;
        return new a(i11 > 1 ? t9.m14992z(i11, i10, abstractC10420f.mo8627d()) : 1, t9.mo14694n(), t9.getClass());
    }
}
