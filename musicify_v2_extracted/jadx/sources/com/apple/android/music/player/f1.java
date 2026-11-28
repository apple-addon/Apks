package com.apple.android.music.player;

import H.C1151a;
import android.R;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.io.ByteArrayOutputStream;
import p509z3.C7054q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.g<com.apple.android.mediaservices.utils.b<CollectionItemView>, CollectionItemView> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final CollectionItemView mo3apply(com.apple.android.mediaservices.utils.b<CollectionItemView> bVar) throws Throwable {
            return bVar.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.h<com.apple.android.mediaservices.utils.b<CollectionItemView>> {
        @Override // Dh.h
        public final boolean test(com.apple.android.mediaservices.utils.b<CollectionItemView> bVar) throws Throwable {
            return !bVar.b();
        }
    }

    public static boolean a(PlayerActivity playerActivity) {
        boolean z10 = playerActivity.y0() != null ? !playerActivity.y0().getFitsSystemWindows() : false;
        TypedValue typedValue = new TypedValue();
        boolean z11 = playerActivity.getTheme().resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true) ? Boolean.parseBoolean(typedValue.coerceToString().toString()) : true;
        boolean z12 = playerActivity.getTheme().resolveAttribute(R.attr.windowTranslucentStatus, typedValue, true) ? Boolean.parseBoolean(typedValue.coerceToString().toString()) : false;
        if (!z12) {
            z12 = (playerActivity.getWindow().getDecorView().getSystemUiVisibility() & 1024) == 1024;
        }
        return z10 && z12 && z11;
    }

    public static int b(int i10, boolean z10) {
        if (z10) {
            return i10 == 3 ? 1 : 0;
        }
        return 2;
    }

    public static z3.F.b c(int... iArr) {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i10 : iArr) {
            F3.m.y(!false);
            sparseBooleanArray.append(i10, true);
        }
        F3.m.y(!false);
        return new z3.F.b(new C7054q(sparseBooleanArray));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PlaybackItem d(p509z3.y yVar, PlaybackItem playbackItem, Dh.e<CollectionItemView> eVar) {
        String string;
        long j10;
        Bundle bundle = yVar.f87167J;
        if (bundle != null) {
            string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
            j10 = yVar.f87167J.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
        } else {
            string = null;
            j10 = 0;
        }
        boolean z10 = playbackItem == null || !((string == null || string.equals(playbackItem.getId())) && (j10 == 0 || j10 == playbackItem.getPersistentId()));
        PlaybackItem playbackItemB = P.b(yVar);
        if (z10) {
            BaseContentItem baseContentItem = (BaseContentItem) playbackItemB;
            baseContentItem.setStrictLibraryInstance(string == null && j10 != 0);
            new Jh.g(new Jh.e(F9.o.x(baseContentItem).i(p502yh.a.a()), new b()), new a()).a(eVar, new C1151a(8));
        }
        return playbackItemB;
    }

    public static void e(View... viewArr) {
        if (viewArr == null || viewArr.length <= 0) {
            return;
        }
        for (View view : viewArr) {
            view.setLayerType(0, null);
        }
    }

    public static Bundle f(View view) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.apple.android.music.utils.G.f51118p, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.draw(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        bundle.putByteArray(com.apple.android.music.utils.G.f51123u, byteArrayOutputStream.toByteArray());
        bitmapCreateBitmap.recycle();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        bundle.putInt(com.apple.android.music.utils.G.f51119q, i10);
        bundle.putInt(com.apple.android.music.utils.G.f51120r, i11);
        bundle.putInt(com.apple.android.music.utils.G.f51121s, view.getWidth());
        bundle.putInt(com.apple.android.music.utils.G.f51122t, view.getHeight());
        return bundle;
    }

    public static void g(ActivityC2871t activityC2871t, PlayerMainFragment.l lVar) {
        if (activityC2871t != null) {
            View decorView = activityC2871t.getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (lVar == PlayerMainFragment.l.LYRICS) {
                if ((systemUiVisibility & 2) == 0) {
                    decorView.setSystemUiVisibility(systemUiVisibility | 4098);
                }
            } else if ((systemUiVisibility & 2) == 2) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-4099));
            }
        }
    }

    public static boolean h(PlaybackItem playbackItem, PlaybackItem playbackItem2) {
        if (playbackItem2 == null || playbackItem.getContentType() != playbackItem2.getContentType()) {
            return true;
        }
        if ((playbackItem.getId() != null && !playbackItem.getId().equals(playbackItem2.getId())) || playbackItem.getQueueId() != playbackItem2.getQueueId()) {
            return true;
        }
        if (playbackItem.getPersistentId() != 0 && playbackItem.getPersistentId() != playbackItem2.getPersistentId()) {
            return true;
        }
        if (playbackItem.getTitle() != null && !playbackItem.getTitle().equals(playbackItem2.getTitle())) {
            return true;
        }
        if (playbackItem.getArtistName() != null && !playbackItem.getArtistName().equals(playbackItem2.getArtistName())) {
            return true;
        }
        if (playbackItem.getUrl() != null && !playbackItem.getUrl().equals(playbackItem2.getUrl())) {
            return true;
        }
        if (playbackItem.getImageUrl() != null && !playbackItem.getImageUrl().equals(playbackItem2.getImageUrl())) {
            return true;
        }
        if (playbackItem.getCollectionId() != null && !playbackItem.getCollectionId().equals(playbackItem2.getCollectionId())) {
            return true;
        }
        if ((playbackItem.getCollectionName() != null && !playbackItem.getCollectionName().equals(playbackItem2.getCollectionName())) || playbackItem.isExplicit() != playbackItem2.isExplicit() || playbackItem.getRadioLikeState() != playbackItem2.getRadioLikeState() || playbackItem.isLiveRadio() != playbackItem2.isLiveRadio() || playbackItem.getPlaybackDuration() != playbackItem2.getPlaybackDuration() || playbackItem.hasLyrics() != playbackItem2.hasLyrics() || playbackItem.hasCustomLyrics() != playbackItem2.hasCustomLyrics()) {
            return true;
        }
        if (playbackItem.customLyrics() == null || playbackItem.customLyrics().equals(playbackItem2.customLyrics())) {
            return ((playbackItem.getStationProviderName() == null || playbackItem.getStationProviderName().equals(playbackItem2.getStationProviderName())) && playbackItem.getLikeState() == playbackItem2.getLikeState() && playbackItem.isFromCollaborativeContainer() == playbackItem2.isFromCollaborativeContainer() && playbackItem.containerCollaboratorStatus() == playbackItem2.containerCollaboratorStatus() && playbackItem.reactionCount() == playbackItem2.reactionCount()) ? false : true;
        }
        return true;
    }

    public static boolean i(PlaybackItem playbackItem) {
        if (playbackItem == null) {
            return false;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            return playbackItem.hasLyrics() || playbackItem.hasCustomLyrics();
        }
        return false;
    }

    public static void j(p509z3.F f10, Y0 y10) {
        boolean z10 = false;
        y10.f46308e = f10.h(7) || f10.h(6);
        y10.notifyPropertyChanged(BR.hasPrevious);
        y10.f46309f = f10.Z() + 1 < f10.getCurrentTimeline().o() || f10.getRepeatMode() != 0;
        y10.notifyPropertyChanged(BR.hasNext);
        if (f10.h(11) && f10.h(12)) {
            z10 = true;
        }
        y10.f46311h = z10;
        y10.notifyPropertyChanged(BR.seekable);
        y10.l = f10.h(14);
        y10.notifyPropertyChanged(BR.shuffleActionAllowed);
        y10.f46315y = f10.h(15);
        y10.notifyPropertyChanged(BR.repeatActionAllowed);
        y10.notifyChange();
    }

    public static void k(View... viewArr) {
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        if (viewArr == null || viewArr.length <= 0) {
            return;
        }
        Paint paint = new Paint(7);
        paint.setXfermode(new PorterDuffXfermode(mode));
        for (View view : viewArr) {
            view.setLayerType(2, paint);
        }
    }

    public static boolean l(Y0 y10, SongInfo.SongInfoNative songInfoNative, CollectionItemView collectionItemView) {
        return (y10 != null && y10.f46304a) || (songInfoNative != null && songInfoNative.getAvailableTiming() == Dk.a.None) || (collectionItemView != null && (collectionItemView instanceof RadioStation) && ((RadioStation) collectionItemView).getStreamType() == RadioStation.StreamType.HLS);
    }
}
