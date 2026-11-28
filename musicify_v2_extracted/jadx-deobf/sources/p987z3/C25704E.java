package p987z3;

import java.util.Locale;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25704E {

    /* JADX INFO: renamed from: d */
    public static final C25704E f88369d = new C25704E(1.0f);

    /* JADX INFO: renamed from: e */
    public static final String f88370e;

    /* JADX INFO: renamed from: f */
    public static final String f88371f;

    /* JADX INFO: renamed from: a */
    public final float f88372a;

    /* JADX INFO: renamed from: b */
    public final float f88373b;

    /* JADX INFO: renamed from: c */
    public final int f88374c;

    static {
        int i10 = C0519d0.f1713a;
        f88370e = Integer.toString(0, 36);
        f88371f = Integer.toString(1, 36);
    }

    public C25704E(float f10) {
        this(f10, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25704E.class == obj.getClass()) {
            C25704E c25704e = (C25704E) obj;
            if (this.f88372a == c25704e.f88372a && this.f88373b == c25704e.f88373b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f88373b) + ((Float.floatToRawIntBits(this.f88372a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f88372a), Float.valueOf(this.f88373b)};
        int i10 = C0519d0.f1713a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public C25704E(float f10, float f11) {
        C1255m.m2200n(f10 > 0.0f);
        C1255m.m2200n(f11 > 0.0f);
        this.f88372a = f10;
        this.f88373b = f11;
        this.f88374c = Math.round(f10 * 1000.0f);
    }
}
