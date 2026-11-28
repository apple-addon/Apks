package ge;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ge.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18735e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        boolean zM27996l4 = false;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 3:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                case 11:
                    zM27996l4 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C18734d(iM28001q, zM27996l, zM27996l2, strM27991g, strM27991g2, strM27991g3, strM27991g4, strM27991g5, zM27996l3, zM27996l4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C18734d[i10];
    }
}
