package p920w0;

import ai.C8537n;
import p170I.InterfaceC2049E;
import p963y0.EnumC25222A;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.U2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24006U2 {

    /* JADX INFO: renamed from: w0.U2$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80422a;

        static {
            int[] iArr = new int[EnumC25222A.values().length];
            try {
                iArr[EnumC25222A.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25222A.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25222A.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25222A.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC25222A.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC25222A.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f80422a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2049E<T> m30345a(InterfaceC23999T2 interfaceC23999T2, EnumC25222A enumC25222A) {
        switch (a.f80422a[enumC25222A.ordinal()]) {
            case 1:
                return interfaceC23999T2.mo30335f();
            case 2:
                return interfaceC23999T2.mo30330a();
            case 3:
                return interfaceC23999T2.mo30332c();
            case 4:
                return interfaceC23999T2.mo30331b();
            case 5:
                return interfaceC23999T2.mo30334e();
            case 6:
                return interfaceC23999T2.mo30333d();
            default:
                throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2049E m30346b(EnumC25222A enumC25222A, InterfaceC25604n interfaceC25604n) {
        return m30345a((InterfaceC23999T2) interfaceC25604n.mo31835y(C24040Z1.f80620a), enumC25222A);
    }
}
