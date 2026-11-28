package p150H;

import ai.C8537n;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1828r0 extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, Float> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1761M0 f5921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1765O0 f5922b;

    /* JADX INFO: renamed from: H.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5923a;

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
            f5923a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1828r0(AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0) {
        super(1);
        this.f5921a = abstractC1761M0;
        this.f5922b = abstractC1765O0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    @Override // p803oi.InterfaceC21233l
    public final Float invoke(EnumC1818m0 enumC1818m0) {
        int i10 = a.f5923a[enumC1818m0.ordinal()];
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
                if (this.f5922b.mo2992a().f5838a != null) {
                    f10 = 0.0f;
                }
            } else if (this.f5921a.mo2990a().f5838a != null) {
                f10 = 0.0f;
            }
        }
        return Float.valueOf(f10);
    }
}
