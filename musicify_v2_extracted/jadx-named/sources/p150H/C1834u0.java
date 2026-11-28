package p150H;

import ai.C8537n;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1834u0 extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, Float> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1761M0 f5935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1765O0 f5936b;

    /* JADX INFO: renamed from: H.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5937a;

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
            f5937a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1834u0(AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0) {
        super(1);
        this.f5935a = abstractC1761M0;
        this.f5936b = abstractC1765O0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Float invoke(EnumC1818m0 enumC1818m0) {
        int i10 = a.f5937a[enumC1818m0.ordinal()];
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                C1778V0 c1778v0 = this.f5935a.mo2990a().f5841d;
                if (c1778v0 != null) {
                    f10 = c1778v0.f5749a;
                }
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                C1778V0 c1778v1 = this.f5936b.mo2992a().f5841d;
                if (c1778v1 != null) {
                    f10 = c1778v1.f5749a;
                }
            }
        }
        return Float.valueOf(f10);
    }
}
