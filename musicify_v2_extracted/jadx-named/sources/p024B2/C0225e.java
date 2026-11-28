package p024B2;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import bi.C10083v;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;

/* JADX INFO: renamed from: B2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0225e {

    /* JADX INFO: renamed from: a */
    public final long[] f789a;

    /* JADX INFO: renamed from: b */
    public final RemoteViews[] f790b;

    /* JADX INFO: renamed from: c */
    public final boolean f791c;

    /* JADX INFO: renamed from: d */
    public final int f792d;

    public C0225e(long[] jArr, RemoteViews[] remoteViewsArr) {
        this.f789a = jArr;
        this.f790b = remoteViewsArr;
        this.f791c = false;
        this.f792d = 1;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = C10083v.m14438U(arrayList).size();
        if (size > 1) {
            throw new IllegalArgumentException(C2519q.m4021d(size, "View type count is set to 1, but the collection contains ", " different layout ids").toString());
        }
    }

    public C0225e(Parcel parcel) {
        C19981l.m26525g(parcel, "parcel");
        int i10 = parcel.readInt();
        long[] jArr = new long[i10];
        this.f789a = jArr;
        parcel.readLongArray(jArr);
        Parcelable.Creator CREATOR = RemoteViews.CREATOR;
        C19981l.m26524f(CREATOR, "CREATOR");
        RemoteViews[] remoteViewsArr = new RemoteViews[i10];
        parcel.readTypedArray(remoteViewsArr, CREATOR);
        for (int i11 = 0; i11 < i10; i11++) {
            if (remoteViewsArr[i11] == null) {
                throw new IllegalArgumentException("null element found in " + remoteViewsArr + '.');
            }
        }
        this.f790b = remoteViewsArr;
        this.f791c = parcel.readInt() == 1;
        this.f792d = parcel.readInt();
    }
}
