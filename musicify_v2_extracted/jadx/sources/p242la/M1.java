package p242la;

import G5.f;
import R4.i;
import Rb.A;
import Ta.V;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Relationship f63644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f63646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S f63647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f63648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f63649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f63650g;

    public M1(Relationship relationship, String str, A a10, S s10, V v9, i iVar, f fVar) {
        this.f63644a = relationship;
        this.f63645b = str;
        this.f63646c = a10;
        this.f63647d = s10;
        this.f63648e = v9;
        this.f63649f = iVar;
        this.f63650g = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M1)) {
            return false;
        }
        M1 m10 = (M1) obj;
        return l.c(this.f63644a, m10.f63644a) && l.c(this.f63645b, m10.f63645b) && this.f63646c.equals(m10.f63646c) && this.f63647d.equals(m10.f63647d) && this.f63648e.equals(m10.f63648e) && this.f63649f.equals(m10.f63649f) && this.f63650g.equals(m10.f63650g);
    }

    public final int hashCode() {
        Relationship relationship = this.f63644a;
        int iHashCode = (relationship == null ? 0 : relationship.hashCode()) * 31;
        String str = this.f63645b;
        return this.f63650g.hashCode() + ((this.f63649f.hashCode() + ((this.f63648e.hashCode() + ((this.f63647d.hashCode() + ((this.f63646c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SpotlightCallbacks(latestReleaseRelationship=" + this.f63644a + ", caption=" + this.f63645b + ", shelfDisplay=" + this.f63646c + ", onSpotlightClicked=" + this.f63647d + ", onSpotlightLongClicked=" + this.f63648e + ", onSpotlightActionButtonClicked=" + this.f63649f + ", onProgressClick=" + this.f63650g + ")";
    }
}
