package p150H;

import ai.C8537n;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.C7003l0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1838w0 extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, C7003l0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7003l0 f5943a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1761M0 f5944b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1765O0 f5945c;

    /* JADX INFO: renamed from: H.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5946a;

        static {
            int[] iArr = new int[EnumC1818m0.values().length];
            try {
                iArr[EnumC1818m0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1818m0.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1818m0.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5946a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838w0(C7003l0 c7003l0, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0) {
        super(1);
        this.f5943a = c7003l0;
        this.f5944b = abstractC1761M0;
        this.f5945c = abstractC1765O0;
    }

    @Override // p803oi.InterfaceC21233l
    public final C7003l0 invoke(EnumC1818m0 enumC1818m0) {
        C7003l0 c7003l0;
        int i10 = a.f5946a[enumC1818m0.ordinal()];
        if (i10 != 1) {
            AbstractC1761M0 abstractC1761M0 = this.f5944b;
            c7003l0 = null;
            AbstractC1765O0 abstractC1765O0 = this.f5945c;
            if (i10 == 2) {
                C1778V0 c1778v0 = abstractC1761M0.mo2990a().f5841d;
                if (c1778v0 != null) {
                    c7003l0 = new C7003l0(c1778v0.f5750b);
                } else {
                    C1778V0 c1778v1 = abstractC1765O0.mo2992a().f5841d;
                    if (c1778v1 != null) {
                        c7003l0 = new C7003l0(c1778v1.f5750b);
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                C1778V0 c1778v2 = abstractC1765O0.mo2992a().f5841d;
                if (c1778v2 != null) {
                    c7003l0 = new C7003l0(c1778v2.f5750b);
                } else {
                    C1778V0 c1778v3 = abstractC1761M0.mo2990a().f5841d;
                    if (c1778v3 != null) {
                        c7003l0 = new C7003l0(c1778v3.f5750b);
                    }
                }
            }
        } else {
            c7003l0 = this.f5943a;
        }
        return new C7003l0(c7003l0 != null ? c7003l0.f23591a : C7003l0.f23589b);
    }
}
