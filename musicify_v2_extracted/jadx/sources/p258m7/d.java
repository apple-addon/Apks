package p258m7;

import G8.m;
import I.W;
import Rb.k;
import android.content.res.ColorStateList;
import com.apple.android.music.utils.F;
import p020ai.l;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final int[][] l = {new int[]{-16842910}, new int[0]};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t f65122m = l.b(new k(7));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f65123n = l.b(new Rb.l(6));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f65128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f65129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f65130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f65131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f65132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f65133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f65134k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f65138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f65139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ColorStateList f65140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ColorStateList f65141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ColorStateList f65142h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ColorStateList f65143i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f65144j;

        public a(int i10, d dVar, boolean z10, boolean z11) {
            int iA = dVar.f65124a;
            iA = z11 ? F.a(i10, iA, z10) : iA;
            this.f65135a = iA;
            int iA2 = F.a(i10, dVar.f65125b, z10);
            this.f65136b = iA2;
            this.f65137c = F.a(i10, dVar.f65128e, z10);
            int iA3 = F.a(i10, dVar.f65127d, z10);
            this.f65138d = iA3;
            this.f65139e = F.a(i10, dVar.f65130g, z10);
            int[][] iArr = d.l;
            int iE = F.e(0.3f, iA);
            int[][] iArr2 = d.l;
            this.f65140f = new ColorStateList(iArr2, new int[]{iE, iA});
            this.f65141g = new ColorStateList(iArr2, new int[]{F.e(0.3f, iA2), iA2});
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA2);
            kotlin.jvm.internal.l.f(colorStateListValueOf, "valueOf(...)");
            this.f65142h = colorStateListValueOf;
            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(iA3);
            kotlin.jvm.internal.l.f(colorStateListValueOf2, "valueOf(...)");
            this.f65143i = colorStateListValueOf2;
            this.f65144j = F.a(i10, dVar.f65134k, z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static d a(boolean z10) {
            return z10 ? (d) d.f65122m.getValue() : (d) d.f65123n.getValue();
        }
    }

    public d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        this.f65124a = i10;
        this.f65125b = i11;
        this.f65126c = i12;
        this.f65127d = i13;
        this.f65128e = i14;
        this.f65129f = i15;
        this.f65130g = i16;
        this.f65131h = i17;
        this.f65132i = i18;
        this.f65133j = i19;
        this.f65134k = i20;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f65124a == dVar.f65124a && this.f65125b == dVar.f65125b && this.f65126c == dVar.f65126c && this.f65127d == dVar.f65127d && this.f65128e == dVar.f65128e && this.f65129f == dVar.f65129f && this.f65130g == dVar.f65130g && this.f65131h == dVar.f65131h && this.f65132i == dVar.f65132i && this.f65133j == dVar.f65133j && this.f65134k == dVar.f65134k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65134k) + W.a(this.f65133j, W.a(this.f65132i, W.a(this.f65131h, W.a(this.f65130g, W.a(this.f65129f, W.a(this.f65128e, W.a(this.f65127d, W.a(this.f65126c, W.a(this.f65125b, Integer.hashCode(this.f65124a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArtworkContentColors(labelColor=");
        sb2.append(this.f65124a);
        sb2.append(", secondaryLabelColor=");
        sb2.append(this.f65125b);
        sb2.append(", secondaryVibrantLabel=");
        sb2.append(this.f65126c);
        sb2.append(", tertiaryFill=");
        sb2.append(this.f65127d);
        sb2.append(", tertiaryLabel=");
        sb2.append(this.f65128e);
        sb2.append(", tertiaryVibrantLabel=");
        sb2.append(this.f65129f);
        sb2.append(", quaternaryFill=");
        sb2.append(this.f65130g);
        sb2.append(", quaternaryVibrantLabel=");
        sb2.append(this.f65131h);
        sb2.append(", keyColor=");
        sb2.append(this.f65132i);
        sb2.append(", separatorColor=");
        sb2.append(this.f65133j);
        sb2.append(", systemVibrantDivider=");
        return m.b(this.f65134k, ")", sb2);
    }
}
