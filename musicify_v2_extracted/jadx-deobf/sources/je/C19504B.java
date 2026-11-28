package je;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: je.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19504B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        boolean zM27996l4 = false;
        boolean zM27996l5 = false;
        String strM27991g = null;
        IBinder iBinderM28000p = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 2:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 3:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    iBinderM28000p = C21207b.m28000p(parcel, i10);
                    break;
                case 5:
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                case 6:
                    zM27996l4 = C21207b.m27996l(parcel, i10);
                    break;
                case 7:
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
                case '\b':
                    zM27996l5 = C21207b.m27996l(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C19503A(strM27991g, zM27996l, zM27996l2, iBinderM28000p, zM27996l3, zM27996l4, zM27996l5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C19503A[i10];
    }
}
