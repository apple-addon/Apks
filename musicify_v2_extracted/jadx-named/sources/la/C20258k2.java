package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p116F7.C1330m;
import p195J3.C2446B;
import p424U5.C6623G;
import p520Z2.C8106c;
import p548a9.C8460q;
import p581cb.C10223b1;

/* JADX INFO: renamed from: la.k2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20258k2 {

    /* JADX INFO: renamed from: a */
    public final MediaEntity f65675a;

    /* JADX INFO: renamed from: b */
    public final MediaEntity f65676b;

    /* JADX INFO: renamed from: c */
    public final C8460q f65677c;

    /* JADX INFO: renamed from: d */
    public final C10223b1 f65678d;

    /* JADX INFO: renamed from: e */
    public final C6623G f65679e;

    /* JADX INFO: renamed from: f */
    public final C1330m f65680f;

    /* JADX INFO: renamed from: g */
    public final C8106c f65681g;

    /* JADX INFO: renamed from: h */
    public final C20168K f65682h;

    /* JADX INFO: renamed from: i */
    public final C20165J f65683i;

    /* JADX INFO: renamed from: j */
    public final String f65684j;

    public C20258k2(MediaEntity mediaEntity, MediaEntity mediaEntity2, C8460q c8460q, C10223b1 c10223b1, C6623G c6623g, C1330m c1330m, C8106c c8106c, C20168K c20168k, C20165J c20165j, String topSongsImpressionParentId) {
        C19981l.m26525g(topSongsImpressionParentId, "topSongsImpressionParentId");
        this.f65675a = mediaEntity;
        this.f65676b = mediaEntity2;
        this.f65677c = c8460q;
        this.f65678d = c10223b1;
        this.f65679e = c6623g;
        this.f65680f = c1330m;
        this.f65681g = c8106c;
        this.f65682h = c20168k;
        this.f65683i = c20165j;
        this.f65684j = topSongsImpressionParentId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20258k2)) {
            return false;
        }
        C20258k2 c20258k2 = (C20258k2) obj;
        return C19981l.m26521c(this.f65675a, c20258k2.f65675a) && C19981l.m26521c(this.f65676b, c20258k2.f65676b) && this.f65677c.equals(c20258k2.f65677c) && this.f65678d.equals(c20258k2.f65678d) && this.f65679e.equals(c20258k2.f65679e) && this.f65680f.equals(c20258k2.f65680f) && this.f65681g.equals(c20258k2.f65681g) && equals(c20258k2.f65682h) && C19981l.m26521c(this.f65683i, c20258k2.f65683i) && C19981l.m26521c(this.f65684j, c20258k2.f65684j);
    }

    public final int hashCode() {
        MediaEntity mediaEntity = this.f65675a;
        int iHashCode = (mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31;
        MediaEntity mediaEntity2 = this.f65676b;
        int iHashCode2 = (hashCode() + ((this.f65681g.hashCode() + ((this.f65680f.hashCode() + ((this.f65679e.hashCode() + ((this.f65678d.hashCode() + ((this.f65677c.hashCode() + ((iHashCode + (mediaEntity2 == null ? 0 : mediaEntity2.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        C20165J c20165j = this.f65683i;
        return this.f65684j.hashCode() + ((iHashCode2 + (c20165j != null ? c20165j.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TabletSpotlightRowCallbacks(spotlightCanvas=");
        sb2.append(this.f65675a);
        sb2.append(", topSongsCanvas=");
        sb2.append(this.f65676b);
        sb2.append(", onSpotlightClicked=");
        sb2.append(this.f65677c);
        sb2.append(", onSpotlightLongClicked=");
        sb2.append(this.f65678d);
        sb2.append(", onSpotlightActionButtonClicked=");
        sb2.append(this.f65679e);
        sb2.append(", onProgressClick=");
        sb2.append(this.f65680f);
        sb2.append(", onTopSongClicked=");
        sb2.append(this.f65681g);
        sb2.append(", onTopSongLongClicked=");
        sb2.append(this.f65682h);
        sb2.append(", onTopSongsHeaderClicked=");
        sb2.append(this.f65683i);
        sb2.append(", topSongsImpressionParentId=");
        return C2446B.m3847a(sb2, this.f65684j, ")");
    }
}
