package be;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import me.C20653a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9987e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        String strM27991g = null;
        String strM27991g2 = null;
        ArrayList<String> arrayListM27992h = null;
        String strM27991g3 = null;
        Uri uri = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        Boolean boolM27997m = null;
        Boolean boolM27997m2 = null;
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
                    C21207b.m27994j(parcel, i10, C20653a.CREATOR);
                    break;
                case 5:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 6:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    uri = (Uri) C21207b.m27990f(parcel, i10, Uri.CREATOR);
                    break;
                case '\b':
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    boolM27997m = C21207b.m27997m(parcel, i10);
                    break;
                case 11:
                    boolM27997m2 = C21207b.m27997m(parcel, i10);
                    break;
                case '\f':
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9984d(strM27991g, strM27991g2, arrayListM27992h, strM27991g3, uri, strM27991g4, strM27991g5, boolM27997m, boolM27997m2, iM28001q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9984d[i10];
    }
}
