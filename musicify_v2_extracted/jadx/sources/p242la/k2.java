package p242la;

import F7.m;
import J3.B;
import U5.G;
import Z2.C2746c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;
import p011a9.q;
import p057cb.b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaEntity f64038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaEntity f64039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f64040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b1 f64041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f64042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f64043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2746c f64044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f64045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f64046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f64047j;

    public k2(MediaEntity mediaEntity, MediaEntity mediaEntity2, q qVar, b1 b1Var, G g10, m mVar, C2746c c2746c, K k10, J j10, String topSongsImpressionParentId) {
        l.g(topSongsImpressionParentId, "topSongsImpressionParentId");
        this.f64038a = mediaEntity;
        this.f64039b = mediaEntity2;
        this.f64040c = qVar;
        this.f64041d = b1Var;
        this.f64042e = g10;
        this.f64043f = mVar;
        this.f64044g = c2746c;
        this.f64045h = k10;
        this.f64046i = j10;
        this.f64047j = topSongsImpressionParentId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return l.c(this.f64038a, k2Var.f64038a) && l.c(this.f64039b, k2Var.f64039b) && this.f64040c.equals(k2Var.f64040c) && this.f64041d.equals(k2Var.f64041d) && this.f64042e.equals(k2Var.f64042e) && this.f64043f.equals(k2Var.f64043f) && this.f64044g.equals(k2Var.f64044g) && equals(k2Var.f64045h) && l.c(this.f64046i, k2Var.f64046i) && l.c(this.f64047j, k2Var.f64047j);
    }

    public final int hashCode() {
        MediaEntity mediaEntity = this.f64038a;
        int iHashCode = (mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31;
        MediaEntity mediaEntity2 = this.f64039b;
        int iHashCode2 = (hashCode() + ((this.f64044g.hashCode() + ((this.f64043f.hashCode() + ((this.f64042e.hashCode() + ((this.f64041d.hashCode() + ((this.f64040c.hashCode() + ((iHashCode + (mediaEntity2 == null ? 0 : mediaEntity2.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        J j10 = this.f64046i;
        return this.f64047j.hashCode() + ((iHashCode2 + (j10 != null ? j10.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TabletSpotlightRowCallbacks(spotlightCanvas=");
        sb2.append(this.f64038a);
        sb2.append(", topSongsCanvas=");
        sb2.append(this.f64039b);
        sb2.append(", onSpotlightClicked=");
        sb2.append(this.f64040c);
        sb2.append(", onSpotlightLongClicked=");
        sb2.append(this.f64041d);
        sb2.append(", onSpotlightActionButtonClicked=");
        sb2.append(this.f64042e);
        sb2.append(", onProgressClick=");
        sb2.append(this.f64043f);
        sb2.append(", onTopSongClicked=");
        sb2.append(this.f64044g);
        sb2.append(", onTopSongLongClicked=");
        sb2.append(this.f64045h);
        sb2.append(", onTopSongsHeaderClicked=");
        sb2.append(this.f64046i);
        sb2.append(", topSongsImpressionParentId=");
        return B.a(sb2, this.f64047j, ")");
    }
}
