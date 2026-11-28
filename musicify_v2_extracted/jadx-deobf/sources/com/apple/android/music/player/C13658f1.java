package com.apple.android.music.player;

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
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15495G;
import java.io.ByteArrayOutputStream;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0876h;
import p086Dk.EnumC0910a;
import p112F3.C1255m;
import p118F9.C1369o;
import p150H.C1787a;
import p209Jh.C2925e;
import p209Jh.C2927g;
import p347Qb.C4777a;
import p979yh.C25431a;
import p987z3.C25738q;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.player.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13658f1 {

    /* JADX INFO: renamed from: com.apple.android.music.player.f1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0875g<C10530b<CollectionItemView>, CollectionItemView> {
        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final CollectionItemView mo32311apply(C10530b<CollectionItemView> c10530b) throws Throwable {
            return c10530b.m15174a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.f1$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC0876h<C10530b<CollectionItemView>> {
        @Override // p083Dh.InterfaceC0876h
        public final boolean test(C10530b<CollectionItemView> c10530b) throws Throwable {
            return !c10530b.m15175b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17308a(PlayerActivity playerActivity) {
        boolean z10 = playerActivity.mo15807y0() != null ? !playerActivity.mo15807y0().getFitsSystemWindows() : false;
        TypedValue typedValue = new TypedValue();
        boolean z11 = playerActivity.getTheme().resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true) ? Boolean.parseBoolean(typedValue.coerceToString().toString()) : true;
        boolean z12 = playerActivity.getTheme().resolveAttribute(R.attr.windowTranslucentStatus, typedValue, true) ? Boolean.parseBoolean(typedValue.coerceToString().toString()) : false;
        if (!z12) {
            z12 = (playerActivity.getWindow().getDecorView().getSystemUiVisibility() & 1024) == 1024;
        }
        return z10 && z12 && z11;
    }

    /* JADX INFO: renamed from: b */
    public static int m17309b(int i10, boolean z10) {
        if (z10) {
            return i10 == 3 ? 1 : 0;
        }
        return 2;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC25705F.b m17310c(int... iArr) {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i10 : iArr) {
            C1255m.m2211y(!false);
            sparseBooleanArray.append(i10, true);
        }
        C1255m.m2211y(!false);
        return new InterfaceC25705F.b(new C25738q(sparseBooleanArray));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static PlaybackItem m17311d(C25746y c25746y, PlaybackItem playbackItem, InterfaceC0873e<CollectionItemView> interfaceC0873e) {
        String string;
        long j10;
        Bundle bundle = c25746y.f89108J;
        if (bundle != null) {
            string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
            j10 = c25746y.f89108J.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
        } else {
            string = null;
            j10 = 0;
        }
        boolean z10 = playbackItem == null || !((string == null || string.equals(playbackItem.getId())) && (j10 == 0 || j10 == playbackItem.getPersistentId()));
        PlaybackItem playbackItemM17259b = C13616P.m17259b(c25746y);
        if (z10) {
            BaseContentItem baseContentItem = (BaseContentItem) playbackItemM17259b;
            baseContentItem.setStrictLibraryInstance(string == null && j10 != 0);
            new C2927g(new C2925e(C1369o.m2327x(baseContentItem).m32294i(C25431a.m31570a()), new b()), new a()).m32271a(interfaceC0873e, new C1787a(8));
        }
        return playbackItemM17259b;
    }

    /* JADX INFO: renamed from: e */
    public static void m17312e(View... viewArr) {
        if (viewArr == null || viewArr.length <= 0) {
            return;
        }
        for (View view : viewArr) {
            view.setLayerType(0, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m17313f(View view) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(C15495G.f52497p, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.draw(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        bundle.putByteArray(C15495G.f52502u, byteArrayOutputStream.toByteArray());
        bitmapCreateBitmap.recycle();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        bundle.putInt(C15495G.f52498q, i10);
        bundle.putInt(C15495G.f52499r, i11);
        bundle.putInt(C15495G.f52500s, view.getWidth());
        bundle.putInt(C15495G.f52501t, view.getHeight());
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public static void m17314g(ActivityC9033t activityC9033t, PlayerMainFragment.EnumC13745l enumC13745l) {
        if (activityC9033t != null) {
            View decorView = activityC9033t.getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (enumC13745l == PlayerMainFragment.EnumC13745l.LYRICS) {
                if ((systemUiVisibility & 2) == 0) {
                    decorView.setSystemUiVisibility(systemUiVisibility | 4098);
                }
            } else if ((systemUiVisibility & 2) == 2) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-4099));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m17315h(PlaybackItem playbackItem, PlaybackItem playbackItem2) {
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

    /* JADX INFO: renamed from: i */
    public static boolean m17316i(PlaybackItem playbackItem) {
        if (playbackItem == null) {
            return false;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            return playbackItem.hasLyrics() || playbackItem.hasCustomLyrics();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static void m17317j(InterfaceC25705F interfaceC25705F, C13638Y0 c13638y0) {
        boolean z10 = false;
        c13638y0.f47578e = interfaceC25705F.mo4110h(7) || interfaceC25705F.mo4110h(6);
        c13638y0.notifyPropertyChanged(C13449BR.hasPrevious);
        c13638y0.f47579f = interfaceC25705F.mo4095Z() + 1 < interfaceC25705F.getCurrentTimeline().mo3618o() || interfaceC25705F.getRepeatMode() != 0;
        c13638y0.notifyPropertyChanged(C13449BR.hasNext);
        if (interfaceC25705F.mo4110h(11) && interfaceC25705F.mo4110h(12)) {
            z10 = true;
        }
        c13638y0.f47581h = z10;
        c13638y0.notifyPropertyChanged(C13449BR.seekable);
        c13638y0.f47584l = interfaceC25705F.mo4110h(14);
        c13638y0.notifyPropertyChanged(C13449BR.shuffleActionAllowed);
        c13638y0.f47586y = interfaceC25705F.mo4110h(15);
        c13638y0.notifyPropertyChanged(C13449BR.repeatActionAllowed);
        c13638y0.notifyChange();
    }

    /* JADX INFO: renamed from: k */
    public static void m17318k(View... viewArr) {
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

    /* JADX INFO: renamed from: l */
    public static boolean m17319l(C13638Y0 c13638y0, SongInfo.SongInfoNative songInfoNative, CollectionItemView collectionItemView) {
        return (c13638y0 != null && c13638y0.f47574a) || (songInfoNative != null && songInfoNative.getAvailableTiming() == EnumC0910a.None) || (collectionItemView != null && (collectionItemView instanceof RadioStation) && ((RadioStation) collectionItemView).getStreamType() == RadioStation.StreamType.HLS);
    }
}
