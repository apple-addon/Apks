package p214K1;

import p032Ba.C0291N;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: K1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3079k {

    /* JADX INFO: renamed from: K1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3079k {

        /* JADX INFO: renamed from: a */
        public static final a f9992a = new a();

        @Override // p214K1.InterfaceC3079k
        /* JADX INFO: renamed from: a */
        public final long mo4889a() {
            int i10 = C7017y.f23613j;
            return C7017y.f23612i;
        }

        @Override // p214K1.InterfaceC3079k
        /* JADX INFO: renamed from: d */
        public final AbstractC7014v mo4890d() {
            return null;
        }

        @Override // p214K1.InterfaceC3079k
        public final float getAlpha() {
            return Float.NaN;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo4889a();

    /* JADX INFO: renamed from: b */
    default InterfaceC3079k m4897b(InterfaceC21222a<? extends InterfaceC3079k> interfaceC21222a) {
        return !equals(a.f9992a) ? this : interfaceC21222a.invoke();
    }

    /* JADX INFO: renamed from: c */
    default InterfaceC3079k m4898c(InterfaceC3079k interfaceC3079k) {
        boolean z10 = interfaceC3079k instanceof C3070b;
        if (!z10 || !(this instanceof C3070b)) {
            if (!z10 || (this instanceof C3070b)) {
                return (z10 || !(this instanceof C3070b)) ? interfaceC3079k.m4897b(new C0291N(this, 1)) : this;
            }
            return interfaceC3079k;
        }
        C3070b c3070b = (C3070b) interfaceC3079k;
        float f10 = c3070b.f9970b;
        if (Float.isNaN(f10)) {
            f10 = ((C3070b) this).f9970b;
        }
        return new C3070b(c3070b.f9969a, f10);
    }

    /* JADX INFO: renamed from: d */
    AbstractC7014v mo4890d();

    float getAlpha();
}
