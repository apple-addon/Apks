package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f64038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f64039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p011a9.q f64040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p057cb.b1 f64041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U5.G f64042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F7.m f64043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z2.C2746c f64044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p242la.K f64045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p242la.J f64046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f64047j;

    public k2(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p011a9.q r4, p057cb.b1 r5, U5.G r6, F7.m r7, Z2.C2746c r8, p242la.K r9, p242la.J r10, java.lang.String r11) {
            r1 = this;
            java.lang.String r0 = "topSongsImpressionParentId"
            kotlin.jvm.internal.l.g(r11, r0)
            r1.<init>()
            r1.f64038a = r2
            r1.f64039b = r3
            r1.f64040c = r4
            r1.f64041d = r5
            r1.f64042e = r6
            r1.f64043f = r7
            r1.f64044g = r8
            r1.f64045h = r9
            r1.f64046i = r10
            r1.f64047j = r11
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L7b
        L4:
            boolean r0 = r3 instanceof p242la.k2
            if (r0 != 0) goto La
            goto L79
        La:
            la.k2 r3 = (p242la.k2) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f64038a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f64038a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L17
            goto L79
        L17:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f64039b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f64039b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
            goto L79
        L22:
            a9.q r0 = r2.f64040c
            a9.q r1 = r3.f64040c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2d
            goto L79
        L2d:
            cb.b1 r0 = r2.f64041d
            cb.b1 r1 = r3.f64041d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L79
        L38:
            U5.G r0 = r2.f64042e
            U5.G r1 = r3.f64042e
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L43
            goto L79
        L43:
            F7.m r0 = r2.f64043f
            F7.m r1 = r3.f64043f
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L79
        L4e:
            Z2.c r0 = r2.f64044g
            Z2.c r1 = r3.f64044g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L79
        L59:
            la.K r0 = r2.f64045h
            la.K r1 = r3.f64045h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L64
            goto L79
        L64:
            la.J r0 = r2.f64046i
            la.J r1 = r3.f64046i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L6f
            goto L79
        L6f:
            java.lang.String r2 = r2.f64047j
            java.lang.String r3 = r3.f64047j
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L7b
        L79:
            r2 = 0
            return r2
        L7b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f64038a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.f64039b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            a9.q r2 = r3.f64040c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            cb.b1 r1 = r3.f64041d
            int r1 = r1.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            U5.G r2 = r3.f64042e
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            F7.m r1 = r3.f64043f
            int r1 = r1.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            Z2.c r2 = r3.f64044g
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            la.K r1 = r3.f64045h
            int r1 = r1.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            la.J r2 = r3.f64046i
            if (r2 != 0) goto L55
            goto L59
        L55:
            int r0 = r2.hashCode()
        L59:
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r3 = r3.f64047j
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TabletSpotlightRowCallbacks(spotlightCanvas="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f64038a
            r0.append(r1)
            java.lang.String r1 = ", topSongsCanvas="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f64039b
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightClicked="
            r0.append(r1)
            a9.q r1 = r2.f64040c
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightLongClicked="
            r0.append(r1)
            cb.b1 r1 = r2.f64041d
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightActionButtonClicked="
            r0.append(r1)
            U5.G r1 = r2.f64042e
            r0.append(r1)
            java.lang.String r1 = ", onProgressClick="
            r0.append(r1)
            F7.m r1 = r2.f64043f
            r0.append(r1)
            java.lang.String r1 = ", onTopSongClicked="
            r0.append(r1)
            Z2.c r1 = r2.f64044g
            r0.append(r1)
            java.lang.String r1 = ", onTopSongLongClicked="
            r0.append(r1)
            la.K r1 = r2.f64045h
            r0.append(r1)
            java.lang.String r1 = ", onTopSongsHeaderClicked="
            r0.append(r1)
            la.J r1 = r2.f64046i
            r0.append(r1)
            java.lang.String r1 = ", topSongsImpressionParentId="
            r0.append(r1)
            java.lang.String r2 = r2.f64047j
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
