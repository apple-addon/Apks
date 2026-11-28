package p217K4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3215h extends AbstractServiceC3214g.g<C3211d.h> {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18028b f10727f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3215h(Object obj, C18028b c18028b) {
        super(obj);
        this.f10727f = c18028b;
    }

    @Override // p217K4.AbstractServiceC3214g.g
    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: d */
    public final void mo5071d(C3211d.h hVar) {
        C3211d.h hVar2 = hVar;
        int i10 = this.f10722e & 2;
        C18028b c18028b = this.f10727f;
        if (i10 != 0) {
            c18028b.m24016b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(StoreMediaItemMapper.TABLE_NAME, C3210c.m5062a(hVar2, MediaBrowserCompat$MediaItem.CREATOR));
        c18028b.m24016b(0, bundle);
    }
}
