package com.apple.android.music.figarometrics;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC8876e;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC8876e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f44312a = new SparseIntArray(0);

    /* JADX INFO: renamed from: com.apple.android.music.figarometrics.DataBinderMapperImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12377a {

        /* JADX INFO: renamed from: a */
        public static final SparseArray<String> f44313a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(43);
            f44313a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "artwork");
            sparseArray.put(2, "artworkUrl");
            sparseArray.put(3, "authenticated");
            sparseArray.put(4, "bookMarkPercentage");
            sparseArray.put(5, "caption");
            sparseArray.put(6, "commentCount");
            sparseArray.put(7, AMSException.ErrorDescription);
            sparseArray.put(8, PlaybackSource.DOWNLOADED);
            sparseArray.put(9, "editable");
            sparseArray.put(10, "endTime");
            sparseArray.put(11, ContentRating.EXPLICIT_VALUE);
            sparseArray.put(12, "followRequestCount");
            sparseArray.put(13, SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE);
            sparseArray.put(14, "following");
            sparseArray.put(15, "hasOwnerRequestedToFollow");
            sparseArray.put(16, "heroArtwork");
            sparseArray.put(17, "hiddenOnSocialProfile");
            sparseArray.put(18, "imageUrl");
            sparseArray.put(19, "imageUrls");
            sparseArray.put(20, "inLibrary");
            sparseArray.put(21, "isDownloading");
            sparseArray.put(22, "isLoading");
            sparseArray.put(23, "isPlaying");
            sparseArray.put(24, "likeCount");
            sparseArray.put(25, "likeState");
            sparseArray.put(26, "loading");
            sparseArray.put(27, "networkBadgeUrl");
            sparseArray.put(28, "popular");
            sparseArray.put(29, "progress");
            sparseArray.put(30, "radioLikeState");
            sparseArray.put(31, "reverseFollowState");
            sparseArray.put(32, "screenshots");
            sparseArray.put(33, "secondarySubTitle");
            sparseArray.put(34, "shareCount");
            sparseArray.put(35, "sharedPlaylist");
            sparseArray.put(36, "showHost");
            sparseArray.put(37, "showcaseTimeCaption");
            sparseArray.put(38, "socialProfileFollowStatus");
            sparseArray.put(39, "startTime");
            sparseArray.put(40, "stationProviderName");
            sparseArray.put(41, "subTitle");
            sparseArray.put(42, "title");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.figarometrics.DataBinderMapperImpl$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12378b {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f44314a = new HashMap<>(0);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final List<AbstractC8876e> collectDependencies() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.datamodel.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.music.mediaapi.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final String convertBrIdToString(int i10) {
        return C12377a.f44313a.get(i10);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10) {
        if (f44312a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.AbstractC8876e
    public final int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C12378b.f44314a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f44312a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
