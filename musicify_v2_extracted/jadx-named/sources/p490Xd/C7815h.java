package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Xd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7815h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        int iM28001q = 0;
        boolean zM27996l2 = false;
        C7808a.d dVar = null;
        C7808a.a aVar = null;
        String strM27991g = null;
        C7808a.c cVar = null;
        C7808a.b bVar = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    dVar = (C7808a.d) C21207b.m27990f(parcel, i10, C7808a.d.CREATOR);
                    break;
                case 2:
                    aVar = (C7808a.a) C21207b.m27990f(parcel, i10, C7808a.a.CREATOR);
                    break;
                case 3:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 6:
                    cVar = (C7808a.c) C21207b.m27990f(parcel, i10, C7808a.c.CREATOR);
                    break;
                case 7:
                    bVar = (C7808a.b) C21207b.m27990f(parcel, i10, C7808a.b.CREATOR);
                    break;
                case '\b':
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C7808a(dVar, aVar, strM27991g, zM27996l, iM28001q, cVar, bVar, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7808a[i10];
    }
}
