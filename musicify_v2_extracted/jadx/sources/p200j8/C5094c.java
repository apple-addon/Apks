package p200j8;

import Sb.B3;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.z;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: j8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5094c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f60283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f60284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B3<C> f60285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f60287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcertHubLocationPickerFragment.a f60288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcertHubLocationPickerFragment.b f60289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcertHubLocationPickerFragment.c f60290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcertHubLocationPickerFragment.d f60291i;

    public C5094c(C c10, C c11, B3 recentLocationsState, String str, z searchResultUiState, ConcertHubLocationPickerFragment.a aVar, ConcertHubLocationPickerFragment.b bVar, ConcertHubLocationPickerFragment.c cVar, ConcertHubLocationPickerFragment.d dVar) {
        l.g(recentLocationsState, "recentLocationsState");
        l.g(searchResultUiState, "searchResultUiState");
        this.f60283a = c10;
        this.f60284b = c11;
        this.f60285c = recentLocationsState;
        this.f60286d = str;
        this.f60287e = searchResultUiState;
        this.f60288f = aVar;
        this.f60289g = bVar;
        this.f60290h = cVar;
        this.f60291i = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5094c)) {
            return false;
        }
        C5094c c5094c = (C5094c) obj;
        return l.c(this.f60283a, c5094c.f60283a) && l.c(this.f60284b, c5094c.f60284b) && l.c(this.f60285c, c5094c.f60285c) && l.c(this.f60286d, c5094c.f60286d) && l.c(this.f60287e, c5094c.f60287e) && this.f60288f.equals(c5094c.f60288f) && this.f60289g.equals(c5094c.f60289g) && this.f60290h.equals(c5094c.f60290h) && this.f60291i.equals(c5094c.f60291i);
    }

    public final int hashCode() {
        C c10 = this.f60283a;
        int iHashCode = (c10 == null ? 0 : c10.hashCode()) * 31;
        C c11 = this.f60284b;
        int iHashCode2 = (this.f60285c.hashCode() + ((iHashCode + (c11 == null ? 0 : c11.hashCode())) * 31)) * 31;
        String str = this.f60286d;
        return this.f60291i.hashCode() + ((this.f60290h.hashCode() + ((this.f60289g.hashCode() + ((this.f60288f.hashCode() + ((this.f60287e.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ConcertHubLocationPickerState(selectedLocationState=" + this.f60283a + ", nearbyLocationState=" + this.f60284b + ", recentLocationsState=" + this.f60285c + ", queryState=" + this.f60286d + ", searchResultUiState=" + this.f60287e + ", onQueryChanged=" + this.f60288f + ", onLocationSelected=" + this.f60289g + ", onFetchNearbyLocation=" + this.f60290h + ", onClearRecentLocations=" + this.f60291i + ")";
    }
}
