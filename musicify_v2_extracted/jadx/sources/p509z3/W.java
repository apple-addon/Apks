package p509z3;

import C3.d0;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final W f86688d = new W(0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f86691g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f86694c;

    static {
        int i10 = d0.f1720a;
        f86689e = Integer.toString(0, 36);
        f86690f = Integer.toString(1, 36);
        f86691g = Integer.toString(3, 36);
    }

    public W(int i10, int i11) {
        this(1.0f, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof W) {
            W w = (W) obj;
            if (this.f86692a == w.f86692a && this.f86693b == w.f86693b && this.f86694c == w.f86694c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f86694c) + ((((BR.isDividerVisible + this.f86692a) * 31) + this.f86693b) * 31);
    }

    public W(float f10, int i10, int i11) {
        this.f86692a = i10;
        this.f86693b = i11;
        this.f86694c = f10;
    }
}
