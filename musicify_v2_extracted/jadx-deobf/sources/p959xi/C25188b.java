package p959xi;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p1001zi.InterfaceC25939h;
import p980yi.AbstractC25459a0;
import p980yi.AbstractC25488p;
import p980yi.C25489p0;
import vi.InterfaceC23818g;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: xi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25188b {
    /* JADX WARN: Type inference failed for: r1v3, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final Field m31309a(InterfaceC23823l<?> interfaceC23823l) {
        C19981l.m26525g(interfaceC23823l, "<this>");
        AbstractC25459a0<?> abstractC25459a0M31624c = C25489p0.m31624c(interfaceC23823l);
        if (abstractC25459a0M31624c != null) {
            return (Field) abstractC25459a0M31624c.f87611l.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Method m31310b(InterfaceC23818g<?> interfaceC23818g) {
        InterfaceC25939h<?> interfaceC25939hMo31585n;
        C19981l.m26525g(interfaceC23818g, "<this>");
        AbstractC25488p abstractC25488pM31622a = C25489p0.m31622a(interfaceC23818g);
        Member memberMo32297a = (abstractC25488pM31622a == null || (interfaceC25939hMo31585n = abstractC25488pM31622a.mo31585n()) == null) ? null : interfaceC25939hMo31585n.mo32297a();
        if (memberMo32297a instanceof Method) {
            return (Method) memberMo32297a;
        }
        return null;
    }
}
