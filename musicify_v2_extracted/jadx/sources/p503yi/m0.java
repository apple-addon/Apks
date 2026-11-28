package p503yi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.X;
import Ei.n0;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;
import p087dj.f;
import p130fj.n;
import p130fj.q;
import p426uj.AbstractC6333z;
import p445vi.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f85768a = n.f58189a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85769a;

        static {
            int[] iArr = new int[k.a.values().length];
            try {
                iArr[k.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f85769a = iArr;
        }
    }

    public static void a(InterfaceC1069b interfaceC1069b, StringBuilder sb2) {
        X xG = p0.g(interfaceC1069b);
        X xO = interfaceC1069b.O();
        if (xG != null) {
            AbstractC6333z type = xG.getType();
            l.f(type, "getType(...)");
            sb2.append(d(type));
            sb2.append(".");
        }
        boolean z10 = (xG == null || xO == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        if (xO != null) {
            AbstractC6333z type2 = xO.getType();
            l.f(type2, "getType(...)");
            sb2.append(d(type2));
            sb2.append(".");
        }
        if (z10) {
            sb2.append(")");
        }
    }

    public static String b(InterfaceC1088v descriptor) {
        l.g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        a(descriptor, sb2);
        f name = descriptor.getName();
        l.f(name, "getName(...)");
        sb2.append(f85768a.P(name, true));
        List<n0> listG = descriptor.g();
        l.f(listG, "getValueParameters(...)");
        v.h0(listG, sb2, ", ", "(", ")", C6938k.f85753c, 48);
        sb2.append(": ");
        AbstractC6333z returnType = descriptor.getReturnType();
        l.d(returnType);
        sb2.append(d(returnType));
        return sb2.toString();
    }

    public static String c(U descriptor) {
        l.g(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.N() ? "var " : "val ");
        a(descriptor, sb2);
        f name = descriptor.getName();
        l.f(name, "getName(...)");
        sb2.append(f85768a.P(name, true));
        sb2.append(": ");
        AbstractC6333z type = descriptor.getType();
        l.f(type, "getType(...)");
        sb2.append(d(type));
        return sb2.toString();
    }

    public static String d(AbstractC6333z type) {
        l.g(type, "type");
        return f85768a.Y(type);
    }
}
