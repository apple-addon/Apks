package p395Si;

import bi.C10077p;
import com.apple.android.music.library3.C12960X0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p234L0.C3408a;
import p375Ri.C5442F;
import p649g1.C18623c;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23570c0;
import p903uj.C23576f0;
import p903uj.EnumC23588l0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: Si.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6214g extends AbstractC23578g0 {

    /* JADX INFO: renamed from: d */
    public static final C6208a f20934d;

    /* JADX INFO: renamed from: e */
    public static final C6208a f20935e;

    /* JADX INFO: renamed from: b */
    public final C6213f f20936b;

    /* JADX INFO: renamed from: c */
    public final C23570c0 f20937c;

    static {
        EnumC23588l0 enumC23588l0 = EnumC23588l0.COMMON;
        f20934d = C12960X0.m16706h(enumC23588l0, false, null, 5).m8482c(EnumC6209b.FLEXIBLE_LOWER_BOUND);
        f20935e = C12960X0.m16706h(enumC23588l0, false, null, 5).m8482c(EnumC6209b.FLEXIBLE_UPPER_BOUND);
    }

    public C6214g() {
        C6213f c6213f = new C6213f();
        this.f20936b = c6213f;
        this.f20937c = new C23570c0(c6213f);
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo8487d(AbstractC23607z abstractC23607z) {
        return new C23576f0(m8489h(abstractC23607z, new C6208a(EnumC23588l0.COMMON, false, false, null, 62)));
    }

    /* JADX INFO: renamed from: g */
    public final Pair<AbstractC23547H, Boolean> m8488g(AbstractC23547H abstractC23547H, InterfaceC1138e interfaceC1138e, C6208a c6208a) {
        if (abstractC23547H.mo25157n0().getParameters().isEmpty()) {
            return new Pair<>(abstractC23547H, Boolean.FALSE);
        }
        if (AbstractC0422m.m770z(abstractC23547H)) {
            InterfaceC23572d0 interfaceC23572d0 = abstractC23547H.mo25158y().get(0);
            EnumC23596p0 enumC23596p0Mo29883c = interfaceC23572d0.mo29883c();
            AbstractC23607z type = interfaceC23572d0.getType();
            C19981l.m26524f(type, "getType(...)");
            return new Pair<>(C23542C.m29870c(abstractC23547H.mo25156U(), abstractC23547H.mo25157n0(), C0354c.m568l(new C23576f0(m8489h(type, c6208a), enumC23596p0Mo29883c)), abstractC23547H.mo9719I0(), null), Boolean.FALSE);
        }
        if (C18623c.m24757l(abstractC23547H)) {
            return new Pair<>(C24724l.m30716c(EnumC24723k.ERROR_RAW_TYPE, abstractC23547H.mo25157n0().toString()), Boolean.FALSE);
        }
        InterfaceC20897l interfaceC20897lMo1868K = interfaceC1138e.mo1868K(this);
        C19981l.m26524f(interfaceC20897lMo1868K, "getMemberScope(...)");
        C23561W c23561wMo25156U = abstractC23547H.mo25156U();
        InterfaceC23563Y interfaceC23563YMo1227i = interfaceC1138e.mo1227i();
        C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
        List<InterfaceC1143g0> parameters = interfaceC1138e.mo1227i().getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        List<InterfaceC1143g0> list = parameters;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (InterfaceC1143g0 interfaceC1143g0 : list) {
            C19981l.m26522d(interfaceC1143g0);
            C23570c0 c23570c0 = this.f20937c;
            arrayList.add(this.f20936b.mo7723d(interfaceC1143g0, c6208a, c23570c0, c23570c0.m29911b(interfaceC1143g0, c6208a)));
        }
        return new Pair<>(C23542C.m29872e(c23561wMo25156U, interfaceC23563YMo1227i, arrayList, abstractC23547H.mo9719I0(), interfaceC20897lMo1868K, new C5442F(interfaceC1138e, this, abstractC23547H, c6208a)), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC23607z m8489h(AbstractC23607z abstractC23607z, C6208a c6208a) {
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
            c6208a.getClass();
            return m8489h(this.f20937c.m29911b((InterfaceC1143g0) interfaceC1144hMo1235d, C6208a.m8480a(c6208a, null, true, null, null, 59)), c6208a);
        }
        if (!(interfaceC1144hMo1235d instanceof InterfaceC1138e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC1144hMo1235d).toString());
        }
        InterfaceC1144h interfaceC1144hMo1235d2 = C3408a.m5319x(abstractC23607z).mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d2 instanceof InterfaceC1138e) {
            Pair<AbstractC23547H, Boolean> pairM8488g = m8488g(C3408a.m5313r(abstractC23607z), (InterfaceC1138e) interfaceC1144hMo1235d, f20934d);
            AbstractC23547H abstractC23547HComponent1 = pairM8488g.component1();
            boolean zBooleanValue = pairM8488g.component2().booleanValue();
            Pair<AbstractC23547H, Boolean> pairM8488g2 = m8488g(C3408a.m5319x(abstractC23607z), (InterfaceC1138e) interfaceC1144hMo1235d2, f20935e);
            AbstractC23547H abstractC23547HComponent2 = pairM8488g2.component1();
            return (zBooleanValue || pairM8488g2.component2().booleanValue()) ? new C6216i(abstractC23547HComponent1, abstractC23547HComponent2) : C23542C.m29868a(abstractC23547HComponent1, abstractC23547HComponent2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC1144hMo1235d2 + "\" while for lower it's \"" + interfaceC1144hMo1235d + '\"').toString());
    }
}
