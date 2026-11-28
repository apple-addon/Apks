package com.apple.android.music.player2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;

/* JADX INFO: renamed from: com.apple.android.music.player2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13953a {

    /* JADX INFO: renamed from: a */
    public final int f48642a;

    /* JADX INFO: renamed from: b */
    public final boolean f48643b;

    /* JADX INFO: renamed from: c */
    public final int f48644c;

    /* JADX INFO: renamed from: d */
    public final boolean f48645d;

    /* JADX INFO: renamed from: e */
    public final int f48646e;

    /* JADX INFO: renamed from: f */
    public final boolean f48647f;

    /* JADX INFO: renamed from: g */
    public final int f48648g;

    /* JADX INFO: renamed from: h */
    public final boolean f48649h;

    /* JADX INFO: renamed from: i */
    public final int f48650i;

    /* JADX INFO: renamed from: j */
    public final boolean f48651j;

    /* JADX INFO: renamed from: k */
    public final Typeface f48652k;

    /* JADX INFO: renamed from: l */
    public final float f48653l;

    public C13953a() {
        this(0.0f, 4095);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m17548a() {
        return (this.f48643b || this.f48645d || this.f48647f || this.f48649h || this.f48651j || this.f48652k != null || this.f48653l != 1.0f) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13953a)) {
            return false;
        }
        C13953a c13953a = (C13953a) obj;
        return this.f48642a == c13953a.f48642a && this.f48643b == c13953a.f48643b && this.f48644c == c13953a.f48644c && this.f48645d == c13953a.f48645d && this.f48646e == c13953a.f48646e && this.f48647f == c13953a.f48647f && this.f48648g == c13953a.f48648g && this.f48649h == c13953a.f48649h && this.f48650i == c13953a.f48650i && this.f48651j == c13953a.f48651j && C19981l.m26521c(this.f48652k, c13953a.f48652k) && Float.compare(this.f48653l, c13953a.f48653l) == 0;
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(C2084W.m3470a(this.f48650i, C1364j.m2296b(C2084W.m3470a(this.f48648g, C1364j.m2296b(C2084W.m3470a(this.f48646e, C1364j.m2296b(C2084W.m3470a(this.f48644c, C1364j.m2296b(Integer.hashCode(this.f48642a) * 31, 31, this.f48643b), 31), 31, this.f48645d), 31), 31, this.f48647f), 31), 31, this.f48649h), 31), 31, this.f48651j);
        Typeface typeface = this.f48652k;
        return Float.hashCode(this.f48653l) + ((iM2296b + (typeface == null ? 0 : typeface.hashCode())) * 31);
    }

    public final String toString() {
        return "CaptionStyleInfo(foregroundColor=" + this.f48642a + ", hasForegroundColor=" + this.f48643b + ", backgroundColor=" + this.f48644c + ", hasBackgroundColor=" + this.f48645d + ", edgeType=" + this.f48646e + ", hasEdgeType=" + this.f48647f + ", edgeColor=" + this.f48648g + ", hasEdgeColor=" + this.f48649h + ", windowColor=" + this.f48650i + ", hasWindowColor=" + this.f48651j + ", typeface=" + this.f48652k + ", fontScale=" + this.f48653l + ")";
    }

    public /* synthetic */ C13953a(float f10, int i10) {
        this(0, false, 0, false, 0, false, 0, false, 0, false, null, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? 1.0f : f10);
    }

    public C13953a(int i10, boolean z10, int i11, boolean z11, int i12, boolean z12, int i13, boolean z13, int i14, boolean z14, Typeface typeface, float f10) {
        this.f48642a = i10;
        this.f48643b = z10;
        this.f48644c = i11;
        this.f48645d = z11;
        this.f48646e = i12;
        this.f48647f = z12;
        this.f48648g = i13;
        this.f48649h = z13;
        this.f48650i = i14;
        this.f48651j = z14;
        this.f48652k = typeface;
        this.f48653l = f10;
    }

    public C13953a(CaptioningManager.CaptionStyle captionStyle, float f10) {
        this(captionStyle.foregroundColor, captionStyle.hasForegroundColor(), captionStyle.backgroundColor, captionStyle.hasBackgroundColor(), captionStyle.edgeType, captionStyle.hasEdgeType(), captionStyle.edgeColor, captionStyle.hasEdgeColor(), captionStyle.windowColor, captionStyle.hasWindowColor(), captionStyle.getTypeface(), f10);
    }
}
