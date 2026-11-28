package android.support.v4.media;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import p067d.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends b {
    @Override // p067d.b
    public final void a(int i10, Bundle bundle) {
        if (bundle != null) {
            MediaSessionCompat.a(bundle);
            try {
                bundle.isEmpty();
            } catch (BadParcelableException unused) {
                bundle = null;
            }
        }
        if (i10 != 0 || bundle == null || !bundle.containsKey(StoreMediaItemMapper.TABLE_NAME)) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable(StoreMediaItemMapper.TABLE_NAME);
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
