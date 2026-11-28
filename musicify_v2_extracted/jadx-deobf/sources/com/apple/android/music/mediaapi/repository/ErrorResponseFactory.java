package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p118F9.C1357c;
import p279N5.C3874b0;
import p387S9.C5761d;
import p732k9.C19860a;
import p732k9.C19861b;
import p732k9.C19871l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b2\u00103¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/ErrorResponseFactory;", "", "<init>", "()V", "", "code", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "createMediaApiResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "createSocialResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSocialResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "createPlayAssetsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "createSearchResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "createSearchHintsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "createTopChartsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "createMliResponse", "(I)Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "createMultiplexResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "createAnthemResponse", "(I)Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "", "createRawResponse", "(I)Ljava/lang/String;", "LS9/d;", "createMusicSDKAuthorizationsResponse", "(I)LS9/d;", "Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "createMediaApiConcertHubResultsResponse", "(I)Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "Lk9/a;", "createMapApiAccessTokenResponse", "(I)Lk9/a;", "Lk9/l;", "createMapApiAutocompleteResponse", "(I)Lk9/l;", "createReverseGeocodeResponse", "Lk9/b;", "createBulkReverseGeocodeResponse", "(I)Lk9/b;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ErrorResponseFactory {
    public static final ErrorResponseFactory INSTANCE = new ErrorResponseFactory();

    private ErrorResponseFactory() {
    }

    public final AnthemResponse createAnthemResponse(int code) {
        AnthemResponse anthemResponse = new AnthemResponse();
        anthemResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return anthemResponse;
    }

    public final C19861b createBulkReverseGeocodeResponse(int code) {
        C19861b c19861b = new C19861b();
        c19861b.f64205b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)};
        return c19861b;
    }

    public final C19860a createMapApiAccessTokenResponse(int code) {
        C19860a c19860a = new C19860a();
        c19860a.f64201d = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)};
        return c19860a;
    }

    public final C19871l createMapApiAutocompleteResponse(int code) {
        C19871l c19871l = new C19871l();
        c19871l.f64248b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)};
        return c19871l;
    }

    public final MediaApiConcertHubResultsResponse createMediaApiConcertHubResultsResponse(int code) {
        MediaApiConcertHubResultsResponse mediaApiConcertHubResultsResponse = new MediaApiConcertHubResultsResponse();
        mediaApiConcertHubResultsResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return mediaApiConcertHubResultsResponse;
    }

    public final MediaApiResponse createMediaApiResponse(int code) {
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return mediaApiResponse;
    }

    public final MliProgress createMliResponse(int code) {
        MliProgress mliProgress = new MliProgress();
        mliProgress.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return mliProgress;
    }

    public final MediaApiMultiplexResponse createMultiplexResponse(int code) {
        MediaApiMultiplexResponse mediaApiMultiplexResponse = new MediaApiMultiplexResponse();
        mediaApiMultiplexResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return mediaApiMultiplexResponse;
    }

    public final C5761d createMusicSDKAuthorizationsResponse(int code) {
        return new C5761d(null);
    }

    public final MediaApiPlayAssetsResponse createPlayAssetsResponse(int code) {
        MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse = new MediaApiPlayAssetsResponse(null, null, 3, null);
        mediaApiPlayAssetsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null));
        return mediaApiPlayAssetsResponse;
    }

    public final String createRawResponse(int code) {
        return C1357c.m2282a(code, "ERROR handling raw request code: ");
    }

    public final C19871l createReverseGeocodeResponse(int code) {
        C19871l c19871l = new C19871l();
        c19871l.f64248b = new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)};
        return c19871l;
    }

    public final MediaApiSearchHintsResponse createSearchHintsResponse(int code) {
        MediaApiSearchHintsResponse mediaApiSearchHintsResponse = new MediaApiSearchHintsResponse();
        mediaApiSearchHintsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null));
        return mediaApiSearchHintsResponse;
    }

    public final MediaApiSearchResultsResponse createSearchResponse(int code) {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null));
        return mediaApiSearchResultsResponse;
    }

    public final MediaApiSocialResponse createSocialResponse(int code) {
        MediaApiSocialResponse mediaApiSocialResponse = new MediaApiSocialResponse();
        mediaApiSocialResponse.setError(new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null));
        return mediaApiSocialResponse;
    }

    public final MediaApiTopChartsResponse createTopChartsResponse(int code) {
        MediaApiTopChartsResponse mediaApiTopChartsResponse = new MediaApiTopChartsResponse();
        mediaApiTopChartsResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return mediaApiTopChartsResponse;
    }
}
