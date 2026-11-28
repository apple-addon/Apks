package p710j8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.InterfaceC12279z;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5833B3;

/* JADX INFO: renamed from: j8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19340c {

    /* JADX INFO: renamed from: a */
    public final C19329C f61854a;

    /* JADX INFO: renamed from: b */
    public final C19329C f61855b;

    /* JADX INFO: renamed from: c */
    public final C5833B3<C19329C> f61856c;

    /* JADX INFO: renamed from: d */
    public final String f61857d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12279z f61858e;

    /* JADX INFO: renamed from: f */
    public final ConcertHubLocationPickerFragment.C12209a f61859f;

    /* JADX INFO: renamed from: g */
    public final ConcertHubLocationPickerFragment.C12210b f61860g;

    /* JADX INFO: renamed from: h */
    public final ConcertHubLocationPickerFragment.C12211c f61861h;

    /* JADX INFO: renamed from: i */
    public final ConcertHubLocationPickerFragment.C12212d f61862i;

    public C19340c(C19329C c19329c, C19329C c19329c2, C5833B3 recentLocationsState, String str, InterfaceC12279z searchResultUiState, ConcertHubLocationPickerFragment.C12209a c12209a, ConcertHubLocationPickerFragment.C12210b c12210b, ConcertHubLocationPickerFragment.C12211c c12211c, ConcertHubLocationPickerFragment.C12212d c12212d) {
        C19981l.m26525g(recentLocationsState, "recentLocationsState");
        C19981l.m26525g(searchResultUiState, "searchResultUiState");
        this.f61854a = c19329c;
        this.f61855b = c19329c2;
        this.f61856c = recentLocationsState;
        this.f61857d = str;
        this.f61858e = searchResultUiState;
        this.f61859f = c12209a;
        this.f61860g = c12210b;
        this.f61861h = c12211c;
        this.f61862i = c12212d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19340c)) {
            return false;
        }
        C19340c c19340c = (C19340c) obj;
        return C19981l.m26521c(this.f61854a, c19340c.f61854a) && C19981l.m26521c(this.f61855b, c19340c.f61855b) && C19981l.m26521c(this.f61856c, c19340c.f61856c) && C19981l.m26521c(this.f61857d, c19340c.f61857d) && C19981l.m26521c(this.f61858e, c19340c.f61858e) && this.f61859f.equals(c19340c.f61859f) && this.f61860g.equals(c19340c.f61860g) && this.f61861h.equals(c19340c.f61861h) && this.f61862i.equals(c19340c.f61862i);
    }

    public final int hashCode() {
        C19329C c19329c = this.f61854a;
        int iHashCode = (c19329c == null ? 0 : c19329c.hashCode()) * 31;
        C19329C c19329c2 = this.f61855b;
        int iHashCode2 = (this.f61856c.hashCode() + ((iHashCode + (c19329c2 == null ? 0 : c19329c2.hashCode())) * 31)) * 31;
        String str = this.f61857d;
        return this.f61862i.hashCode() + ((this.f61861h.hashCode() + ((this.f61860g.hashCode() + ((this.f61859f.hashCode() + ((this.f61858e.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ConcertHubLocationPickerState(selectedLocationState=" + this.f61854a + ", nearbyLocationState=" + this.f61855b + ", recentLocationsState=" + this.f61856c + ", queryState=" + this.f61857d + ", searchResultUiState=" + this.f61858e + ", onQueryChanged=" + this.f61859f + ", onLocationSelected=" + this.f61860g + ", onFetchNearbyLocation=" + this.f61861h + ", onClearRecentLocations=" + this.f61862i + ")";
    }
}
