package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25875c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        byte[] bArrM27986b = null;
        byte[] bArrM27986b2 = null;
        byte[] bArrM27986b3 = null;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 == 2) {
                bArrM27986b = C21207b.m27986b(parcel, i10);
            } else if (c10 == 3) {
                bArrM27986b2 = C21207b.m27986b(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                bArrM27986b3 = C21207b.m27986b(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25873b0(jM28003s, bArrM27986b, bArrM27986b2, bArrM27986b3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25873b0[i10];
    }
}
