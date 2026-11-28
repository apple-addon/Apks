package K4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g.C0092g<C1624d.h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Object obj, p067d.b bVar) {
        super(obj);
        this.f10605f = bVar;
    }

    @Override // K4.g.C0092g
    @SuppressLint({"RestrictedApi"})
    public final void d(C1624d.h hVar) {
        C1624d.h hVar2 = hVar;
        int i10 = this.f10600e & 2;
        p067d.b bVar = this.f10605f;
        if (i10 != 0) {
            bVar.b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(StoreMediaItemMapper.TABLE_NAME, C1623c.a(hVar2, MediaBrowserCompat$MediaItem.CREATOR));
        bVar.b(0, bundle);
    }
}
