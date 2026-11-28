package com.apple.android.music.mediaapi.repository;

import androidx.lifecycle.AbstractC9138H;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "", "", "searchTerm", "", "searchPlaylistItems", "(Ljava/lang/String;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResultsResponseObservable", "()Landroidx/lifecycle/H;", "cancel", "()V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface MediaApiPlaylistSearchSession {
    void cancel();

    void searchPlaylistItems(String searchTerm);

    AbstractC9138H<MediaApiSearchResultsResponse> searchResultsResponseObservable();
}
