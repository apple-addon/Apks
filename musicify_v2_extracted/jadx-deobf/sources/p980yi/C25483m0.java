package p980yi;

import bi.C10083v;
import dj.C18167f;
import fj.AbstractC18496n;
import fj.C18499q;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p903uj.AbstractC23607z;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: yi.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25483m0 {

    /* JADX INFO: renamed from: a */
    public static final C18499q f87671a = AbstractC18496n.f59737a;

    /* JADX INFO: renamed from: yi.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87672a;

        static {
            int[] iArr = new int[InterfaceC23822k.a.values().length];
            try {
                iArr[InterfaceC23822k.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC23822k.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC23822k.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87672a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m31612a(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        InterfaceC1127X interfaceC1127XM31628g = C25489p0.m31628g(interfaceC1132b);
        InterfaceC1127X interfaceC1127XMo1853O = interfaceC1132b.mo1853O();
        if (interfaceC1127XM31628g != null) {
            AbstractC23607z type = interfaceC1127XM31628g.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append(m31615d(type));
            sb2.append(".");
        }
        boolean z10 = (interfaceC1127XM31628g == null || interfaceC1127XMo1853O == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        if (interfaceC1127XMo1853O != null) {
            AbstractC23607z type2 = interfaceC1127XMo1853O.getType();
            C19981l.m26524f(type2, "getType(...)");
            sb2.append(m31615d(type2));
            sb2.append(".");
        }
        if (z10) {
            sb2.append(")");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m31613b(InterfaceC1168v descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        m31612a(descriptor, sb2);
        C18167f name = descriptor.getName();
        C19981l.m26524f(name, "getName(...)");
        sb2.append(f87671a.m24657P(name, true));
        List<InterfaceC1157n0> listMo1855g = descriptor.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        C10083v.m14452h0(listMo1855g, sb2, ", ", "(", ")", C25478k.f87656c, 48);
        sb2.append(": ");
        AbstractC23607z returnType = descriptor.getReturnType();
        C19981l.m26522d(returnType);
        sb2.append(m31615d(returnType));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m31614c(InterfaceC1124U descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.mo1909N() ? "var " : "val ");
        m31612a(descriptor, sb2);
        C18167f name = descriptor.getName();
        C19981l.m26524f(name, "getName(...)");
        sb2.append(f87671a.m24657P(name, true));
        sb2.append(": ");
        AbstractC23607z type = descriptor.getType();
        C19981l.m26524f(type, "getType(...)");
        sb2.append(m31615d(type));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m31615d(AbstractC23607z type) {
        C19981l.m26525g(type, "type");
        return f87671a.m24665Y(type);
    }
}
