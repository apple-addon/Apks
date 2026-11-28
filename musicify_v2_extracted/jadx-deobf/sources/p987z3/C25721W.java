package p987z3;

import com.apple.android.music.playback.C13449BR;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25721W {

    /* JADX INFO: renamed from: d */
    public static final C25721W f88614d = new C25721W(0, 0);

    /* JADX INFO: renamed from: e */
    public static final String f88615e;

    /* JADX INFO: renamed from: f */
    public static final String f88616f;

    /* JADX INFO: renamed from: g */
    public static final String f88617g;

    /* JADX INFO: renamed from: a */
    public final int f88618a;

    /* JADX INFO: renamed from: b */
    public final int f88619b;

    /* JADX INFO: renamed from: c */
    public final float f88620c;

    static {
        int i10 = C0519d0.f1713a;
        f88615e = Integer.toString(0, 36);
        f88616f = Integer.toString(1, 36);
        f88617g = Integer.toString(3, 36);
    }

    public C25721W(int i10, int i11) {
        this(1.0f, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C25721W) {
            C25721W c25721w = (C25721W) obj;
            if (this.f88618a == c25721w.f88618a && this.f88619b == c25721w.f88619b && this.f88620c == c25721w.f88620c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f88620c) + ((((C13449BR.isDividerVisible + this.f88618a) * 31) + this.f88619b) * 31);
    }

    public C25721W(float f10, int i10, int i11) {
        this.f88618a = i10;
        this.f88619b = i11;
        this.f88620c = f10;
    }
}
