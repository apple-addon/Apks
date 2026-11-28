package p217K4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import java.util.List;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3216i extends AbstractServiceC3214g.g<List<C3211d.h>> {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18028b f10728f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3216i(Object obj, C18028b c18028b) {
        super(obj);
        this.f10728f = c18028b;
    }

    @Override // p217K4.AbstractServiceC3214g.g
    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: d */
    public final void mo5071d(List<C3211d.h> list) {
        List<C3211d.h> list2 = list;
        int i10 = this.f10722e & 4;
        C18028b c18028b = this.f10728f;
        if (i10 != 0 || list2 == null) {
            c18028b.m24016b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("search_results", (Parcelable[]) C3210c.m5063b(list2, MediaBrowserCompat$MediaItem.CREATOR).toArray(new MediaBrowserCompat$MediaItem[0]));
        c18028b.m24016b(0, bundle);
    }
}
