package Z2;

import android.widget.RemoteViews;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f27704e = new Y0(new long[0], new RemoteViews[0], false, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f27705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RemoteViews[] f27706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27708d;

    public Y0(long[] jArr, RemoteViews[] remoteViewsArr, boolean z10, int i10) {
        this.f27705a = jArr;
        this.f27706b = remoteViewsArr;
        this.f27707c = z10;
        this.f27708d = i10;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("View type count must be >= 1");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = p042bi.v.U(arrayList).size();
        if (size <= this.f27708d) {
            return;
        }
        throw new IllegalArgumentException(("View type count is set to " + this.f27708d + ", but the collection contains " + size + " different layout ids").toString());
    }
}
