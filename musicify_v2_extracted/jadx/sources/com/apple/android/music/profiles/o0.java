package com.apple.android.music.profiles;

import J3.C1340h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<MediaEntity> f47812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W8.c f47813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f47816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f47817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f47818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f47819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f47820k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f47821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f47822n;

    public /* synthetic */ o0(String str, String str2, List list, W8.c cVar, int i10, String str3, Integer num, boolean z10, int i11) {
        this(str, str2, list, cVar, i10, null, (i11 & 64) != 0 ? null : str3, null, (i11 & 256) != 0 ? null : num, false, false, (i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z10, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.l.c(this.f47810a, o0Var.f47810a) && kotlin.jvm.internal.l.c(this.f47811b, o0Var.f47811b) && kotlin.jvm.internal.l.c(this.f47812c, o0Var.f47812c) && this.f47813d == o0Var.f47813d && this.f47814e == o0Var.f47814e && kotlin.jvm.internal.l.c(this.f47815f, o0Var.f47815f) && kotlin.jvm.internal.l.c(this.f47816g, o0Var.f47816g) && kotlin.jvm.internal.l.c(this.f47817h, o0Var.f47817h) && kotlin.jvm.internal.l.c(this.f47818i, o0Var.f47818i) && this.f47819j == o0Var.f47819j && this.f47820k == o0Var.f47820k && this.l == o0Var.l && this.f47821m == o0Var.f47821m && this.f47822n == o0Var.f47822n;
    }

    public final int hashCode() {
        int iHashCode = this.f47810a.hashCode() * 31;
        String str = this.f47811b;
        int iA = I.W.a(this.f47814e, (this.f47813d.hashCode() + F9.i.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f47812c)) * 31, 31);
        String str2 = this.f47815f;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47816g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f47817h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f47818i;
        return Boolean.hashCode(this.f47822n) + F9.j.b(F9.j.b(F9.j.b(F9.j.b((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31, this.f47819j), 31, this.f47820k), 31, this.l), 31, this.f47821m);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileShelfData(viewKey=");
        sb2.append(this.f47810a);
        sb2.append(", title=");
        sb2.append(this.f47811b);
        sb2.append(", entities=");
        sb2.append(this.f47812c);
        sb2.append(", gridStyle=");
        sb2.append(this.f47813d);
        sb2.append(", numOfRows=");
        sb2.append(this.f47814e);
        sb2.append(", roomUrl=");
        sb2.append(this.f47815f);
        sb2.append(", nextPageUrl=");
        sb2.append(this.f47816g);
        sb2.append(", recoId=");
        sb2.append(this.f47817h);
        sb2.append(", nextPageOffset=");
        sb2.append(this.f47818i);
        sb2.append(", includeRelationships=");
        sb2.append(this.f47819j);
        sb2.append(", ignoreInterItemPadding=");
        sb2.append(this.f47820k);
        sb2.append(", isExpandedDisplayStyle=");
        sb2.append(this.l);
        sb2.append(", ignoreStartPadding=");
        sb2.append(this.f47821m);
        sb2.append(", isMixedContent=");
        return C1340h.b(sb2, this.f47822n, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o0(String viewKey, String str, List<? extends MediaEntity> entities, W8.c gridStyle, int i10, String str2, String str3, String str4, Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        kotlin.jvm.internal.l.g(viewKey, "viewKey");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridStyle, "gridStyle");
        this.f47810a = viewKey;
        this.f47811b = str;
        this.f47812c = entities;
        this.f47813d = gridStyle;
        this.f47814e = i10;
        this.f47815f = str2;
        this.f47816g = str3;
        this.f47817h = str4;
        this.f47818i = num;
        this.f47819j = z10;
        this.f47820k = z11;
        this.l = z12;
        this.f47821m = z13;
        this.f47822n = z14;
    }
}
