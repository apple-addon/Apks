package Si;

import Ei.g0;
import Re.C1906e;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p426uj.AbstractC6333z;
import p426uj.c0;
import p426uj.d0;
import p426uj.f0;
import p426uj.m0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends C1906e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20671a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20671a = iArr;
        }
    }

    @Override // Re.C1906e
    public final d0 d(g0 g0Var, Si.a typeAttr, c0 typeParameterUpperBoundEraser, AbstractC6333z abstractC6333z) {
        l.g(typeAttr, "typeAttr");
        l.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!(typeAttr instanceof Si.a)) {
            return super.d(g0Var, typeAttr, typeParameterUpperBoundEraser, abstractC6333z);
        }
        if (!typeAttr.f20657d) {
            typeAttr = typeAttr.c(b.INFLEXIBLE);
        }
        int i10 = a.f20671a[typeAttr.f20656c.ordinal()];
        if (i10 == 1) {
            return new f0(abstractC6333z, p0.INVARIANT);
        }
        if (i10 != 2 && i10 != 3) {
            throw new n();
        }
        if (!g0Var.B().a()) {
            return new f0(p232kj.d.e(g0Var).o(), p0.INVARIANT);
        }
        List<g0> parameters = abstractC6333z.n0().getParameters();
        l.f(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new f0(abstractC6333z, p0.OUT_VARIANCE) : m0.k(g0Var, typeAttr);
    }
}
