package p476Wi;

import com.apple.android.music.library3.librarypin.C13018p;
import dj.C18167f;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p085Dj.C0906c;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p659gj.C18789h;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;

/* JADX INFO: renamed from: Wi.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7511y {
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX INFO: renamed from: a */
    public static String m9961a(InterfaceC1168v interfaceC1168v, int i10) {
        String strM24185e;
        boolean z10 = (i10 & 1) != 0;
        boolean z11 = (i10 & 2) != 0;
        C19981l.m26525g(interfaceC1168v, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC1168v instanceof InterfaceC1148j) {
                strM24185e = "<init>";
            } else {
                strM24185e = interfaceC1168v.getName().m24185e();
                C19981l.m26524f(strM24185e, "asString(...)");
            }
            sb2.append(strM24185e);
        }
        sb2.append("(");
        InterfaceC1127X interfaceC1127XMo1853O = interfaceC1168v.mo1853O();
        C0906c c0906c = C0906c.f2980a;
        if (interfaceC1127XMo1853O != null) {
            AbstractC23607z type = interfaceC1127XMo1853O.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append((AbstractC7503q) C0354c.m569m(type, C7486D.f25407k, c0906c));
        }
        Iterator<InterfaceC1157n0> it = interfaceC1168v.mo1855g().iterator();
        while (it.hasNext()) {
            AbstractC23607z type2 = it.next().getType();
            C19981l.m26524f(type2, "getType(...)");
            sb2.append((AbstractC7503q) C0354c.m569m(type2, C7486D.f25407k, c0906c));
        }
        sb2.append(")");
        if (z10) {
            if (interfaceC1168v instanceof InterfaceC1148j) {
                sb2.append("V");
            } else {
                AbstractC23607z returnType = interfaceC1168v.getReturnType();
                C19981l.m26522d(returnType);
                C18167f c18167f = AbstractC0422m.f1448e;
                if (AbstractC0422m.m758E(returnType, C0428s.a.f1514d)) {
                    AbstractC23607z returnType2 = interfaceC1168v.getReturnType();
                    C19981l.m26522d(returnType2);
                    if (!C23590m0.m29947e(returnType2) && !(interfaceC1168v instanceof InterfaceC1125V)) {
                        sb2.append("V");
                    }
                }
                AbstractC23607z returnType3 = interfaceC1168v.getReturnType();
                C19981l.m26522d(returnType3);
                sb2.append((AbstractC7503q) C0354c.m569m(returnType3, C7486D.f25407k, c0906c));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final String m9962b(InterfaceC1130a interfaceC1130a) {
        C19981l.m26525g(interfaceC1130a, "<this>");
        if (!C18789h.m24939o(interfaceC1130a)) {
            InterfaceC1150k interfaceC1150kMo1223d = interfaceC1130a.mo1223d();
            InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
            if (interfaceC1138e != null && !interfaceC1138e.getName().f58415b) {
                InterfaceC1130a interfaceC1130aMo1846a = interfaceC1130a.mo1846a();
                InterfaceC1131a0 interfaceC1131a0 = interfaceC1130aMo1846a instanceof InterfaceC1131a0 ? (InterfaceC1131a0) interfaceC1130aMo1846a : null;
                if (interfaceC1131a0 != null) {
                    return C13018p.m16753p(interfaceC1138e, m9961a(interfaceC1131a0, 3));
                }
            }
        }
        return null;
    }
}
