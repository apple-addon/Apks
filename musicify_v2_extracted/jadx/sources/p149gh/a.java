package p149gh;

import J3.C1366x;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f58853g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f58854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f58855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f58856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58859f;

    static {
        new a(4201, 4096, 1);
        new a(1033, 1024, 1);
        new a(67, 64, 1);
        new a(19, 16, 1);
        f58853g = new a(BR.maskShapeAppearanceOverlayResource, 256, 0);
        new a(BR.networkBadgeUrl, 256, 1);
    }

    public a(int i10, int i11, int i12) {
        this.f58858e = i10;
        this.f58857d = i11;
        this.f58859f = i12;
        this.f58854a = new int[i11];
        this.f58855b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f58854a[i14] = i13;
            i13 *= 2;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f58855b[this.f58854a[i15]] = i15;
        }
        this.f58856c = new b(this, new int[]{0});
    }

    public final int a(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f58855b;
        return this.f58854a[(iArr[i10] + iArr[i11]) % (this.f58857d - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f58858e));
        sb2.append(',');
        return C1366x.d(sb2, this.f58857d, ')');
    }
}
