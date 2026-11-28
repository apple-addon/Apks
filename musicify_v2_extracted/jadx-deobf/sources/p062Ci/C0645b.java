package p062Ci;

import bi.AbstractC10052D;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.C0428s;
import p040Bi.InterfaceC0412c;
import p106Ei.AbstractC1153l0;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.C1167u;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1139e0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p107Ej.C1173a;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC2008d;
import p168Hi.C2007c0;
import p782nj.InterfaceC20897l;
import p902ui.C23534e;
import p902ui.C23535f;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23567b;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;
import tj.C23360c;

/* JADX INFO: renamed from: Ci.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0645b extends AbstractC2008d {

    /* JADX INFO: renamed from: x */
    public static final C18163b f2172x = new C18163b(C0428s.f1476l, C18167f.m24182o("Function"));

    /* JADX INFO: renamed from: y */
    public static final C18163b f2173y = new C18163b(C0428s.f1473i, C18167f.m24182o("KFunction"));

    /* JADX INFO: renamed from: e */
    public final C23360c f2174e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0412c f2175f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0649f f2176g;

    /* JADX INFO: renamed from: h */
    public final int f2177h;

    /* JADX INFO: renamed from: j */
    public final a f2178j;

    /* JADX INFO: renamed from: k */
    public final C0647d f2179k;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC1143g0> f2180l;

    /* JADX INFO: renamed from: Ci.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC23567b {
        public a() {
            super(C0645b.this.f2174e);
        }

        @Override // p903uj.AbstractC23567b, p903uj.InterfaceC23563Y
        /* JADX INFO: renamed from: d */
        public final InterfaceC1144h mo1235d() {
            return C0645b.this;
        }

        @Override // p903uj.InterfaceC23563Y
        /* JADX INFO: renamed from: e */
        public final boolean mo1236e() {
            return true;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: g */
        public final Collection<AbstractC23607z> mo1237g() {
            List listM14390t;
            C0645b c0645b = C0645b.this;
            AbstractC0649f abstractC0649f = c0645b.f2176g;
            AbstractC0649f.a aVar = AbstractC0649f.a.f2184c;
            if (C19981l.m26521c(abstractC0649f, aVar)) {
                listM14390t = C0354c.m568l(C0645b.f2172x);
            } else {
                boolean zM26521c = C19981l.m26521c(abstractC0649f, AbstractC0649f.b.f2185c);
                int i10 = c0645b.f2177h;
                if (zM26521c) {
                    listM14390t = C10076o.m14390t(C0645b.f2173y, new C18163b(C0428s.f1476l, aVar.m1245a(i10)));
                } else {
                    AbstractC0649f.d dVar = AbstractC0649f.d.f2187c;
                    if (C19981l.m26521c(abstractC0649f, dVar)) {
                        listM14390t = C0354c.m568l(C0645b.f2172x);
                    } else {
                        if (!C19981l.m26521c(abstractC0649f, AbstractC0649f.c.f2186c)) {
                            int i11 = C1173a.f3486a;
                            throw new IllegalStateException("should not be called");
                        }
                        listM14390t = C10076o.m14390t(C0645b.f2173y, new C18163b(C0428s.f1470f, dVar.m1245a(i10)));
                    }
                }
            }
            InterfaceC1108D interfaceC1108DMo1223d = c0645b.f2175f.mo1223d();
            List<C18163b> list = listM14390t;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (C18163b c18163b : list) {
                InterfaceC1138e interfaceC1138eM1964a = C1167u.m1964a(interfaceC1108DMo1223d, c18163b);
                if (interfaceC1138eM1964a == null) {
                    throw new IllegalStateException(("Built-in class " + c18163b + " not found").toString());
                }
                List listM14421H0 = C10083v.m14421H0(interfaceC1138eM1964a.mo1227i().getParameters().size(), c0645b.f2180l);
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(listM14421H0, 10));
                Iterator it = listM14421H0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C23576f0(((InterfaceC1143g0) it.next()).mo1865m()));
                }
                C23561W.f78775b.getClass();
                arrayList.add(C23542C.m29869b(C23561W.f78776c, interfaceC1138eM1964a, arrayList2));
            }
            return C10083v.m14426M0(arrayList);
        }

        @Override // p903uj.InterfaceC23563Y
        public final List<InterfaceC1143g0> getParameters() {
            return C0645b.this.f2180l;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: k */
        public final InterfaceC1139e0 mo1238k() {
            return InterfaceC1139e0.a.f3444a;
        }

        @Override // p903uj.AbstractC23567b
        /* JADX INFO: renamed from: p */
        public final InterfaceC1138e mo1235d() {
            return C0645b.this;
        }

        public final String toString() {
            return C0645b.this.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0645b(C23360c c23360c, InterfaceC0412c containingDeclaration, AbstractC0649f abstractC0649f, int i10) {
        super(c23360c, abstractC0649f.m1245a(i10));
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        this.f2174e = c23360c;
        this.f2175f = containingDeclaration;
        this.f2176g = abstractC0649f;
        this.f2177h = i10;
        this.f2178j = new a();
        this.f2179k = new C0647d(c23360c, this);
        ArrayList arrayList = new ArrayList();
        C23535f c23535f = new C23535f(1, i10, 1);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(c23535f, 10));
        Iterator<Integer> it = c23535f.iterator();
        while (((C23534e) it).f78737c) {
            int iMo2110a = ((AbstractC10052D) it).mo2110a();
            arrayList.add(C2007c0.m3326Q0(this, EnumC23596p0.IN_VARIANCE, C18167f.m24182o("P" + iMo2110a), arrayList.size(), this.f2174e));
            arrayList2.add(Unit.f64582a);
        }
        arrayList.add(C2007c0.m3326Q0(this, EnumC23596p0.OUT_VARIANCE, C18167f.m24182o("R"), arrayList.size(), this.f2174e));
        this.f2180l = C10083v.m14426M0(arrayList);
        EnumC0646c.a aVar = EnumC0646c.Companion;
        AbstractC0649f functionTypeKind = this.f2176g;
        aVar.getClass();
        C19981l.m26525g(functionTypeKind, "functionTypeKind");
        if (functionTypeKind.equals(AbstractC0649f.a.f2184c) || functionTypeKind.equals(AbstractC0649f.d.f2187c) || functionTypeKind.equals(AbstractC0649f.b.f2185c)) {
            return;
        }
        functionTypeKind.equals(AbstractC0649f.c.f2186c);
    }

    @Override // p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: A */
    public final boolean mo1216A() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: F */
    public final /* bridge */ /* synthetic */ InterfaceC1136d mo1217F() {
        return null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: G0 */
    public final boolean mo1218G0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: T */
    public final AbstractC1153l0<AbstractC23547H> mo1219T() {
        return null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: Z */
    public final boolean mo1221Z() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: c0 */
    public final boolean mo1222c0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        return this.f2175f;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ Collection mo1224f() {
        return C10085x.f36819a;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return InterfaceC1441g.a.f4468a;
    }

    @Override // p106Ei.InterfaceC1138e
    public final EnumC1140f getKind() {
        return EnumC1140f.INTERFACE;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.h PUBLIC = C1162q.f3464e;
        C19981l.m26524f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        return InterfaceC1133b0.f3439a;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        return this.f2178j;
    }

    @Override // p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    public final boolean isInline() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: j0 */
    public final InterfaceC20897l mo1228j0() {
        return InterfaceC20897l.b.f67795b;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: k0 */
    public final /* bridge */ /* synthetic */ InterfaceC1138e mo1229k0() {
        return null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: n */
    public final List<InterfaceC1143g0> mo1230n() {
        return this.f2180l;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        return EnumC1106B.ABSTRACT;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: q */
    public final boolean mo1232q() {
        return false;
    }

    @Override // p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: t */
    public final InterfaceC20897l mo1233t(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f2179k;
    }

    public final String toString() {
        String strM24185e = getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return strM24185e;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: z */
    public final /* bridge */ /* synthetic */ Collection mo1234z() {
        return C10085x.f36819a;
    }
}
