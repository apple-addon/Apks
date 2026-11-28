package p651g3;

import android.content.res.Resources;
import java.util.Iterator;
import java.util.List;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18660t {
    /* JADX INFO: renamed from: a */
    public static final float m24786a(List list, Resources resources) {
        float dimension = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dimension += resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density;
        }
        return dimension;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7616s m24787b(InterfaceC7616s interfaceC7616s, float f10) {
        C18659s c18659sM24790e = m24790e(f10);
        return interfaceC7616s.mo10110d(new C18661u(c18659sM24790e, c18659sM24790e, c18659sM24790e, c18659sM24790e, 9));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7616s m24788c(InterfaceC7616s interfaceC7616s, float f10, float f11, float f12, float f13) {
        return interfaceC7616s.mo10110d(new C18661u(m24790e(f10), m24790e(f11), m24790e(f12), m24790e(f13), 9));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC7616s m24789d(InterfaceC7616s interfaceC7616s, float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return m24788c(interfaceC7616s, f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: e */
    public static final C18659s m24790e(float f10) {
        return new C18659s(f10, 2);
    }
}
