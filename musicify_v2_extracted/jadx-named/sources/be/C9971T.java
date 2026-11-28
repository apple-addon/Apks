package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import ge.C18731a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9971T implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i10;
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        long jM28003s = 0;
        String strM27991g2 = null;
        Integer numM28002r = null;
        String strM27991g3 = null;
        while (true) {
            long j10 = jM28003s;
            while (true) {
                if (parcel.dataPosition() >= iM28006v) {
                    C21207b.m27995k(parcel, iM28006v);
                    return new MediaError(strM27991g2, j10, numM28002r, strM27991g3, C18731a.m24850a(strM27991g));
                }
                i10 = parcel.readInt();
                char c10 = (char) i10;
                if (c10 == 2) {
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                } else if (c10 != 3) {
                    if (c10 == 4) {
                        numM28002r = C21207b.m28002r(parcel, i10);
                    } else if (c10 == 5) {
                        strM27991g3 = C21207b.m27991g(parcel, i10);
                    } else if (c10 != 6) {
                        C21207b.m28005u(parcel, i10);
                    } else {
                        strM27991g = C21207b.m27991g(parcel, i10);
                    }
                }
            }
            jM28003s = C21207b.m28003s(parcel, i10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaError[i10];
    }
}
