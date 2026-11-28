package p659gj;

import dj.C18164c;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1153l0;
import p106Ei.C1109E;
import p106Ei.C1169w;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1159o0;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;

/* JADX INFO: renamed from: gj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18791j {
    static {
        C18164c c18164c = new C18164c("kotlin.jvm.JvmInline");
        c18164c.m24169b();
        C18167f c18167fM24177f = c18164c.f58406a.m24177f();
        C18164c c18164c2 = C18164c.f58405c;
        C18164c.a.m24171a(c18167fM24177f).f58406a.m24175c();
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m24945a(InterfaceC1132b interfaceC1132b) {
        AbstractC1153l0<AbstractC23547H> abstractC1153l0Mo1219T;
        C19981l.m26525g(interfaceC1132b, "<this>");
        if (!(interfaceC1132b instanceof InterfaceC1125V)) {
            return false;
        }
        InterfaceC1124U interfaceC1124UMo1843V = ((InterfaceC1125V) interfaceC1132b).mo1843V();
        C19981l.m26524f(interfaceC1124UMo1843V, "getCorrespondingProperty(...)");
        if (interfaceC1124UMo1843V.mo1853O() != null) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1124UMo1843V.mo1223d();
        InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
        if (interfaceC1138e == null || (abstractC1153l0Mo1219T = interfaceC1138e.mo1219T()) == null) {
            return false;
        }
        C18167f name = interfaceC1124UMo1843V.getName();
        C19981l.m26524f(name, "getName(...)");
        return abstractC1153l0Mo1219T.mo1821a(name);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m24946b(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        return (interfaceC1150k instanceof InterfaceC1138e) && (((InterfaceC1138e) interfaceC1150k).mo1219T() instanceof C1169w);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m24947c(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d != null) {
            return m24946b(interfaceC1144hMo1235d);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m24948d(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        return (interfaceC1150k instanceof InterfaceC1138e) && (((InterfaceC1138e) interfaceC1150k).mo1219T() instanceof C1109E);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m24949e(InterfaceC1159o0 interfaceC1159o0) {
        if (interfaceC1159o0.mo1853O() != null) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1159o0.mo1223d();
        C18167f c18167f = null;
        InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
        if (interfaceC1138e != null) {
            int i10 = C19955d.f64569a;
            AbstractC1153l0<AbstractC23547H> abstractC1153l0Mo1219T = interfaceC1138e.mo1219T();
            C1169w c1169w = abstractC1153l0Mo1219T instanceof C1169w ? (C1169w) abstractC1153l0Mo1219T : null;
            if (c1169w != null) {
                c18167f = c1169w.f3483a;
            }
        }
        return C19981l.m26521c(c18167f, interfaceC1159o0.getName());
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m24950f(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        return m24946b(interfaceC1150k) || m24948d(interfaceC1150k);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m24951g(AbstractC23607z abstractC23607z) {
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d != null) {
            return m24950f(interfaceC1144hMo1235d);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m24952h(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        return (interfaceC1144hMo1235d == null || !m24948d(interfaceC1144hMo1235d) || C23590m0.m29947e(abstractC23607z)) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC23547H m24953i(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
        if (interfaceC1138e != null) {
            int i10 = C19955d.f64569a;
            AbstractC1153l0<AbstractC23547H> abstractC1153l0Mo1219T = interfaceC1138e.mo1219T();
            C1169w c1169w = abstractC1153l0Mo1219T instanceof C1169w ? (C1169w) abstractC1153l0Mo1219T : null;
            if (c1169w != null) {
                return (AbstractC23547H) c1169w.f3484b;
            }
        }
        return null;
    }
}
