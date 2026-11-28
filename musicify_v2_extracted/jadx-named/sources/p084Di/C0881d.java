package p084Di;

import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1138e;
import p659gj.C18789h;
import p738kj.C19955d;

/* JADX INFO: renamed from: Di.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0881d {
    /* JADX INFO: renamed from: a */
    public static InterfaceC1138e m1542a(InterfaceC1138e interfaceC1138e) {
        C18165d c18165dM24931g = C18789h.m24931g(interfaceC1138e);
        String str = C0880c.f2903a;
        C18164c c18164c = C0880c.f2913k.get(c18165dM24931g);
        if (c18164c != null) {
            return C19955d.m26451e(interfaceC1138e).m778j(c18164c);
        }
        throw new IllegalArgumentException("Given class " + interfaceC1138e + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1138e m1543b(C18164c c18164c, AbstractC0422m builtIns) {
        C19981l.m26525g(builtIns, "builtIns");
        String str = C0880c.f2903a;
        C18163b c18163b = C0880c.f2910h.get(c18164c.f58406a);
        if (c18163b != null) {
            return builtIns.m778j(c18163b.m24160a());
        }
        return null;
    }
}
