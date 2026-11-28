package B2;

import J3.C1358q;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RemoteViews[] f812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f814d;

    public e(long[] jArr, RemoteViews[] remoteViewsArr) {
        this.f811a = jArr;
        this.f812b = remoteViewsArr;
        this.f813c = false;
        this.f814d = 1;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = v.U(arrayList).size();
        if (size > 1) {
            throw new IllegalArgumentException(C1358q.d(size, "View type count is set to 1, but the collection contains ", " different layout ids").toString());
        }
    }

    public e(Parcel parcel) {
        l.g(parcel, "parcel");
        int i10 = parcel.readInt();
        long[] jArr = new long[i10];
        this.f811a = jArr;
        parcel.readLongArray(jArr);
        Parcelable.Creator CREATOR = RemoteViews.CREATOR;
        l.f(CREATOR, "CREATOR");
        RemoteViews[] remoteViewsArr = new RemoteViews[i10];
        parcel.readTypedArray(remoteViewsArr, CREATOR);
        for (int i11 = 0; i11 < i10; i11++) {
            if (remoteViewsArr[i11] == null) {
                throw new IllegalArgumentException("null element found in " + remoteViewsArr + '.');
            }
        }
        this.f812b = remoteViewsArr;
        this.f813c = parcel.readInt() == 1;
        this.f814d = parcel.readInt();
    }
}
