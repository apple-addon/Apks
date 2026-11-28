package p168Hi;

import ai.C8535l;
import ai.C8543t;
import bi.C10077p;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p062Ci.C0648e;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p699ij.AbstractC19227g;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Hi.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2011e0 extends AbstractC2013f0 implements InterfaceC1157n0 {

    /* JADX INFO: renamed from: f */
    public final int f6551f;

    /* JADX INFO: renamed from: g */
    public final boolean f6552g;

    /* JADX INFO: renamed from: h */
    public final boolean f6553h;

    /* JADX INFO: renamed from: j */
    public final boolean f6554j;

    /* JADX INFO: renamed from: k */
    public final AbstractC23607z f6555k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC1157n0 f6556l;

    /* JADX INFO: renamed from: Hi.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C2011e0 {

        /* JADX INFO: renamed from: x */
        public final C8543t f6557x;

        public a(InterfaceC1168v interfaceC1168v, InterfaceC1157n0 interfaceC1157n0, int i10, InterfaceC1441g interfaceC1441g, C18167f c18167f, AbstractC23607z abstractC23607z, boolean z10, boolean z11, boolean z12, AbstractC23607z abstractC23607z2, InterfaceC1133b0 interfaceC1133b0, InterfaceC21222a interfaceC21222a) {
            super(interfaceC1168v, interfaceC1157n0, i10, interfaceC1441g, c18167f, abstractC23607z, z10, z11, z12, abstractC23607z2, interfaceC1133b0);
            this.f6557x = C8535l.m11031b(interfaceC21222a);
        }

        @Override // p168Hi.C2011e0, p106Ei.InterfaceC1157n0
        /* JADX INFO: renamed from: r0 */
        public final InterfaceC1157n0 mo1906r0(C0648e c0648e, C18167f c18167f, int i10) {
            InterfaceC1441g annotations = getAnnotations();
            C19981l.m26524f(annotations, "<get-annotations>(...)");
            AbstractC23607z type = getType();
            C19981l.m26524f(type, "getType(...)");
            boolean zMo1908z0 = mo1908z0();
            InterfaceC1133b0.a aVar = InterfaceC1133b0.f3439a;
            C2009d0 c2009d0 = new C2009d0(this, 0);
            return new a(c0648e, null, i10, annotations, c18167f, type, zMo1908z0, this.f6553h, this.f6554j, this.f6555k, aVar, c2009d0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2011e0(InterfaceC1130a containingDeclaration, InterfaceC1157n0 interfaceC1157n0, int i10, InterfaceC1441g annotations, C18167f name, AbstractC23607z outType, boolean z10, boolean z11, boolean z12, AbstractC23607z abstractC23607z, InterfaceC1133b0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(annotations, "annotations");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(outType, "outType");
        C19981l.m26525g(source, "source");
        this.f6551f = i10;
        this.f6552g = z10;
        this.f6553h = z11;
        this.f6554j = z12;
        this.f6555k = abstractC23607z;
        this.f6556l = interfaceC1157n0 == null ? this : interfaceC1157n0;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1901m(this, d10);
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: N */
    public final boolean mo1909N() {
        return false;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1152l mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        if (substitutor.f78818a.mo25163e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p106Ei.InterfaceC1157n0
    public final int getIndex() {
        return this.f6551f;
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.i LOCAL = C1162q.f3465f;
        C19981l.m26524f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<InterfaceC1157n0> mo1857k() {
        Collection<? extends InterfaceC1130a> collectionMo1857k = mo1223d().mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1130a> collection = collectionMo1857k;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1130a) it.next()).mo1855g().get(this.f6551f));
        }
        return arrayList;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: l0 */
    public final /* bridge */ /* synthetic */ AbstractC19227g mo1910l0() {
        return null;
    }

    @Override // p106Ei.InterfaceC1157n0
    /* JADX INFO: renamed from: m0 */
    public final boolean mo1904m0() {
        return this.f6554j;
    }

    @Override // p106Ei.InterfaceC1157n0
    /* JADX INFO: renamed from: p0 */
    public final boolean mo1905p0() {
        return this.f6553h;
    }

    @Override // p106Ei.InterfaceC1157n0
    /* JADX INFO: renamed from: r0 */
    public InterfaceC1157n0 mo1906r0(C0648e c0648e, C18167f c18167f, int i10) {
        InterfaceC1441g annotations = getAnnotations();
        C19981l.m26524f(annotations, "<get-annotations>(...)");
        AbstractC23607z type = getType();
        C19981l.m26524f(type, "getType(...)");
        boolean zMo1908z0 = mo1908z0();
        InterfaceC1133b0.a aVar = InterfaceC1133b0.f3439a;
        return new C2011e0(c0648e, null, i10, annotations, c18167f, type, zMo1908z0, this.f6553h, this.f6554j, this.f6555k, aVar);
    }

    @Override // p106Ei.InterfaceC1157n0
    /* JADX INFO: renamed from: t0 */
    public final AbstractC23607z mo1907t0() {
        return this.f6555k;
    }

    @Override // p106Ei.InterfaceC1157n0
    /* JADX INFO: renamed from: z0 */
    public final boolean mo1908z0() {
        if (!this.f6552g) {
            return false;
        }
        InterfaceC1132b.a kind = ((InterfaceC1132b) mo1223d()).getKind();
        kind.getClass();
        return kind != InterfaceC1132b.a.FAKE_OVERRIDE;
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1130a mo1223d() {
        InterfaceC1150k interfaceC1150kMo1223d = super.mo1223d();
        C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1130a) interfaceC1150kMo1223d;
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1157n0 mo1846a() {
        InterfaceC1157n0 interfaceC1157n0 = this.f6556l;
        return interfaceC1157n0 == this ? this : interfaceC1157n0.mo1846a();
    }
}
