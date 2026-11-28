package ne;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import je.C19514d;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20831Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Bundle bundleM27985a = null;
        C20840e c20840e = null;
        int iM28001q = 0;
        C19514d[] c19514dArr = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                bundleM27985a = C21207b.m27985a(parcel, i10);
            } else if (c10 == 2) {
                c19514dArr = (C19514d[]) C21207b.m27993i(parcel, i10, C19514d.CREATOR);
            } else if (c10 == 3) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                c20840e = (C20840e) C21207b.m27990f(parcel, i10, C20840e.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        C20830Y c20830y = new C20830Y();
        c20830y.f67587a = bundleM27985a;
        c20830y.f67588b = c19514dArr;
        c20830y.f67589c = iM28001q;
        c20830y.f67590d = c20840e;
        return c20830y;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20830Y[i10];
    }
}
