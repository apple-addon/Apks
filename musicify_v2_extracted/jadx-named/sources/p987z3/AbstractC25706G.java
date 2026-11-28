package p987z3;

import android.os.Bundle;
import p047C3.C0519d0;
import p112F3.C1255m;
import p118F9.C1357c;

/* JADX INFO: renamed from: z3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25706G {

    /* JADX INFO: renamed from: a */
    public static final String f88397a;

    static {
        int i10 = C0519d0.f1713a;
        f88397a = Integer.toString(0, 36);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC25706G m32086a(Bundle bundle) {
        String str = f88397a;
        int i10 = bundle.getInt(str, -1);
        if (i10 == 0) {
            String str2 = C25741t.f88910d;
            C1255m.m2200n(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(C25741t.f88910d, false) ? new C25741t(bundle.getBoolean(C25741t.f88911e, false)) : new C25741t();
        }
        if (i10 == 1) {
            String str3 = C25702C.f88358c;
            C1255m.m2200n(bundle.getInt(str, -1) == 1);
            float f10 = bundle.getFloat(C25702C.f88358c, -1.0f);
            return f10 == -1.0f ? new C25702C() : new C25702C(f10);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Unknown RatingType: "));
            }
            String str4 = C25709J.f88408d;
            C1255m.m2200n(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(C25709J.f88408d, false) ? new C25709J(bundle.getBoolean(C25709J.f88409e, false)) : new C25709J();
        }
        String str5 = C25707H.f88398d;
        C1255m.m2200n(bundle.getInt(str, -1) == 2);
        int i11 = bundle.getInt(C25707H.f88398d, 5);
        float f11 = bundle.getFloat(C25707H.f88399e, -1.0f);
        return f11 == -1.0f ? new C25707H(i11) : new C25707H(i11, f11);
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo32074b();

    /* JADX INFO: renamed from: c */
    public abstract Bundle mo32075c();
}
