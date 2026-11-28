package p938wj;

import bi.C10085x;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p168Hi.C1977A;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p699ij.AbstractC19227g;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;

/* JADX INFO: renamed from: wj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24718f implements InterfaceC1124U {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1995T f84193a;

    public C24718f() {
        C24724l c24724l = C24724l.f84205a;
        C1995T c1995tM3297O0 = C1995T.m3297O0(C24724l.f84207c, EnumC1106B.OPEN, C1162q.f3464e, true, C18167f.m24184q(EnumC24714b.ERROR_PROPERTY.m30708a()), InterfaceC1132b.a.DECLARATION, InterfaceC1133b0.f3439a);
        C24721i c24721i = C24724l.f84209e;
        C10085x c10085x = C10085x.f36819a;
        c1995tM3297O0.m3302S0(c24721i, c10085x, null, null, c10085x);
        this.f84193a = c1995tM3297O0;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: C */
    public final boolean mo1844C() {
        return this.f84193a.f6495T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: C0 */
    public final void mo1859C0(Collection<? extends InterfaceC1132b> collection) {
        this.f84193a.f6506l = collection;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        C1995T c1995t = this.f84193a;
        c1995t.getClass();
        return (R) interfaceC1154m.mo1897i(c1995t, d10);
    }

    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: E */
    public final InterfaceC1132b mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        return this.f84193a.mo1860E(interfaceC1138e, enumC1106B, abstractC1160p, aVar);
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: L */
    public final InterfaceC1127X mo1852L() {
        return this.f84193a.f6497V;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: N */
    public final boolean mo1909N() {
        return this.f84193a.f6561f;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: O */
    public final InterfaceC1127X mo1853O() {
        return this.f84193a.f6498W;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: P */
    public final C1977A mo1845P() {
        return this.f84193a.f6503b0;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        this.f84193a.getClass();
        return false;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1124U mo1846a() {
        InterfaceC1124U interfaceC1124UMo1846a = this.f84193a.mo1846a();
        C19981l.m26524f(interfaceC1124UMo1846a, "getOriginal(...)");
        return interfaceC1124UMo1846a;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1124U mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        return this.f84193a.mo1847b(substitutor);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        InterfaceC1150k interfaceC1150kMo1223d = this.f84193a.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        return interfaceC1150kMo1223d;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: e */
    public final InterfaceC1126W mo1848e() {
        return this.f84193a.f6501Z;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        this.f84193a.getClass();
        return false;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        this.f84193a.mo1855g();
        List<InterfaceC1157n0> list = Collections.EMPTY_LIST;
        C19981l.m26524f(list, "getValueParameters(...)");
        return list;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g0 */
    public final <V> V mo1856g0(InterfaceC1130a.a<V> aVar) {
        this.f84193a.getClass();
        return null;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        InterfaceC1441g annotations = this.f84193a.getAnnotations();
        C19981l.m26524f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p106Ei.InterfaceC1124U
    public final C1996U getGetter() {
        return this.f84193a.f6500Y;
    }

    @Override // p106Ei.InterfaceC1132b
    public final InterfaceC1132b.a getKind() {
        InterfaceC1132b.a kind = this.f84193a.getKind();
        C19981l.m26524f(kind, "getKind(...)");
        return kind;
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        C18167f name = this.f84193a.getName();
        C19981l.m26524f(name, "getName(...)");
        return name;
    }

    @Override // p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        return this.f84193a.getReturnType();
    }

    @Override // p106Ei.InterfaceC1155m0
    public final AbstractC23607z getType() {
        AbstractC23607z type = this.f84193a.getType();
        C19981l.m26524f(type, "getType(...)");
        return type;
    }

    @Override // p106Ei.InterfaceC1130a
    public final List<InterfaceC1143g0> getTypeParameters() {
        return this.f84193a.getTypeParameters();
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        AbstractC1164r visibility = this.f84193a.getVisibility();
        C19981l.m26524f(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        InterfaceC1133b0 interfaceC1133b0Mo1225h = this.f84193a.mo1225h();
        C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
        return interfaceC1133b0Mo1225h;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return this.f84193a.f6493M;
    }

    @Override // p106Ei.InterfaceC1159o0
    public final boolean isConst() {
        return this.f84193a.f6492L;
    }

    @Override // p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return this.f84193a.isExternal();
    }

    @Override // p106Ei.InterfaceC1132b, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1124U> mo1857k() {
        Collection<? extends InterfaceC1124U> collectionMo1857k = this.f84193a.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        return collectionMo1857k;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: l0 */
    public final AbstractC19227g<?> mo1910l0() {
        return this.f84193a.mo1910l0();
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106BMo1231p = this.f84193a.mo1231p();
        C19981l.m26524f(enumC1106BMo1231p, "getModality(...)");
        return enumC1106BMo1231p;
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: v */
    public final ArrayList mo1849v() {
        return this.f84193a.mo1849v();
    }

    @Override // p106Ei.InterfaceC1124U
    /* JADX INFO: renamed from: v0 */
    public final C1977A mo1850v0() {
        return this.f84193a.f6502a0;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: w0 */
    public final List<InterfaceC1127X> mo1858w0() {
        List<InterfaceC1127X> listMo1858w0 = this.f84193a.mo1858w0();
        C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
        return listMo1858w0;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: x0 */
    public final boolean mo1911x0() {
        return this.f84193a.f6491H;
    }
}
