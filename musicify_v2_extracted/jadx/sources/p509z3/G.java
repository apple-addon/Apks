package p509z3;

import C3.d0;
import F3.m;
import F9.c;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f86478a;

    static {
        int i10 = d0.f1720a;
        f86478a = Integer.toString(0, 36);
    }

    public static G a(Bundle bundle) {
        String str = f86478a;
        int i10 = bundle.getInt(str, -1);
        if (i10 == 0) {
            String str2 = C7056t.f86975d;
            m.n(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(C7056t.f86975d, false) ? new C7056t(bundle.getBoolean(C7056t.f86976e, false)) : new C7056t();
        }
        if (i10 == 1) {
            String str3 = C.f86440c;
            m.n(bundle.getInt(str, -1) == 1);
            float f10 = bundle.getFloat(C.f86440c, -1.0f);
            return f10 == -1.0f ? new C() : new C(f10);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException(c.a(i10, "Unknown RatingType: "));
            }
            String str4 = J.f86489d;
            m.n(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(J.f86489d, false) ? new J(bundle.getBoolean(J.f86490e, false)) : new J();
        }
        String str5 = H.f86479d;
        m.n(bundle.getInt(str, -1) == 2);
        int i11 = bundle.getInt(H.f86479d, 5);
        float f11 = bundle.getFloat(H.f86480e, -1.0f);
        return f11 == -1.0f ? new H(i11) : new H(i11, f11);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
