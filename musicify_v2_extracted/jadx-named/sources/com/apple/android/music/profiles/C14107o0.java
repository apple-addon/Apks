package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2501h;
import p466W8.EnumC7426c;

/* JADX INFO: renamed from: com.apple.android.music.profiles.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14107o0 {

    /* JADX INFO: renamed from: a */
    public final String f49099a;

    /* JADX INFO: renamed from: b */
    public final String f49100b;

    /* JADX INFO: renamed from: c */
    public final List<MediaEntity> f49101c;

    /* JADX INFO: renamed from: d */
    public final EnumC7426c f49102d;

    /* JADX INFO: renamed from: e */
    public final int f49103e;

    /* JADX INFO: renamed from: f */
    public final String f49104f;

    /* JADX INFO: renamed from: g */
    public final String f49105g;

    /* JADX INFO: renamed from: h */
    public final String f49106h;

    /* JADX INFO: renamed from: i */
    public final Integer f49107i;

    /* JADX INFO: renamed from: j */
    public final boolean f49108j;

    /* JADX INFO: renamed from: k */
    public final boolean f49109k;

    /* JADX INFO: renamed from: l */
    public final boolean f49110l;

    /* JADX INFO: renamed from: m */
    public final boolean f49111m;

    /* JADX INFO: renamed from: n */
    public final boolean f49112n;

    public /* synthetic */ C14107o0(String str, String str2, List list, EnumC7426c enumC7426c, int i10, String str3, Integer num, boolean z10, int i11) {
        this(str, str2, list, enumC7426c, i10, null, (i11 & 64) != 0 ? null : str3, null, (i11 & 256) != 0 ? null : num, false, false, (i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z10, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14107o0)) {
            return false;
        }
        C14107o0 c14107o0 = (C14107o0) obj;
        return C19981l.m26521c(this.f49099a, c14107o0.f49099a) && C19981l.m26521c(this.f49100b, c14107o0.f49100b) && C19981l.m26521c(this.f49101c, c14107o0.f49101c) && this.f49102d == c14107o0.f49102d && this.f49103e == c14107o0.f49103e && C19981l.m26521c(this.f49104f, c14107o0.f49104f) && C19981l.m26521c(this.f49105g, c14107o0.f49105g) && C19981l.m26521c(this.f49106h, c14107o0.f49106h) && C19981l.m26521c(this.f49107i, c14107o0.f49107i) && this.f49108j == c14107o0.f49108j && this.f49109k == c14107o0.f49109k && this.f49110l == c14107o0.f49110l && this.f49111m == c14107o0.f49111m && this.f49112n == c14107o0.f49112n;
    }

    public final int hashCode() {
        int iHashCode = this.f49099a.hashCode() * 31;
        String str = this.f49100b;
        int iM3470a = C2084W.m3470a(this.f49103e, (this.f49102d.hashCode() + C1363i.m2293d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f49101c)) * 31, 31);
        String str2 = this.f49104f;
        int iHashCode2 = (iM3470a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f49105g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f49106h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f49107i;
        return Boolean.hashCode(this.f49112n) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31, this.f49108j), 31, this.f49109k), 31, this.f49110l), 31, this.f49111m);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileShelfData(viewKey=");
        sb2.append(this.f49099a);
        sb2.append(", title=");
        sb2.append(this.f49100b);
        sb2.append(", entities=");
        sb2.append(this.f49101c);
        sb2.append(", gridStyle=");
        sb2.append(this.f49102d);
        sb2.append(", numOfRows=");
        sb2.append(this.f49103e);
        sb2.append(", roomUrl=");
        sb2.append(this.f49104f);
        sb2.append(", nextPageUrl=");
        sb2.append(this.f49105g);
        sb2.append(", recoId=");
        sb2.append(this.f49106h);
        sb2.append(", nextPageOffset=");
        sb2.append(this.f49107i);
        sb2.append(", includeRelationships=");
        sb2.append(this.f49108j);
        sb2.append(", ignoreInterItemPadding=");
        sb2.append(this.f49109k);
        sb2.append(", isExpandedDisplayStyle=");
        sb2.append(this.f49110l);
        sb2.append(", ignoreStartPadding=");
        sb2.append(this.f49111m);
        sb2.append(", isMixedContent=");
        return C2501h.m3991b(sb2, this.f49112n, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14107o0(String viewKey, String str, List<? extends MediaEntity> entities, EnumC7426c gridStyle, int i10, String str2, String str3, String str4, Integer num, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        C19981l.m26525g(viewKey, "viewKey");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridStyle, "gridStyle");
        this.f49099a = viewKey;
        this.f49100b = str;
        this.f49101c = entities;
        this.f49102d = gridStyle;
        this.f49103e = i10;
        this.f49104f = str2;
        this.f49105g = str3;
        this.f49106h = str4;
        this.f49107i = num;
        this.f49108j = z10;
        this.f49109k = z11;
        this.f49110l = z12;
        this.f49111m = z13;
        this.f49112n = z14;
    }
}
