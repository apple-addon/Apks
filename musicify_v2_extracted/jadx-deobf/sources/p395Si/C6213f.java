package p395Si;

import ai.C8537n;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p371Re.C5266e;
import p738kj.C19955d;
import p903uj.AbstractC23607z;
import p903uj.C23570c0;
import p903uj.C23576f0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: Si.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6213f extends C5266e {

    /* JADX INFO: renamed from: Si.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20933a;

        static {
            int[] iArr = new int[EnumC6209b.values().length];
            try {
                iArr[EnumC6209b.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6209b.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6209b.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20933a = iArr;
        }
    }

    @Override // p371Re.C5266e
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo7723d(InterfaceC1143g0 interfaceC1143g0, C6208a typeAttr, C23570c0 typeParameterUpperBoundEraser, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(typeAttr, "typeAttr");
        C19981l.m26525g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!(typeAttr instanceof C6208a)) {
            return super.mo7723d(interfaceC1143g0, typeAttr, typeParameterUpperBoundEraser, abstractC23607z);
        }
        if (!typeAttr.f20919d) {
            typeAttr = typeAttr.m8482c(EnumC6209b.INFLEXIBLE);
        }
        int i10 = a.f20933a[typeAttr.f20918c.ordinal()];
        if (i10 == 1) {
            return new C23576f0(abstractC23607z, EnumC23596p0.INVARIANT);
        }
        if (i10 != 2 && i10 != 3) {
            throw new C8537n();
        }
        if (!interfaceC1143g0.mo1861B().m29959a()) {
            return new C23576f0(C19955d.m26451e(interfaceC1143g0).m783o(), EnumC23596p0.INVARIANT);
        }
        List<InterfaceC1143g0> parameters = abstractC23607z.mo25157n0().getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new C23576f0(abstractC23607z, EnumC23596p0.OUT_VARIANCE) : C23590m0.m29953k(interfaceC1143g0, typeAttr);
    }
}
