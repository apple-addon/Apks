package Z2;

import android.widget.RemoteViews;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    public static void a(RemoteViews remoteViews, int i10, Y0 y10) {
        RemoteViews.RemoteCollectionItems.Builder viewTypeCount = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(y10.f27707c).setViewTypeCount(y10.f27708d);
        long[] jArr = y10.f27705a;
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            viewTypeCount.addItem(jArr[i11], y10.f27706b[i11]);
        }
        remoteViews.setRemoteAdapter(i10, viewTypeCount.build());
    }
}
