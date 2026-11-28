package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/ErrorResponseFactory;", "", "<init>", "()V", "", "code", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "createMediaApiResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "createSocialResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "createPlayAssetsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "createSearchResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "createSearchHintsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "createTopChartsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "createMliResponse", "(I)Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "createMultiplexResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "createAnthemResponse", "(I)Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "", "createRawResponse", "(I)Ljava/lang/String;", "LS9/d;", "createMusicSDKAuthorizationsResponse", "(I)LS9/d;", "Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "createMediaApiConcertHubResultsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "Lk9/a;", "createMapApiAccessTokenResponse", "(I)Lk9/a;", "Lk9/l;", "createMapApiAutocompleteResponse", "(I)Lk9/l;", "createReverseGeocodeResponse", "Lk9/b;", "createBulkReverseGeocodeResponse", "(I)Lk9/b;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorResponseFactory {
    public static final com.apple.android.music.mediaapi.repository.ErrorResponseFactory INSTANCE = null;

    static {
            com.apple.android.music.mediaapi.repository.ErrorResponseFactory r0 = new com.apple.android.music.mediaapi.repository.ErrorResponseFactory
            r0.<init>()
            com.apple.android.music.mediaapi.repository.ErrorResponseFactory.INSTANCE = r0
            return
    }

    private ErrorResponseFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.mediaapi.models.anthem.AnthemResponse createAnthemResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r9 = new com.apple.android.music.mediaapi.models.anthem.AnthemResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }

    public final p222k9.b createBulkReverseGeocodeResponse(int r10) {
            r9 = this;
            k9.b r9 = new k9.b
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.f62590b = r10
            return r9
    }

    public final p222k9.a createMapApiAccessTokenResponse(int r10) {
            r9 = this;
            k9.a r9 = new k9.a
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.f62586d = r10
            return r9
    }

    public final p222k9.l createMapApiAutocompleteResponse(int r10) {
            r9 = this;
            k9.l r9 = new k9.l
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.f62633b = r10
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse createMediaApiConcertHubResultsResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse createMediaApiResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }

    public final com.apple.android.music.mediaapi.models.mli.MliProgress createMliResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.models.mli.MliProgress r9 = new com.apple.android.music.mediaapi.models.mli.MliProgress
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse createMultiplexResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }

    public final S9.d createMusicSDKAuthorizationsResponse(int r1) {
            r0 = this;
            S9.d r0 = new S9.d
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse createPlayAssetsResponse(int r12) {
            r11 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse r11 = new com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse
            r0 = 0
            r1 = 3
            r11.<init>(r0, r0, r1, r0)
            com.apple.android.music.mediaapi.models.Error r2 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            java.lang.String r6 = N5.b0.m(r12)
            java.lang.String r7 = N5.b0.e(r12)
            r5 = 0
            r8 = 0
            r3 = 0
            r9 = 37
            r10 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11.setError(r2)
            return r11
    }

    public final java.lang.String createRawResponse(int r1) {
            r0 = this;
            java.lang.String r0 = "ERROR handling raw request code: "
            java.lang.String r0 = F9.c.a(r1, r0)
            return r0
    }

    public final p222k9.l createReverseGeocodeResponse(int r10) {
            r9 = this;
            k9.l r9 = new k9.l
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.f62633b = r10
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse createSearchHintsResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.setError(r0)
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse createSearchResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.setError(r0)
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiSocialResponse createSocialResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSocialResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiSocialResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.setError(r0)
            return r9
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse createTopChartsResponse(int r10) {
            r9 = this;
            com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }
}
