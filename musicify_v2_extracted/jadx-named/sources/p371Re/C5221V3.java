package p371Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.V3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5221V3 implements Parcelable.Creator<C5201R3> {
    @Override // android.os.Parcelable.Creator
    public final C5201R3 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        long jM28003s = 0;
        long jM28003s2 = 0;
        byte[] bArrM27986b = null;
        String strM27991g = null;
        Bundle bundleM27985a = null;
        String strM27991g2 = null;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 2:
                    bArrM27986b = C21207b.m27986b(parcel, i10);
                    break;
                case 3:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    bundleM27985a = C21207b.m27985a(parcel, i10);
                    break;
                case 5:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 6:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 7:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5201R3(jM28003s, bArrM27986b, strM27991g, bundleM27985a, iM28001q, jM28003s2, strM27991g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5201R3[] newArray(int i10) {
        return new C5201R3[i10];
    }
}
