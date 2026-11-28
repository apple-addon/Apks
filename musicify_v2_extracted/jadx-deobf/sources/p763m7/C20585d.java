package p763m7;

import ai.C8535l;
import ai.C8543t;
import android.content.res.ColorStateList;
import com.apple.android.music.utils.C15493F;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p170I.C2084W;
import p368Rb.C5065k;
import p368Rb.C5066l;

/* JADX INFO: renamed from: m7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20585d {

    /* JADX INFO: renamed from: l */
    public static final int[][] f66773l = {new int[]{-16842910}, new int[0]};

    /* JADX INFO: renamed from: m */
    public static final C8543t f66774m = C8535l.m11031b(new C5065k(7));

    /* JADX INFO: renamed from: n */
    public static final C8543t f66775n = C8535l.m11031b(new C5066l(6));

    /* JADX INFO: renamed from: a */
    public final int f66776a;

    /* JADX INFO: renamed from: b */
    public final int f66777b;

    /* JADX INFO: renamed from: c */
    public final int f66778c;

    /* JADX INFO: renamed from: d */
    public final int f66779d;

    /* JADX INFO: renamed from: e */
    public final int f66780e;

    /* JADX INFO: renamed from: f */
    public final int f66781f;

    /* JADX INFO: renamed from: g */
    public final int f66782g;

    /* JADX INFO: renamed from: h */
    public final int f66783h;

    /* JADX INFO: renamed from: i */
    public final int f66784i;

    /* JADX INFO: renamed from: j */
    public final int f66785j;

    /* JADX INFO: renamed from: k */
    public final int f66786k;

    /* JADX INFO: renamed from: m7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f66787a;

        /* JADX INFO: renamed from: b */
        public final int f66788b;

        /* JADX INFO: renamed from: c */
        public final int f66789c;

        /* JADX INFO: renamed from: d */
        public final int f66790d;

        /* JADX INFO: renamed from: e */
        public final int f66791e;

        /* JADX INFO: renamed from: f */
        public final ColorStateList f66792f;

        /* JADX INFO: renamed from: g */
        public final ColorStateList f66793g;

        /* JADX INFO: renamed from: h */
        public final ColorStateList f66794h;

        /* JADX INFO: renamed from: i */
        public final ColorStateList f66795i;

        /* JADX INFO: renamed from: j */
        public final int f66796j;

        public a(int i10, C20585d c20585d, boolean z10, boolean z11) {
            int iM19321a = c20585d.f66776a;
            iM19321a = z11 ? C15493F.m19321a(i10, iM19321a, z10) : iM19321a;
            this.f66787a = iM19321a;
            int iM19321a2 = C15493F.m19321a(i10, c20585d.f66777b, z10);
            this.f66788b = iM19321a2;
            this.f66789c = C15493F.m19321a(i10, c20585d.f66780e, z10);
            int iM19321a3 = C15493F.m19321a(i10, c20585d.f66779d, z10);
            this.f66790d = iM19321a3;
            this.f66791e = C15493F.m19321a(i10, c20585d.f66782g, z10);
            int[][] iArr = C20585d.f66773l;
            int iM19325e = C15493F.m19325e(0.3f, iM19321a);
            int[][] iArr2 = C20585d.f66773l;
            this.f66792f = new ColorStateList(iArr2, new int[]{iM19325e, iM19321a});
            this.f66793g = new ColorStateList(iArr2, new int[]{C15493F.m19325e(0.3f, iM19321a2), iM19321a2});
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM19321a2);
            C19981l.m26524f(colorStateListValueOf, "valueOf(...)");
            this.f66794h = colorStateListValueOf;
            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(iM19321a3);
            C19981l.m26524f(colorStateListValueOf2, "valueOf(...)");
            this.f66795i = colorStateListValueOf2;
            this.f66796j = C15493F.m19321a(i10, c20585d.f66786k, z10);
        }
    }

    /* JADX INFO: renamed from: m7.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C20585d m27131a(boolean z10) {
            return z10 ? (C20585d) C20585d.f66774m.getValue() : (C20585d) C20585d.f66775n.getValue();
        }
    }

    public C20585d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        this.f66776a = i10;
        this.f66777b = i11;
        this.f66778c = i12;
        this.f66779d = i13;
        this.f66780e = i14;
        this.f66781f = i15;
        this.f66782g = i16;
        this.f66783h = i17;
        this.f66784i = i18;
        this.f66785j = i19;
        this.f66786k = i20;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20585d)) {
            return false;
        }
        C20585d c20585d = (C20585d) obj;
        return this.f66776a == c20585d.f66776a && this.f66777b == c20585d.f66777b && this.f66778c == c20585d.f66778c && this.f66779d == c20585d.f66779d && this.f66780e == c20585d.f66780e && this.f66781f == c20585d.f66781f && this.f66782g == c20585d.f66782g && this.f66783h == c20585d.f66783h && this.f66784i == c20585d.f66784i && this.f66785j == c20585d.f66785j && this.f66786k == c20585d.f66786k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f66786k) + C2084W.m3470a(this.f66785j, C2084W.m3470a(this.f66784i, C2084W.m3470a(this.f66783h, C2084W.m3470a(this.f66782g, C2084W.m3470a(this.f66781f, C2084W.m3470a(this.f66780e, C2084W.m3470a(this.f66779d, C2084W.m3470a(this.f66778c, C2084W.m3470a(this.f66777b, Integer.hashCode(this.f66776a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArtworkContentColors(labelColor=");
        sb2.append(this.f66776a);
        sb2.append(", secondaryLabelColor=");
        sb2.append(this.f66777b);
        sb2.append(", secondaryVibrantLabel=");
        sb2.append(this.f66778c);
        sb2.append(", tertiaryFill=");
        sb2.append(this.f66779d);
        sb2.append(", tertiaryLabel=");
        sb2.append(this.f66780e);
        sb2.append(", tertiaryVibrantLabel=");
        sb2.append(this.f66781f);
        sb2.append(", quaternaryFill=");
        sb2.append(this.f66782g);
        sb2.append(", quaternaryVibrantLabel=");
        sb2.append(this.f66783h);
        sb2.append(", keyColor=");
        sb2.append(this.f66784i);
        sb2.append(", separatorColor=");
        sb2.append(this.f66785j);
        sb2.append(", systemVibrantDivider=");
        return C1592m.m2677b(this.f66786k, ")", sb2);
    }
}
