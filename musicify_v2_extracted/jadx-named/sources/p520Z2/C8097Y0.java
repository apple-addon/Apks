package p520Z2;

import android.widget.RemoteViews;
import bi.C10083v;
import java.util.ArrayList;

/* JADX INFO: renamed from: Z2.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8097Y0 {

    /* JADX INFO: renamed from: e */
    public static final C8097Y0 f28096e = new C8097Y0(new long[0], new RemoteViews[0], false, 1);

    /* JADX INFO: renamed from: a */
    public final long[] f28097a;

    /* JADX INFO: renamed from: b */
    public final RemoteViews[] f28098b;

    /* JADX INFO: renamed from: c */
    public final boolean f28099c;

    /* JADX INFO: renamed from: d */
    public final int f28100d;

    public C8097Y0(long[] jArr, RemoteViews[] remoteViewsArr, boolean z10, int i10) {
        this.f28097a = jArr;
        this.f28098b = remoteViewsArr;
        this.f28099c = z10;
        this.f28100d = i10;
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
        int size = C10083v.m14438U(arrayList).size();
        if (size <= this.f28100d) {
            return;
        }
        throw new IllegalArgumentException(("View type count is set to " + this.f28100d + ", but the collection contains " + size + " different layout ids").toString());
    }
}
