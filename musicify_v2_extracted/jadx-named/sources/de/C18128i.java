package de;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: de.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18128i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        String strM27991g = null;
        String strM27991g2 = null;
        IBinder iBinderM28000p = null;
        C18126g c18126g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    iBinderM28000p = C21207b.m28000p(parcel, i10);
                    break;
                case 5:
                    c18126g = (C18126g) C21207b.m27990f(parcel, i10, C18126g.CREATOR);
                    break;
                case 6:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 7:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C18120a(strM27991g, strM27991g2, iBinderM28000p, c18126g, zM27996l, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C18120a[i10];
    }
}
