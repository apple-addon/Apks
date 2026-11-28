package com.apple.android.music.mediaapi.repository;

import N5.b0;
import S9.d;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p222k9.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/ErrorResponseFactory;", "", "<init>", "()V", "", "code", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "createMediaApiResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "createSocialResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "createPlayAssetsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "createSearchResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "createSearchHintsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "createTopChartsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "createMliResponse", "(I)Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "createMultiplexResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "createAnthemResponse", "(I)Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "", "createRawResponse", "(I)Ljava/lang/String;", "LS9/d;", "createMusicSDKAuthorizationsResponse", "(I)LS9/d;", "Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "createMediaApiConcertHubResultsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "Lk9/a;", "createMapApiAccessTokenResponse", "(I)Lk9/a;", "Lk9/l;", "createMapApiAutocompleteResponse", "(I)Lk9/l;", "createReverseGeocodeResponse", "Lk9/b;", "createBulkReverseGeocodeResponse", "(I)Lk9/b;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorResponseFactory {
    public static final ErrorResponseFactory INSTANCE = new ErrorResponseFactory();

    private ErrorResponseFactory() {
    }

    public final AnthemResponse createAnthemResponse(int code) {
        AnthemResponse anthemResponse = new AnthemResponse();
        anthemResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return anthemResponse;
    }

    public final p222k9.b createBulkReverseGeocodeResponse(int code) {
        p222k9.b bVar = new p222k9.b();
        bVar.f62590b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)};
        return bVar;
    }

    public final p222k9.a createMapApiAccessTokenResponse(int code) {
        p222k9.a aVar = new p222k9.a();
        aVar.f62586d = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)};
        return aVar;
    }

    public final l createMapApiAutocompleteResponse(int code) {
        l lVar = new l();
        lVar.f62633b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)};
        return lVar;
    }

    public final MediaApiConcertHubResultsResponse createMediaApiConcertHubResultsResponse(int code) {
        MediaApiConcertHubResultsResponse mediaApiConcertHubResultsResponse = new MediaApiConcertHubResultsResponse();
        mediaApiConcertHubResultsResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return mediaApiConcertHubResultsResponse;
    }

    public final MediaApiResponse createMediaApiResponse(int code) {
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return mediaApiResponse;
    }

    public final MliProgress createMliResponse(int code) {
        MliProgress mliProgress = new MliProgress();
        mliProgress.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return mliProgress;
    }

    public final MediaApiMultiplexResponse createMultiplexResponse(int code) {
        MediaApiMultiplexResponse mediaApiMultiplexResponse = new MediaApiMultiplexResponse();
        mediaApiMultiplexResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return mediaApiMultiplexResponse;
    }

    public final d createMusicSDKAuthorizationsResponse(int code) {
        return new d(null);
    }

    public final MediaApiPlayAssetsResponse createPlayAssetsResponse(int code) {
        MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse = new MediaApiPlayAssetsResponse(null, null, 3, null);
        mediaApiPlayAssetsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null));
        return mediaApiPlayAssetsResponse;
    }

    public final String createRawResponse(int code) {
        return F9.c.a(code, "ERROR handling raw request code: ");
    }

    public final l createReverseGeocodeResponse(int code) {
        l lVar = new l();
        lVar.f62633b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)};
        return lVar;
    }

    public final MediaApiSearchHintsResponse createSearchHintsResponse(int code) {
        MediaApiSearchHintsResponse mediaApiSearchHintsResponse = new MediaApiSearchHintsResponse();
        mediaApiSearchHintsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null));
        return mediaApiSearchHintsResponse;
    }

    public final MediaApiSearchResultsResponse createSearchResponse(int code) {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null));
        return mediaApiSearchResultsResponse;
    }

    public final MediaApiSocialResponse createSocialResponse(int code) {
        MediaApiSocialResponse mediaApiSocialResponse = new MediaApiSocialResponse();
        mediaApiSocialResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null));
        return mediaApiSocialResponse;
    }

    public final MediaApiTopChartsResponse createTopChartsResponse(int code) {
        MediaApiTopChartsResponse mediaApiTopChartsResponse = new MediaApiTopChartsResponse();
        mediaApiTopChartsResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return mediaApiTopChartsResponse;
    }
}
