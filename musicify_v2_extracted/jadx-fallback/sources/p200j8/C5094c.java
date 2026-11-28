package p200j8;

/* JADX INFO: renamed from: j8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5094c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p200j8.C f60283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p200j8.C f60284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sb.B3<p200j8.C> f60285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f60286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.concerts.z f60287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a f60288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.concerts.ConcertHubLocationPickerFragment.b f60289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c f60290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d f60291i;

    public C5094c(p200j8.C r2, p200j8.C r3, Sb.B3 r4, java.lang.String r5, com.apple.android.music.concerts.z r6, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a r7, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.b r8, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r9, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d r10) {
            r1 = this;
            java.lang.String r0 = "recentLocationsState"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "searchResultUiState"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f60283a = r2
            r1.f60284b = r3
            r1.f60285c = r4
            r1.f60286d = r5
            r1.f60287e = r6
            r1.f60288f = r7
            r1.f60289g = r8
            r1.f60290h = r9
            r1.f60291i = r10
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L70
        L4:
            boolean r0 = r3 instanceof p200j8.C5094c
            if (r0 != 0) goto La
            goto L6e
        La:
            j8.c r3 = (p200j8.C5094c) r3
            j8.C r0 = r3.f60283a
            j8.C r1 = r2.f60283a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L17
            goto L6e
        L17:
            j8.C r0 = r2.f60284b
            j8.C r1 = r3.f60284b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
            goto L6e
        L22:
            Sb.B3<j8.C> r0 = r2.f60285c
            Sb.B3<j8.C> r1 = r3.f60285c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2d
            goto L6e
        L2d:
            java.lang.String r0 = r2.f60286d
            java.lang.String r1 = r3.f60286d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L38
            goto L6e
        L38:
            com.apple.android.music.concerts.z r0 = r2.f60287e
            com.apple.android.music.concerts.z r1 = r3.f60287e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L43
            goto L6e
        L43:
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r0 = r2.f60288f
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r1 = r3.f60288f
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L6e
        L4e:
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r0 = r2.f60289g
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r1 = r3.f60289g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L6e
        L59:
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r0 = r2.f60290h
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r1 = r3.f60290h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L64
            goto L6e
        L64:
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r2 = r2.f60291i
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r3 = r3.f60291i
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L70
        L6e:
            r2 = 0
            return r2
        L70:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            j8.C r1 = r3.f60283a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            j8.C r2 = r3.f60284b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            Sb.B3<j8.C> r2 = r3.f60285c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r3.f60286d
            if (r1 != 0) goto L28
            goto L2c
        L28:
            int r0 = r1.hashCode()
        L2c:
            int r2 = r2 + r0
            int r2 = r2 * 31
            com.apple.android.music.concerts.z r0 = r3.f60287e
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r1 = r3.f60288f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r0 = r3.f60289g
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r1 = r3.f60290h
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r3 = r3.f60291i
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ConcertHubLocationPickerState(selectedLocationState="
            r0.<init>(r1)
            j8.C r1 = r2.f60283a
            r0.append(r1)
            java.lang.String r1 = ", nearbyLocationState="
            r0.append(r1)
            j8.C r1 = r2.f60284b
            r0.append(r1)
            java.lang.String r1 = ", recentLocationsState="
            r0.append(r1)
            Sb.B3<j8.C> r1 = r2.f60285c
            r0.append(r1)
            java.lang.String r1 = ", queryState="
            r0.append(r1)
            java.lang.String r1 = r2.f60286d
            r0.append(r1)
            java.lang.String r1 = ", searchResultUiState="
            r0.append(r1)
            com.apple.android.music.concerts.z r1 = r2.f60287e
            r0.append(r1)
            java.lang.String r1 = ", onQueryChanged="
            r0.append(r1)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r1 = r2.f60288f
            r0.append(r1)
            java.lang.String r1 = ", onLocationSelected="
            r0.append(r1)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r1 = r2.f60289g
            r0.append(r1)
            java.lang.String r1 = ", onFetchNearbyLocation="
            r0.append(r1)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r1 = r2.f60290h
            r0.append(r1)
            java.lang.String r1 = ", onClearRecentLocations="
            r0.append(r1)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r2 = r2.f60291i
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
