package p375Ri;

import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.C12960X0;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import fj.AbstractC18496n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0767v;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1157n0;
import p155H4.C1893a;
import p234L0.C3408a;
import p291Ni.C4003B;
import p333Pi.InterfaceC4674g;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p416Ti.InterfaceC6494a;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6841b;
import p435Ui.InterfaceC6842c;
import p435Ui.InterfaceC6844e;
import p435Ui.InterfaceC6847h;
import p435Ui.InterfaceC6852m;
import p435Ui.InterfaceC6854o;
import p649g1.C18623c;
import p699ij.AbstractC19227g;
import p699ij.C19221a;
import p699ij.C19228h;
import p699ij.C19230j;
import p699ij.C19240t;
import p699ij.C19242v;
import p699ij.C19245y;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.EnumC23588l0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import tj.C23360c;
import tj.InterfaceC23366i;
import tj.InterfaceC23367j;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5466i implements InterfaceC4674g {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f18626i;

    /* JADX INFO: renamed from: a */
    public final C4819i f18627a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6840a f18628b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23367j f18629c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i f18630d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC6494a f18631e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23366i f18632f;

    /* JADX INFO: renamed from: g */
    public final boolean f18633g;

    /* JADX INFO: renamed from: h */
    public final boolean f18634h;

    static {
        C19993x c19993x = new C19993x(C5466i.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        C19966H c19966h = C19965G.f64588a;
        f18626i = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C5466i.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, c19966h), C1893a.m3195c(C5466i.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, c19966h)};
    }

    public C5466i(C4819i c10, InterfaceC6840a javaAnnotation, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(javaAnnotation, "javaAnnotation");
        this.f18627a = c10;
        this.f18628b = javaAnnotation;
        C4813c c4813c = c10.f16106a;
        C23360c c23360c = c4813c.f16071a;
        C5463f c5463f = new C5463f(this, 0);
        c23360c.getClass();
        this.f18629c = new C23360c.f(c23360c, c5463f);
        C5464g c5464g = new C5464g(this, 0);
        c23360c.getClass();
        this.f18630d = new C23360c.h(c23360c, c5464g);
        this.f18631e = c4813c.f16080j.m4774a(javaAnnotation);
        C5465h c5465h = new C5465h(this, 0);
        c23360c.getClass();
        this.f18632f = new C23360c.h(c23360c, c5465h);
        this.f18633g = false;
        this.f18634h = z10;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<?>> mo2472a() {
        return (Map) C0767v.m1395f(this.f18632f, f18626i[2]);
    }

    @Override // p333Pi.InterfaceC4674g
    /* JADX INFO: renamed from: b */
    public final boolean mo6846b() {
        return this.f18633g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: c */
    public final C18164c mo2473c() {
        InterfaceC23823l<Object> p8 = f18626i[0];
        InterfaceC23367j interfaceC23367j = this.f18629c;
        C19981l.m26525g(interfaceC23367j, "<this>");
        C19981l.m26525g(p8, "p");
        return (C18164c) interfaceC23367j.invoke();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC19227g<?> m8091d(InterfaceC6841b interfaceC6841b) {
        AbstractC23607z abstractC23607zM777i;
        if (interfaceC6841b instanceof InterfaceC6854o) {
            return C19228h.f61474a.m25602b(null, ((InterfaceC6854o) interfaceC6841b).getValue());
        }
        if (interfaceC6841b instanceof InterfaceC6852m) {
            InterfaceC6852m interfaceC6852m = (InterfaceC6852m) interfaceC6841b;
            return new C19230j(interfaceC6852m.mo5264c(), interfaceC6852m.mo5265d());
        }
        boolean z10 = interfaceC6841b instanceof InterfaceC6844e;
        C4819i c4819i = this.f18627a;
        if (z10) {
            InterfaceC6844e interfaceC6844e = (InterfaceC6844e) interfaceC6841b;
            C18167f name = interfaceC6844e.getName();
            if (name == null) {
                name = C4003B.f13624b;
            }
            C19981l.m26522d(name);
            ArrayList arrayListMo5241b = interfaceC6844e.mo5241b();
            if (!C18623c.m24757l((AbstractC23547H) C0767v.m1395f(this.f18630d, f18626i[1]))) {
                InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(this);
                C19981l.m26522d(interfaceC1138eM26450d);
                InterfaceC1157n0 interfaceC1157n0M5307l = C3408a.m5307l(name, interfaceC1138eM26450d);
                if (interfaceC1157n0M5307l == null || (abstractC23607zM777i = interfaceC1157n0M5307l.getType()) == null) {
                    abstractC23607zM777i = c4819i.f16106a.f16085o.f6462d.m777i(EnumC23596p0.INVARIANT, C24724l.m30716c(EnumC24723k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                }
                ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListMo5241b, 10));
                Iterator it = arrayListMo5241b.iterator();
                while (it.hasNext()) {
                    AbstractC19227g<?> abstractC19227gM8091d = m8091d((InterfaceC6841b) it.next());
                    if (abstractC19227gM8091d == null) {
                        abstractC19227gM8091d = new C19242v(null);
                    }
                    arrayList.add(abstractC19227gM8091d);
                }
                return new C19245y(arrayList, abstractC23607zM777i);
            }
        } else {
            if (interfaceC6841b instanceof InterfaceC6842c) {
                return new C19221a(new C5466i(c4819i, ((InterfaceC6842c) interfaceC6841b).getAnnotation(), false));
            }
            if (interfaceC6841b instanceof InterfaceC6847h) {
                AbstractC23607z abstractC23607zM8486d = c4819i.f16109d.m8486d(((InterfaceC6847h) interfaceC6841b).mo5257a(), C12960X0.m16706h(EnumC23588l0.COMMON, false, null, 7));
                if (!C18623c.m24757l(abstractC23607zM8486d)) {
                    AbstractC23607z type = abstractC23607zM8486d;
                    int i10 = 0;
                    while (AbstractC0422m.m770z(type)) {
                        type = ((InterfaceC23572d0) C10083v.m14470z0(type.mo25158y())).getType();
                        i10++;
                    }
                    InterfaceC1144h interfaceC1144hMo1235d = type.mo25157n0().mo1235d();
                    if (interfaceC1144hMo1235d instanceof InterfaceC1138e) {
                        C18163b c18163bM26452f = C19955d.m26452f(interfaceC1144hMo1235d);
                        return c18163bM26452f == null ? new C19240t(new C19240t.a.C26224a(abstractC23607zM8486d)) : new C19240t(c18163bM26452f, i10);
                    }
                    if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
                        C18164c c18164cM24178g = C0428s.a.f1508a.m24178g();
                        return new C19240t(new C18163b(c18164cM24178g.m24169b(), c18164cM24178g.f58406a.m24177f()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // p127Fi.InterfaceC1436b
    public final AbstractC23607z getType() {
        return (AbstractC23547H) C0767v.m1395f(this.f18630d, f18626i[1]);
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo2474h() {
        return this.f18631e;
    }

    public final String toString() {
        return AbstractC18496n.f59737a.m24698x(this, null);
    }
}
