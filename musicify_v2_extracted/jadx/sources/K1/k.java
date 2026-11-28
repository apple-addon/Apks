package K1;

import Ba.N;
import V0.AbstractC2555v;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9880a = new a();

        @Override // K1.k
        public final long a() {
            int i10 = C2558y.f23312j;
            return C2558y.f23311i;
        }

        @Override // K1.k
        public final AbstractC2555v d() {
            return null;
        }

        @Override // K1.k
        public final float getAlpha() {
            return Float.NaN;
        }
    }

    long a();

    default k b(p308oi.a<? extends k> aVar) {
        return !equals(a.f9880a) ? this : aVar.invoke();
    }

    default k c(k kVar) {
        boolean z10 = kVar instanceof b;
        if (!z10 || !(this instanceof b)) {
            if (!z10 || (this instanceof b)) {
                return (z10 || !(this instanceof b)) ? kVar.b(new N(this, 1)) : this;
            }
            return kVar;
        }
        b bVar = (b) kVar;
        float f10 = bVar.f9858b;
        if (Float.isNaN(f10)) {
            f10 = ((b) this).f9858b;
        }
        return new b(bVar.f9857a, f10);
    }

    AbstractC2555v d();

    float getAlpha();
}
