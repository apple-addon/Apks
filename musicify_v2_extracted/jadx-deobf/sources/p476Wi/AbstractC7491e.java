package p476Wi;

import kotlin.jvm.internal.C19981l;
import p040Bi.C0432w;
import p106Ei.InterfaceC1133b0;
import p210Ji.C2935g;
import p515Yi.C8008m;
import p552aj.C8551b;
import p583cj.C10371e;
import p583cj.C10374h;
import p699ij.AbstractC19227g;
import p699ij.C19218A;
import p699ij.C19219B;
import p699ij.C19220C;
import p699ij.C19224d;
import p699ij.C19233m;
import p699ij.C19241u;
import p699ij.C19243w;
import p699ij.C19246z;
import p803oi.InterfaceC21237p;
import p838qj.AbstractC22837H;
import p838qj.EnumC22847c;
import p838qj.InterfaceC22848d;
import p903uj.AbstractC23607z;
import tj.C23360c;
import tj.InterfaceC23364g;

/* JADX INFO: renamed from: Wi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7491e<A, C> extends AbstractC7492f<A, C7495i<? extends A, ? extends C>> implements InterfaceC22848d<A, C> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23364g<InterfaceC7507u, C7495i<A, C>> f25429b;

    public AbstractC7491e(C23360c c23360c, C2935g c2935g) {
        super(c2935g);
        this.f25429b = c23360c.m29658e(new C7487a(this));
    }

    @Override // p838qj.InterfaceC22848d
    /* JADX INFO: renamed from: e */
    public final C mo9912e(AbstractC22837H abstractC22837H, C8008m proto, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(proto, "proto");
        return m9914s(abstractC22837H, proto, EnumC22847c.PROPERTY_GETTER, abstractC23607z, C7488b.f25420a);
    }

    @Override // p838qj.InterfaceC22848d
    /* JADX INFO: renamed from: g */
    public final C mo9913g(AbstractC22837H abstractC22837H, C8008m proto, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(proto, "proto");
        return m9914s(abstractC22837H, proto, EnumC22847c.PROPERTY, abstractC23607z, C7489c.f25421a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public final C m9914s(AbstractC22837H abstractC22837H, C8008m c8008m, EnumC22847c enumC22847c, AbstractC23607z abstractC23607z, InterfaceC21237p<? super C7495i<? extends A, ? extends C>, ? super C7510x, ? extends C> interfaceC21237p) {
        C cInvoke;
        InterfaceC7507u interfaceC7507uM9931a = AbstractC7492f.b.m9931a(abstractC22837H, true, true, C8551b.f29551B.m11037c(c8008m.f27611d), C10374h.m14864d(c8008m), this.f25430a, ((C7496j) this).f25440f);
        if (interfaceC7507uM9931a == null) {
            if (abstractC22837H instanceof AbstractC22837H.a) {
                InterfaceC1133b0 interfaceC1133b0 = ((AbstractC22837H.a) abstractC22837H).f76108c;
                C7509w c7509w = interfaceC1133b0 instanceof C7509w ? (C7509w) interfaceC1133b0 : null;
                if (c7509w != null) {
                    interfaceC7507uM9931a = c7509w.f25488b;
                } else {
                    interfaceC7507uM9931a = null;
                }
            } else {
                interfaceC7507uM9931a = null;
            }
        }
        if (interfaceC7507uM9931a != null) {
            C10371e c10371e = interfaceC7507uM9931a.mo4766b().f26787b;
            C10371e version = C7499m.f25465e;
            C19981l.m26525g(version, "version");
            C7510x c7510xM9916n = AbstractC7492f.m9916n(c8008m, abstractC22837H.f76106a, abstractC22837H.f76107b, enumC22847c, c10371e.m11035a(version.f29546b, version.f29547c, version.f29548d));
            if (c7510xM9916n != null && (cInvoke = interfaceC21237p.invoke((Object) ((C23360c.k) this.f25429b).invoke(interfaceC7507uM9931a), c7510xM9916n)) != null) {
                if (C0432w.m805a(abstractC23607z)) {
                    cInvoke = (C) ((AbstractC19227g) cInvoke);
                    if (cInvoke instanceof C19224d) {
                        return (C) new C19246z(((Number) ((C19224d) cInvoke).f61473a).byteValue());
                    }
                    if (cInvoke instanceof C19243w) {
                        return (C) new C19220C(((Number) ((C19243w) cInvoke).f61473a).shortValue());
                    }
                    if (cInvoke instanceof C19233m) {
                        return (C) new C19218A(((Number) ((C19233m) cInvoke).f61473a).intValue());
                    }
                    if (cInvoke instanceof C19241u) {
                        return (C) new C19219B(((Number) ((C19241u) cInvoke).f61473a).longValue());
                    }
                }
                return (C) cInvoke;
            }
        }
        return null;
    }
}
