package p291Ni;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import p106Ei.AbstractC1160p;
import p106Ei.C1162q;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1158o;
import p189Ii.C2426a;
import p189Ii.C2427b;
import p189Ii.C2428c;
import p659gj.C18789h;

/* JADX INFO: renamed from: Ni.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4032s {

    /* JADX INFO: renamed from: a */
    public static final a f13707a;

    /* JADX INFO: renamed from: b */
    public static final b f13708b;

    /* JADX INFO: renamed from: c */
    public static final c f13709c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f13710d;

    /* JADX INFO: renamed from: Ni.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(C1162q.b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return C4032s.m6115c(interfaceC1158o, interfaceC1150k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ni.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(C1162q.b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return C4032s.m6114b(bVar, interfaceC1158o, interfaceC1150k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ni.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(C1162q.b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return C4032s.m6114b(bVar, interfaceC1158o, interfaceC1150k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    static {
        a aVar = new a(C2426a.f7915d);
        f13707a = aVar;
        b bVar = new b(C2428c.f7917d);
        f13708b = bVar;
        c cVar = new c(C2427b.f7916d);
        f13709c = cVar;
        HashMap map = new HashMap();
        f13710d = map;
        map.put(aVar.f3449a, aVar);
        map.put(bVar.f3449a, bVar);
        map.put(cVar.f3449a, cVar);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6113a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = Constants.MessagePayloadKeys.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6114b(C1162q.b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m6113a(1);
            throw null;
        }
        int i10 = C18789h.f60434a;
        if (m6115c(interfaceC1158o instanceof InterfaceC1132b ? C18789h.m24944t((InterfaceC1132b) interfaceC1158o) : interfaceC1158o, interfaceC1150k)) {
            return true;
        }
        return C1162q.f3462c.mo1923c(bVar, interfaceC1158o, interfaceC1150k);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6115c(InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
        if (interfaceC1158o == null) {
            m6113a(2);
            throw null;
        }
        if (interfaceC1150k == null) {
            m6113a(3);
            throw null;
        }
        InterfaceC1113I interfaceC1113I = (InterfaceC1113I) C18789h.m24933i(interfaceC1158o, InterfaceC1113I.class, false);
        InterfaceC1113I interfaceC1113I2 = (InterfaceC1113I) C18789h.m24933i(interfaceC1150k, InterfaceC1113I.class, false);
        return (interfaceC1113I2 == null || interfaceC1113I == null || !interfaceC1113I.mo1823c().equals(interfaceC1113I2.mo1823c())) ? false : true;
    }
}
