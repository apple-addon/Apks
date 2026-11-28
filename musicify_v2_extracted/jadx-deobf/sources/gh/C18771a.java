package gh;

import com.apple.android.music.playback.C13449BR;
import p195J3.C2533x;

/* JADX INFO: renamed from: gh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18771a {

    /* JADX INFO: renamed from: g */
    public static final C18771a f60413g;

    /* JADX INFO: renamed from: a */
    public final int[] f60414a;

    /* JADX INFO: renamed from: b */
    public final int[] f60415b;

    /* JADX INFO: renamed from: c */
    public final C18772b f60416c;

    /* JADX INFO: renamed from: d */
    public final int f60417d;

    /* JADX INFO: renamed from: e */
    public final int f60418e;

    /* JADX INFO: renamed from: f */
    public final int f60419f;

    static {
        new C18771a(4201, 4096, 1);
        new C18771a(1033, 1024, 1);
        new C18771a(67, 64, 1);
        new C18771a(19, 16, 1);
        f60413g = new C18771a(C13449BR.maskShapeAppearanceOverlayResource, 256, 0);
        new C18771a(C13449BR.networkBadgeUrl, 256, 1);
    }

    public C18771a(int i10, int i11, int i12) {
        this.f60418e = i10;
        this.f60417d = i11;
        this.f60419f = i12;
        this.f60414a = new int[i11];
        this.f60415b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f60414a[i14] = i13;
            i13 *= 2;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f60415b[this.f60414a[i15]] = i15;
        }
        this.f60416c = new C18772b(this, new int[]{0});
    }

    /* JADX INFO: renamed from: a */
    public final int m24899a(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f60415b;
        return this.f60414a[(iArr[i10] + iArr[i11]) % (this.f60417d - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f60418e));
        sb2.append(',');
        return C2533x.m4043d(sb2, this.f60417d, ')');
    }
}
