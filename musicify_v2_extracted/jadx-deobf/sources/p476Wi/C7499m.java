package p476Wi;

import bi.C10075n;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0382d;
import p106Ei.InterfaceC1113I;
import p129G.C1477b;
import p495Xi.C7849a;
import p515Yi.C7997b;
import p515Yi.C8006k;
import p583cj.C10371e;
import p583cj.C10372f;
import p583cj.C10374h;
import p626ej.C18322j;
import p838qj.C22852h;
import p838qj.C22856l;
import p838qj.C22864t;
import sj.C23229t;
import sj.EnumC23223n;

/* JADX INFO: renamed from: Wi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7499m {

    /* JADX INFO: renamed from: b */
    public static final Set<C7849a.a> f25462b = C1477b.m2539m(C7849a.a.CLASS);

    /* JADX INFO: renamed from: c */
    public static final Set<C7849a.a> f25463c = C10075n.m14383q0(new C7849a.a[]{C7849a.a.FILE_FACADE, C7849a.a.MULTIFILE_CLASS_PART});

    /* JADX INFO: renamed from: d */
    public static final C10371e f25464d;

    /* JADX INFO: renamed from: e */
    public static final C10371e f25465e;

    /* JADX INFO: renamed from: a */
    public C22856l f25466a;

    static {
        new C10371e(new int[]{1, 1, 2}, false);
        f25464d = new C10371e(new int[]{1, 1, 11}, false);
        f25465e = new C10371e(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX INFO: renamed from: a */
    public final C23229t m9946a(InterfaceC1113I descriptor, InterfaceC7507u kotlinClass) {
        Pair<C10372f, C8006k> pairM14868h;
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(kotlinClass, "kotlinClass");
        C7849a c7849aMo4766b = kotlinClass.mo4766b();
        String[] strArr = c7849aMo4766b.f26788c;
        if (strArr == null) {
            strArr = c7849aMo4766b.f26789d;
        }
        if (strArr != null) {
            if (!f25463c.contains(c7849aMo4766b.f26786a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = kotlinClass.mo4766b().f26790e;
            try {
                if (strArr2 != null) {
                    try {
                        pairM14868h = C10374h.m14868h(strArr, strArr2);
                        if (pairM14868h != null) {
                            C10372f c10372fComponent1 = pairM14868h.component1();
                            C8006k c8006kComponent2 = pairM14868h.component2();
                            m9949d(kotlinClass);
                            m9950e(kotlinClass);
                            C7502p c7502p = new C7502p(kotlinClass, c8006kComponent2, c10372fComponent1, m9947b(kotlinClass));
                            return new C23229t(descriptor, c8006kComponent2, c10372fComponent1, kotlinClass.mo4766b().f26787b, c7502p, m9948c(), "scope for " + c7502p + " in " + descriptor, C7498l.f25461a);
                        }
                    } catch (C18322j e10) {
                        throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
                    }
                }
            } catch (Throwable th2) {
                m9948c().f76157c.getClass();
                if (kotlinClass.mo4766b().f26787b.m14860b(C0382d.m653d(m9948c().f76157c))) {
                    throw th2;
                }
                pairM14868h = null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC23223n m9947b(InterfaceC7507u interfaceC7507u) {
        m9948c().f76157c.getClass();
        int i10 = interfaceC7507u.mo4766b().f26792g;
        return ((i10 & 16) == 0 || (i10 & 32) != 0) ? EnumC23223n.STABLE : EnumC23223n.UNSTABLE;
    }

    /* JADX INFO: renamed from: c */
    public final C22856l m9948c() {
        C22856l c22856l = this.f25466a;
        if (c22856l != null) {
            return c22856l;
        }
        C19981l.m26531m("components");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final C22864t<C10371e> m9949d(InterfaceC7507u interfaceC7507u) {
        m9948c().f76157c.getClass();
        if (interfaceC7507u.mo4766b().f26787b.m14860b(C0382d.m653d(m9948c().f76157c))) {
            return null;
        }
        C10371e c10371e = interfaceC7507u.mo4766b().f26787b;
        C10371e c10371e2 = C10371e.f37936g;
        C10371e c10371eM653d = C0382d.m653d(m9948c().f76157c);
        C10371e c10371eM653d2 = C0382d.m653d(m9948c().f76157c);
        C10371e c10371e3 = interfaceC7507u.mo4766b().f26787b;
        c10371eM653d2.getClass();
        C10371e c10371e4 = c10371e3.f37938f ? c10371e2 : C10371e.f37937h;
        c10371e4.getClass();
        int i10 = c10371eM653d2.f29546b;
        int i11 = c10371e4.f29546b;
        if (i11 <= i10 && (i11 < i10 || c10371e4.f29547c <= c10371eM653d2.f29547c)) {
            c10371e4 = c10371eM653d2;
        }
        return new C22864t<>(c10371e, c10371e2, c10371eM653d, c10371e4, interfaceC7507u.getLocation(), interfaceC7507u.mo4768e());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9950e(InterfaceC7507u interfaceC7507u) {
        m9948c().f76157c.getClass();
        m9948c().f76157c.getClass();
        return (interfaceC7507u.mo4766b().f26792g & 2) != 0 && interfaceC7507u.mo4766b().f26787b.equals(f25464d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: f */
    public final C22852h m9951f(InterfaceC7507u interfaceC7507u) {
        Pair<C10372f, C7997b> pairM14866f;
        C7849a c7849aMo4766b = interfaceC7507u.mo4766b();
        String[] strArr = c7849aMo4766b.f26788c;
        if (strArr == null) {
            strArr = c7849aMo4766b.f26789d;
        }
        if (strArr != null) {
            if (!f25462b.contains(c7849aMo4766b.f26786a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = interfaceC7507u.mo4766b().f26790e;
            try {
                if (strArr2 != null) {
                    try {
                        pairM14866f = C10374h.m14866f(strArr, strArr2);
                        if (pairM14866f != null) {
                            C10372f c10372fComponent1 = pairM14866f.component1();
                            C7997b c7997bComponent2 = pairM14866f.component2();
                            m9949d(interfaceC7507u);
                            m9950e(interfaceC7507u);
                            return new C22852h(c10372fComponent1, c7997bComponent2, interfaceC7507u.mo4766b().f26787b, new C7509w(interfaceC7507u, m9947b(interfaceC7507u)));
                        }
                    } catch (C18322j e10) {
                        throw new IllegalStateException("Could not read data from " + interfaceC7507u.getLocation(), e10);
                    }
                }
            } catch (Throwable th2) {
                m9948c().f76157c.getClass();
                if (interfaceC7507u.mo4766b().f26787b.m14860b(C0382d.m653d(m9948c().f76157c))) {
                    throw th2;
                }
                pairM14866f = null;
            }
        }
        return null;
    }
}
