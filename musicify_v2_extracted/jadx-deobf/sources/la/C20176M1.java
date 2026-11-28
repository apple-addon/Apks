package la;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.jvm.internal.C19981l;
import p135G5.C1550f;
import p361R4.C5012i;
import p368Rb.C5046A;
import p408Ta.C6392V;

/* JADX INFO: renamed from: la.M1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20176M1 {

    /* JADX INFO: renamed from: a */
    public final Relationship f65273a;

    /* JADX INFO: renamed from: b */
    public final String f65274b;

    /* JADX INFO: renamed from: c */
    public final C5046A f65275c;

    /* JADX INFO: renamed from: d */
    public final C20191S f65276d;

    /* JADX INFO: renamed from: e */
    public final C6392V f65277e;

    /* JADX INFO: renamed from: f */
    public final C5012i f65278f;

    /* JADX INFO: renamed from: g */
    public final C1550f f65279g;

    public C20176M1(Relationship relationship, String str, C5046A c5046a, C20191S c20191s, C6392V c6392v, C5012i c5012i, C1550f c1550f) {
        this.f65273a = relationship;
        this.f65274b = str;
        this.f65275c = c5046a;
        this.f65276d = c20191s;
        this.f65277e = c6392v;
        this.f65278f = c5012i;
        this.f65279g = c1550f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20176M1)) {
            return false;
        }
        C20176M1 c20176m1 = (C20176M1) obj;
        return C19981l.m26521c(this.f65273a, c20176m1.f65273a) && C19981l.m26521c(this.f65274b, c20176m1.f65274b) && this.f65275c.equals(c20176m1.f65275c) && this.f65276d.equals(c20176m1.f65276d) && this.f65277e.equals(c20176m1.f65277e) && this.f65278f.equals(c20176m1.f65278f) && this.f65279g.equals(c20176m1.f65279g);
    }

    public final int hashCode() {
        Relationship relationship = this.f65273a;
        int iHashCode = (relationship == null ? 0 : relationship.hashCode()) * 31;
        String str = this.f65274b;
        return this.f65279g.hashCode() + ((this.f65278f.hashCode() + ((this.f65277e.hashCode() + ((this.f65276d.hashCode() + ((this.f65275c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SpotlightCallbacks(latestReleaseRelationship=" + this.f65273a + ", caption=" + this.f65274b + ", shelfDisplay=" + this.f65275c + ", onSpotlightClicked=" + this.f65276d + ", onSpotlightLongClicked=" + this.f65277e + ", onSpotlightActionButtonClicked=" + this.f65278f + ", onProgressClick=" + this.f65279g + ")";
    }
}
