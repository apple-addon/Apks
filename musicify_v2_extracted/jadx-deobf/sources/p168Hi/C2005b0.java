package p168Hi;

import dj.C18167f;
import dj.C18169h;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p106Ei.AbstractC1160p;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import tj.InterfaceC23367j;
import tj.InterfaceC23369l;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Hi.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2005b0 extends AbstractC1980D implements InterfaceC2001Z {

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC23369l f6537g0;

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC1141f0 f6538h0;

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC23367j f6539i0;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC1136d f6540j0;

    /* JADX INFO: renamed from: l0 */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f6536l0 = {C19965G.f64588a.mo26499g(new C19993x(C2005b0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: k0 */
    public static final a f6535k0 = new a();

    /* JADX INFO: renamed from: Hi.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2005b0(InterfaceC23369l interfaceC23369l, InterfaceC1141f0 interfaceC1141f0, InterfaceC1136d interfaceC1136d, InterfaceC2001Z interfaceC2001Z, InterfaceC1441g interfaceC1441g, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        super(aVar, interfaceC1141f0, interfaceC2001Z, interfaceC1133b0, interfaceC1441g, C18169h.f58422e);
        this.f6537g0 = interfaceC23369l;
        this.f6538h0 = interfaceC1141f0;
        this.f6394U = interfaceC1141f0.mo1220X();
        this.f6539i0 = interfaceC23369l.mo29655b(new C2003a0(this, 0, interfaceC1136d));
        this.f6540j0 = interfaceC1136d;
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final AbstractC1980D mo1242N0(InterfaceC1132b.a kind, InterfaceC1150k newOwner, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g annotations, C18167f c18167f) {
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(annotations, "annotations");
        InterfaceC1132b.a aVar = InterfaceC1132b.a.DECLARATION;
        if (kind != aVar) {
            InterfaceC1132b.a aVar2 = InterfaceC1132b.a.SYNTHESIZED;
        }
        return new C2005b0(this.f6537g0, this.f6538h0, this.f6540j0, this, annotations, aVar, interfaceC1133b0);
    }

    @Override // p168Hi.InterfaceC2001Z
    /* JADX INFO: renamed from: R */
    public final InterfaceC1136d mo3320R() {
        return this.f6540j0;
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2001Z mo1860E(InterfaceC1138e newOwner, EnumC1106B enumC1106B, AbstractC1160p visibility, InterfaceC1132b.a kind) {
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(visibility, "visibility");
        C19981l.m26525g(kind, "kind");
        AbstractC1980D.a aVarM3279R0 = m3279R0(C23586k0.f78817b);
        aVarM3279R0.f6416b = newOwner;
        aVarM3279R0.f6417c = enumC1106B;
        aVarM3279R0.f6418d = visibility;
        aVarM3279R0.f6420f = kind;
        aVarM3279R0.f6427m = false;
        InterfaceC1150k interfaceC1150kMo1243O0 = aVarM3279R0.f6438x.mo1243O0(aVarM3279R0);
        C19981l.m26523e(interfaceC1150kMo1243O0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC2001Z) interfaceC1150kMo1243O0;
    }

    @Override // p168Hi.AbstractC1980D, p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2001Z mo1846a() {
        InterfaceC1168v interfaceC1168vMo1846a = super.mo1846a();
        C19981l.m26523e(interfaceC1168vMo1846a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC2001Z) interfaceC1168vMo1846a;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v, p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final C2005b0 mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        InterfaceC1168v interfaceC1168vMo1847b = super.mo1847b(substitutor);
        C19981l.m26523e(interfaceC1168vMo1847b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        C2005b0 c2005b0 = (C2005b0) interfaceC1168vMo1847b;
        AbstractC23607z abstractC23607z = c2005b0.f6408g;
        C19981l.m26522d(abstractC23607z);
        InterfaceC1136d interfaceC1136dMo1847b = this.f6540j0.mo1846a().mo1847b(C23586k0.m29935d(abstractC23607z));
        if (interfaceC1136dMo1847b == null) {
            return null;
        }
        c2005b0.f6540j0 = interfaceC1136dMo1847b;
        return c2005b0;
    }

    @Override // p106Ei.InterfaceC1148j
    /* JADX INFO: renamed from: a0 */
    public final boolean mo1877a0() {
        return this.f6540j0.mo1877a0();
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC1148j mo1847b(C23586k0 c23586k0) {
        throw null;
    }

    @Override // p106Ei.InterfaceC1148j
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC1138e mo1878b0() {
        InterfaceC1138e interfaceC1138eMo1878b0 = this.f6540j0.mo1878b0();
        C19981l.m26524f(interfaceC1138eMo1878b0, "getConstructedClass(...)");
        return interfaceC1138eMo1878b0;
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1146i mo1223d() {
        return this.f6538h0;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        AbstractC23607z abstractC23607z = this.f6408g;
        C19981l.m26522d(abstractC23607z);
        return abstractC23607z;
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        return this.f6538h0;
    }
}
