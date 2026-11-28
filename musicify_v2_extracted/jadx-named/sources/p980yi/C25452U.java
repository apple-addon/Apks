package p980yi;

import ai.C8535l;
import ai.C8544u;
import ai.EnumC8536m;
import bi.C10085x;
import bj.C10088a;
import dj.C18167f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p095E7.C1016m;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1168v;
import p155H4.C1893a;
import p231Ki.C3361f;
import p271Mi.EnumC3767c;
import p515Yi.C8006k;
import p515Yi.C8008m;
import p515Yi.C8014s;
import p552aj.C8554e;
import p552aj.C8556g;
import p583cj.C10371e;
import p583cj.C10372f;
import p626ej.AbstractC18320h;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21237p;
import p838qj.C22834E;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25452U extends AbstractC25437E {

    /* JADX INFO: renamed from: b */
    public final Class<?> f87579b;

    /* JADX INFO: renamed from: c */
    public final Object f87580c;

    /* JADX INFO: renamed from: yi.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC25437E.a {

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f87581g;

        /* JADX INFO: renamed from: c */
        public final C25477j0.a f87582c;

        /* JADX INFO: renamed from: d */
        public final C25477j0.a f87583d;

        /* JADX INFO: renamed from: e */
        public final Object f87584e;

        /* JADX INFO: renamed from: f */
        public final Object f87585f;

        static {
            C19993x c19993x = new C19993x(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
            C19966H c19966h = C19965G.f64588a;
            f87581g = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, c19966h), C1893a.m3195c(a.class, "members", "getMembers()Ljava/util/Collection;", 0, c19966h)};
        }

        public a(C25452U c25452u) {
            super(c25452u);
            this.f87582c = C25477j0.m31609a(null, new C1016m(c25452u, 1));
            this.f87583d = C25477j0.m31609a(null, new C25448P(this));
            EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
            this.f87584e = C8535l.m11030a(enumC8536m, new C25449Q(this, c25452u));
            this.f87585f = C8535l.m11030a(enumC8536m, new C25450S(this));
            C25477j0.m31609a(null, new C25451T(this, c25452u));
        }
    }

    /* JADX INFO: renamed from: yi.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C19980k implements InterfaceC21237p<C22834E, C8008m, InterfaceC1124U> {

        /* JADX INFO: renamed from: a */
        public static final b f87586a = new b(2, C22834E.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);

        @Override // p803oi.InterfaceC21237p
        public final InterfaceC1124U invoke(C22834E c22834e, C8008m c8008m) {
            C22834E p8 = c22834e;
            C8008m p10 = c8008m;
            C19981l.m26525g(p8, "p0");
            C19981l.m26525g(p10, "p1");
            return p8.m29141f(p10);
        }
    }

    public C25452U(Class<?> jClass) {
        C19981l.m26525g(jClass, "jClass");
        this.f87579b = jClass;
        this.f87580c = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25447O(this));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25452U) {
            return C19981l.m26521c(this.f87579b, ((C25452U) obj).f87579b);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19973d
    /* JADX INFO: renamed from: g */
    public final Class<?> mo26511g() {
        return this.f87579b;
    }

    public final int hashCode() {
        return this.f87579b.hashCode();
    }

    @Override // p980yi.AbstractC25437E
    /* JADX INFO: renamed from: n */
    public final Collection<InterfaceC1148j> mo31577n() {
        return C10085x.f36819a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25437E
    /* JADX INFO: renamed from: o */
    public final Collection<InterfaceC1168v> mo31578o(C18167f c18167f) {
        a aVar = (a) this.f87580c.getValue();
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = a.f87581g[1];
        Object objInvoke = aVar.f87583d.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return ((InterfaceC20897l) objInvoke).mo3367f(c18167f, EnumC3767c.FROM_REFLECTION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25437E
    /* JADX INFO: renamed from: p */
    public final InterfaceC1124U mo31579p(int i10) {
        C8544u c8544u = (C8544u) ((a) this.f87580c.getValue()).f87585f.getValue();
        if (c8544u == null) {
            return null;
        }
        C10372f c10372f = (C10372f) c8544u.f29533a;
        C8006k c8006k = (C8006k) c8544u.f29534b;
        C10371e c10371e = (C10371e) c8544u.f29535c;
        AbstractC18320h.f<C8006k, List<C8008m>> packageLocalVariable = C10088a.f36835n;
        C19981l.m26524f(packageLocalVariable, "packageLocalVariable");
        C8008m c8008m = (C8008m) C8554e.m11046b(c8006k, packageLocalVariable, i10);
        if (c8008m == null) {
            return null;
        }
        C8014s c8014s = c8006k.f27575g;
        C19981l.m26524f(c8014s, "getTypeTable(...)");
        return (InterfaceC1124U) C25489p0.m31627f(this.f87579b, c8008m, c10372f, new C8556g(c8014s), c10371e, b.f87586a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25437E
    /* JADX INFO: renamed from: s */
    public final Class<?> mo31581s() {
        Class<?> cls = (Class) ((a) this.f87580c.getValue()).f87584e.getValue();
        return cls == null ? this.f87579b : cls;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25437E
    /* JADX INFO: renamed from: t */
    public final Collection<InterfaceC1124U> mo31582t(C18167f c18167f) {
        a aVar = (a) this.f87580c.getValue();
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = a.f87581g[1];
        Object objInvoke = aVar.f87583d.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return ((InterfaceC20897l) objInvoke).mo3365b(c18167f, EnumC3767c.FROM_REFLECTION);
    }

    public final String toString() {
        return "file class " + C3361f.m5235a(this.f87579b).m24160a();
    }
}
