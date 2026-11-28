package Ni;

import Ei.AbstractC1083p;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1082o;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f13534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f13535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f13536d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(C1084q.b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return s.c(interfaceC1082o, interfaceC1078k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(C1084q.b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return s.b(bVar, interfaceC1082o, interfaceC1078k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(C1084q.b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return s.b(bVar, interfaceC1082o, interfaceC1078k);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    static {
        a aVar = new a(Ii.a.f7826d);
        f13533a = aVar;
        b bVar = new b(Ii.c.f7828d);
        f13534b = bVar;
        c cVar = new c(Ii.b.f7827d);
        f13535c = cVar;
        HashMap map = new HashMap();
        f13536d = map;
        map.put(aVar.f3441a, aVar);
        map.put(bVar.f3441a, bVar);
        map.put(cVar.f3441a, cVar);
    }

    public static /* synthetic */ void a(int i10) {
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

    public static boolean b(C1084q.b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(1);
            throw null;
        }
        int i10 = p151gj.h.f58874a;
        if (c(interfaceC1082o instanceof InterfaceC1069b ? p151gj.h.t((InterfaceC1069b) interfaceC1082o) : interfaceC1082o, interfaceC1078k)) {
            return true;
        }
        return C1084q.f3454c.c(bVar, interfaceC1082o, interfaceC1078k);
    }

    public static boolean c(InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
        if (interfaceC1082o == null) {
            a(2);
            throw null;
        }
        if (interfaceC1078k == null) {
            a(3);
            throw null;
        }
        Ei.I i10 = (Ei.I) p151gj.h.i(interfaceC1082o, Ei.I.class, false);
        Ei.I i11 = (Ei.I) p151gj.h.i(interfaceC1078k, Ei.I.class, false);
        return (i11 == null || i10 == null || !i10.c().equals(i11.c())) ? false : true;
    }
}
