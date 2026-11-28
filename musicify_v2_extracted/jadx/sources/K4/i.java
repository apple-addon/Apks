package K4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g.C0092g<List<C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10606f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Object obj, p067d.b bVar) {
        super(obj);
        this.f10606f = bVar;
    }

    @Override // K4.g.C0092g
    @SuppressLint({"RestrictedApi"})
    public final void d(List<C1624d.h> list) {
        List<C1624d.h> list2 = list;
        int i10 = this.f10600e & 4;
        p067d.b bVar = this.f10606f;
        if (i10 != 0 || list2 == null) {
            bVar.b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("search_results", (Parcelable[]) C1623c.b(list2, MediaBrowserCompat$MediaItem.CREATOR).toArray(new MediaBrowserCompat$MediaItem[0]));
        bVar.b(0, bundle);
    }
}
