package p509z3;

import C3.d0;
import F3.m;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f86451d = new E(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86453f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f86454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f86455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86456c;

    static {
        int i10 = d0.f1720a;
        f86452e = Integer.toString(0, 36);
        f86453f = Integer.toString(1, 36);
    }

    public E(float f10) {
        this(f10, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E.class == obj.getClass()) {
            E e10 = (E) obj;
            if (this.f86454a == e10.f86454a && this.f86455b == e10.f86455b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f86455b) + ((Float.floatToRawIntBits(this.f86454a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f86454a), Float.valueOf(this.f86455b)};
        int i10 = d0.f1720a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public E(float f10, float f11) {
        m.n(f10 > 0.0f);
        m.n(f11 > 0.0f);
        this.f86454a = f10;
        this.f86455b = f11;
        this.f86456c = Math.round(f10 * 1000.0f);
    }
}
