package p980yi;

import ai.C8537n;
import bi.C10075n;
import dj.C18167f;
import fj.C18499q;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p106Ei.InterfaceC1121Q;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.C1444j;
import p155H4.C1893a;
import p738kj.C19955d;
import p782nj.C20890e;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import vi.InterfaceC23822k;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25453V implements InterfaceC23822k {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f87587e;

    /* JADX INFO: renamed from: a */
    public final AbstractC25488p<?> f87588a;

    /* JADX INFO: renamed from: b */
    public final int f87589b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23822k.a f87590c;

    /* JADX INFO: renamed from: d */
    public final C25477j0.a f87591d;

    /* JADX INFO: renamed from: yi.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Type {

        /* JADX INFO: renamed from: a */
        public final Type[] f87592a;

        /* JADX INFO: renamed from: b */
        public final int f87593b;

        public a(Type[] types) {
            C19981l.m26525g(types, "types");
            this.f87592a = types;
            this.f87593b = Arrays.hashCode(types);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f87592a, ((a) obj).f87592a);
            }
            return false;
        }

        @Override // java.lang.reflect.Type
        public final String getTypeName() {
            return C10075n.m14368b0(this.f87592a, ", ", "[", "]", null, 56);
        }

        public final int hashCode() {
            return this.f87593b;
        }

        public final String toString() {
            return getTypeName();
        }
    }

    static {
        C19993x c19993x = new C19993x(C25453V.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        C19966H c19966h = C19965G.f64588a;
        f87587e = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C25453V.class, "annotations", "getAnnotations()Ljava/util/List;", 0, c19966h)};
    }

    public C25453V(AbstractC25488p<?> abstractC25488p, int i10, InterfaceC23822k.a kind, InterfaceC21222a<? extends InterfaceC1121Q> interfaceC21222a) {
        C19981l.m26525g(kind, "kind");
        this.f87588a = abstractC25488p;
        this.f87589b = i10;
        this.f87590c = kind;
        this.f87591d = C25477j0.m31609a(null, interfaceC21222a);
        C25477j0.m31609a(null, new C20890e(this, 1));
    }

    @Override // vi.InterfaceC23822k
    /* JADX INFO: renamed from: d */
    public final boolean mo30176d() {
        InterfaceC1121Q interfaceC1121QM31594g = m31594g();
        return (interfaceC1121QM31594g instanceof InterfaceC1157n0) && ((InterfaceC1157n0) interfaceC1121QM31594g).mo1907t0() != null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25453V)) {
            return false;
        }
        C25453V c25453v = (C25453V) obj;
        if (C19981l.m26521c(this.f87588a, c25453v.f87588a)) {
            return this.f87589b == c25453v.f87589b;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC1121Q m31594g() {
        InterfaceC23823l<Object> interfaceC23823l = f87587e[0];
        Object objInvoke = this.f87591d.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return (InterfaceC1121Q) objInvoke;
    }

    @Override // vi.InterfaceC23822k
    public final int getIndex() {
        return this.f87589b;
    }

    @Override // vi.InterfaceC23822k
    public final InterfaceC23822k.a getKind() {
        return this.f87590c;
    }

    @Override // vi.InterfaceC23822k
    public final String getName() {
        InterfaceC1121Q interfaceC1121QM31594g = m31594g();
        InterfaceC1157n0 interfaceC1157n0 = interfaceC1121QM31594g instanceof InterfaceC1157n0 ? (InterfaceC1157n0) interfaceC1121QM31594g : null;
        if (interfaceC1157n0 != null && !interfaceC1157n0.mo1223d().mo1854e0()) {
            C18167f name = interfaceC1157n0.getName();
            C19981l.m26524f(name, "getName(...)");
            if (!name.f58415b) {
                return name.m24185e();
            }
        }
        return null;
    }

    @Override // vi.InterfaceC23822k
    public final C25467e0 getType() {
        AbstractC23607z type = m31594g().getType();
        C19981l.m26524f(type, "getType(...)");
        return new C25467e0(type, new C1444j(this, 2));
    }

    public final int hashCode() {
        return Integer.hashCode(this.f87589b) + (this.f87588a.hashCode() * 31);
    }

    @Override // vi.InterfaceC23822k
    /* JADX INFO: renamed from: l */
    public final boolean mo30177l() {
        InterfaceC1121Q interfaceC1121QM31594g = m31594g();
        InterfaceC1157n0 interfaceC1157n0 = interfaceC1121QM31594g instanceof InterfaceC1157n0 ? (InterfaceC1157n0) interfaceC1121QM31594g : null;
        if (interfaceC1157n0 != null) {
            return C19955d.m26447a(interfaceC1157n0);
        }
        return false;
    }

    public final String toString() {
        String strM31613b;
        C18499q c18499q = C25483m0.f87671a;
        StringBuilder sb2 = new StringBuilder();
        int i10 = C25483m0.a.f87672a[this.f87590c.ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            sb2.append("parameter #" + this.f87589b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC1132b interfaceC1132bMo31588r = this.f87588a.mo31588r();
        if (interfaceC1132bMo31588r instanceof InterfaceC1124U) {
            strM31613b = C25483m0.m31614c((InterfaceC1124U) interfaceC1132bMo31588r);
        } else {
            if (!(interfaceC1132bMo31588r instanceof InterfaceC1168v)) {
                throw new IllegalStateException(("Illegal callable: " + interfaceC1132bMo31588r).toString());
            }
            strM31613b = C25483m0.m31613b((InterfaceC1168v) interfaceC1132bMo31588r);
        }
        sb2.append(strM31613b);
        return sb2.toString();
    }
}
