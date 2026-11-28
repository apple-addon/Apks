package p798od;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.AbstractC16308l;
import com.fasterxml.jackson.core.C16298b;
import com.fasterxml.jackson.core.C16300d;
import id.AbstractC19141a;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p013Ad.C0125k;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.C0361j;
import p035Bd.C0367p;
import p035Bd.C0369r;
import p292Nj.C4130u0;
import p649g1.C18623c;
import p674hd.InterfaceC18946p;
import p674hd.InterfaceC18954x;
import p736kd.AbstractC19916b;
import p736kd.C19915a;
import p736kd.C19917c;
import p780nd.C20801e;
import p832qd.C22796a;
import p832qd.C22799d;
import p854rd.C22955b;
import p898ud.C23482C;
import p898ud.C23500o;
import p898ud.C23504s;
import p898ud.InterfaceC23485F;
import p933wd.C24685h;
import p954xd.AbstractC25106i;
import p954xd.C25103f;

/* JADX INFO: renamed from: od.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21198p extends AbstractC16308l implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final C22796a f69059f;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a */
    public final C21197o f69060a;

    /* JADX INFO: renamed from: b */
    public final C21203u f69061b;

    /* JADX INFO: renamed from: c */
    public final AbstractC25106i f69062c;

    /* JADX INFO: renamed from: d */
    public final C25103f f69063d;

    /* JADX INFO: renamed from: e */
    public final C21187e f69064e;

    static {
        C0125k.m283J1(AbstractC21192j.class);
        C23504s c23504s = new C23504s();
        c23504s.f78573a = new C0361j<>(48, 48);
        c23504s.f78574b = true;
        f69059f = new C22796a(null, c23504s, C0128n.f433c, C0369r.f1259x, Locale.getDefault(), C16298b.f53876b);
    }

    public C21198p() {
        C22796a c22796a;
        int i10 = 7;
        new ConcurrentHashMap(64, 0.6f, 2);
        C21197o c21197o = new C21197o();
        System.currentTimeMillis();
        new AtomicReference(new C18623c(i10));
        System.currentTimeMillis();
        new AtomicReference(new C4130u0(i10));
        c21197o.f53883b = C16300d.f53879e;
        c21197o.f53884c = C16300d.f53880f;
        c21197o.f53885d = C16300d.f53881g;
        c21197o.f53882a = this;
        this.f69060a = c21197o;
        C24685h c24685h = new C24685h();
        C0367p c0367p = new C0367p();
        AbstractC21189g[] abstractC21189gArr = C0128n.f432b;
        C23482C c23482c = new C23482C();
        C23500o c23500o = new C23500o();
        C22796a c22796a2 = f69059f;
        if (c22796a2.f75981a == c23500o) {
            c22796a = c22796a2;
        } else {
            c22796a = new C22796a(c23500o, c22796a2.f75982b, c22796a2.f75983c, c22796a2.f75984d, c22796a2.f75985e, c22796a2.f75986f);
        }
        InterfaceC18946p.b bVar = InterfaceC18946p.b.f60776e;
        InterfaceC18954x.a aVar = InterfaceC18954x.a.f60781c;
        InterfaceC23485F.a aVar2 = InterfaceC23485F.a.f78479f;
        C22799d c22799d = new C22799d();
        c22799d.f75988a = bVar;
        this.f69061b = new C21203u(c22796a, c24685h, c23482c, c0367p, c22799d);
        this.f69064e = new C21187e(c22796a, c24685h, c23482c, c0367p, c22799d);
        C21203u c21203u = this.f69061b;
        EnumC21196n enumC21196n = EnumC21196n.SORT_PROPERTIES_ALPHABETICALLY;
        if (c21203u.m29125g(enumC21196n)) {
            C21203u c21203u2 = this.f69061b;
            c21203u2.getClass();
            int i11 = ~new EnumC21196n[]{enumC21196n}[0].mo27938e();
            int i12 = c21203u2.f75994a;
            int i13 = i11 & i12;
            this.f69061b = i13 != i12 ? new C21203u(c21203u2, i13, c21203u2.f69082y) : c21203u2;
            C21187e c21187e = this.f69064e;
            c21187e.getClass();
            int i14 = ~new EnumC21196n[]{enumC21196n}[0].mo27938e();
            int i15 = c21187e.f75994a;
            int i16 = i14 & i15;
            this.f69064e = i16 != i15 ? new C21187e(c21187e, i16, c21187e.f69046x) : c21187e;
        }
        this.f69062c = new AbstractC25106i.a();
        int i17 = C22955b.f76667b;
        new ConcurrentHashMap(64, 0.75f, 4);
        new HashMap(8);
        this.f69063d = C25103f.f85667c;
    }

    /* JADX INFO: renamed from: a */
    public final void m27951a(AbstractC19916b abstractC19916b, Object obj) throws IOException {
        Closeable closeable = null;
        C21203u c21203u = this.f69061b;
        c21203u.getClass();
        EnumC21204v enumC21204v = EnumC21204v.INDENT_OUTPUT;
        int i10 = c21203u.f69082y;
        if (enumC21204v.m27963g(i10) && abstractC19916b.f53887a == null) {
            C20801e c20801e = c21203u.f69081x;
            if (c20801e != null) {
                c20801e.getClass();
                c20801e = new C20801e(c20801e);
            }
            if (c20801e != null) {
                abstractC19916b.f53887a = c20801e;
            }
        }
        boolean zM27963g = EnumC21204v.WRITE_BIGDECIMAL_AS_PLAIN.m27963g(i10);
        if (zM27963g) {
            int iM20142g = zM27963g ? AbstractC16302f.b.WRITE_BIGDECIMAL_AS_PLAIN.m20142g() : 0;
            int i11 = iM20142g;
            int i12 = abstractC19916b.f61347b;
            int i13 = (iM20142g & i11) | ((~i11) & i12);
            int i14 = i12 ^ i13;
            if (i14 != 0) {
                abstractC19916b.f61347b = i13;
                abstractC19916b.getClass();
                if ((AbstractC19141a.f61346e & i14) != 0) {
                    abstractC19916b.f61348c = AbstractC16302f.b.WRITE_NUMBERS_AS_STRINGS.m20141e(i13);
                    AbstractC16302f.b bVar = AbstractC16302f.b.ESCAPE_NON_ASCII;
                    if (bVar.m20141e(i14)) {
                        if (bVar.m20141e(i13)) {
                            abstractC19916b.f64441h = 127;
                        } else {
                            abstractC19916b.f64441h = 0;
                        }
                    }
                    AbstractC16302f.b bVar2 = AbstractC16302f.b.STRICT_DUPLICATE_DETECTION;
                    if (bVar2.m20141e(i14)) {
                        if (bVar2.m20141e(i13)) {
                            C19917c c19917c = abstractC19916b.f61349d;
                            if (c19917c.f64445d == null) {
                                c19917c.f64445d = new C19915a(abstractC19916b);
                                abstractC19916b.f61349d = c19917c;
                            }
                        } else {
                            C19917c c19917c2 = abstractC19916b.f61349d;
                            c19917c2.f64445d = null;
                            abstractC19916b.f61349d = c19917c2;
                        }
                    }
                }
                abstractC19916b.f64443k = !AbstractC16302f.b.QUOTE_FIELD_NAMES.m20141e(i13);
            }
        }
        if (!c21203u.m27962j(EnumC21204v.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            try {
                m27952b(c21203u).m31217z(abstractC19916b, obj);
                abstractC19916b.close();
                return;
            } catch (Exception e10) {
                Annotation[] annotationArr = C0358g.f1227a;
                abstractC19916b.m26358P0(AbstractC16302f.b.AUTO_CLOSE_JSON_CONTENT);
                try {
                    abstractC19916b.close();
                } catch (Exception e11) {
                    e10.addSuppressed(e11);
                }
                if (e10 instanceof IOException) {
                    throw ((IOException) e10);
                }
                C0358g.m593q(e10);
                throw new RuntimeException(e10);
            }
        }
        Closeable closeable2 = (Closeable) obj;
        try {
            m27952b(c21203u).m31217z(abstractC19916b, obj);
            try {
                closeable2.close();
                abstractC19916b.close();
            } catch (Exception e12) {
                e = e12;
                Annotation[] annotationArr2 = C0358g.f1227a;
                abstractC19916b.m26358P0(AbstractC16302f.b.AUTO_CLOSE_JSON_CONTENT);
                try {
                    abstractC19916b.close();
                } catch (Exception e13) {
                    e.addSuppressed(e13);
                }
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Exception e14) {
                        e.addSuppressed(e14);
                    }
                }
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                C0358g.m593q(e);
                throw new RuntimeException(e);
            }
        } catch (Exception e15) {
            e = e15;
            closeable = closeable2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC25106i.a m27952b(C21203u c21203u) {
        C25103f c25103f = this.f69063d;
        AbstractC25106i.a aVar = (AbstractC25106i.a) this.f69062c;
        aVar.getClass();
        return new AbstractC25106i.a(aVar, c21203u, c25103f);
    }
}
