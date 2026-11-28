package p520Z2;

import android.widget.RemoteViews;

/* JADX INFO: renamed from: Z2.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8049A {
    /* JADX INFO: renamed from: a */
    public static void m10603a(RemoteViews remoteViews, int i10, C8097Y0 c8097y0) {
        RemoteViews.RemoteCollectionItems.Builder viewTypeCount = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(c8097y0.f28099c).setViewTypeCount(c8097y0.f28100d);
        long[] jArr = c8097y0.f28097a;
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            viewTypeCount.addItem(jArr[i11], c8097y0.f28098b[i11]);
        }
        remoteViews.setRemoteAdapter(i10, viewTypeCount.build());
    }
}
