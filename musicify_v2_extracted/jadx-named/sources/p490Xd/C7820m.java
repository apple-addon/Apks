package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Xd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7820m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        ArrayList<String> arrayListM27992h = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 7:
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C7808a.a(zM27996l, strM27991g, strM27991g2, zM27996l2, strM27991g3, arrayListM27992h, zM27996l3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7808a.a[i10];
    }
}
