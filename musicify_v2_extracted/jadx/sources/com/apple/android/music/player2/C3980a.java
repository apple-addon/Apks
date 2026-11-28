package com.apple.android.music.player2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: renamed from: com.apple.android.music.player2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f47367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Typeface f47368k;
    public final float l;

    public C3980a() {
        this(0.0f, 4095);
    }

    public final boolean a() {
        return (this.f47359b || this.f47361d || this.f47363f || this.f47365h || this.f47367j || this.f47368k != null || this.l != 1.0f) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3980a)) {
            return false;
        }
        C3980a c3980a = (C3980a) obj;
        return this.f47358a == c3980a.f47358a && this.f47359b == c3980a.f47359b && this.f47360c == c3980a.f47360c && this.f47361d == c3980a.f47361d && this.f47362e == c3980a.f47362e && this.f47363f == c3980a.f47363f && this.f47364g == c3980a.f47364g && this.f47365h == c3980a.f47365h && this.f47366i == c3980a.f47366i && this.f47367j == c3980a.f47367j && kotlin.jvm.internal.l.c(this.f47368k, c3980a.f47368k) && Float.compare(this.l, c3980a.l) == 0;
    }

    public final int hashCode() {
        int iB = F9.j.b(I.W.a(this.f47366i, F9.j.b(I.W.a(this.f47364g, F9.j.b(I.W.a(this.f47362e, F9.j.b(I.W.a(this.f47360c, F9.j.b(Integer.hashCode(this.f47358a) * 31, 31, this.f47359b), 31), 31, this.f47361d), 31), 31, this.f47363f), 31), 31, this.f47365h), 31), 31, this.f47367j);
        Typeface typeface = this.f47368k;
        return Float.hashCode(this.l) + ((iB + (typeface == null ? 0 : typeface.hashCode())) * 31);
    }

    public final String toString() {
        return "CaptionStyleInfo(foregroundColor=" + this.f47358a + ", hasForegroundColor=" + this.f47359b + ", backgroundColor=" + this.f47360c + ", hasBackgroundColor=" + this.f47361d + ", edgeType=" + this.f47362e + ", hasEdgeType=" + this.f47363f + ", edgeColor=" + this.f47364g + ", hasEdgeColor=" + this.f47365h + ", windowColor=" + this.f47366i + ", hasWindowColor=" + this.f47367j + ", typeface=" + this.f47368k + ", fontScale=" + this.l + ")";
    }

    public /* synthetic */ C3980a(float f10, int i10) {
        this(0, false, 0, false, 0, false, 0, false, 0, false, null, (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? 1.0f : f10);
    }

    public C3980a(int i10, boolean z10, int i11, boolean z11, int i12, boolean z12, int i13, boolean z13, int i14, boolean z14, Typeface typeface, float f10) {
        this.f47358a = i10;
        this.f47359b = z10;
        this.f47360c = i11;
        this.f47361d = z11;
        this.f47362e = i12;
        this.f47363f = z12;
        this.f47364g = i13;
        this.f47365h = z13;
        this.f47366i = i14;
        this.f47367j = z14;
        this.f47368k = typeface;
        this.l = f10;
    }

    public C3980a(CaptioningManager.CaptionStyle captionStyle, float f10) {
        this(captionStyle.foregroundColor, captionStyle.hasForegroundColor(), captionStyle.backgroundColor, captionStyle.hasBackgroundColor(), captionStyle.edgeType, captionStyle.hasEdgeType(), captionStyle.edgeColor, captionStyle.hasEdgeColor(), captionStyle.windowColor, captionStyle.hasWindowColor(), captionStyle.getTypeface(), f10);
    }
}
