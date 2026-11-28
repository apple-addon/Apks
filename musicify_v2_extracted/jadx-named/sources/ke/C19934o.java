package ke;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ke.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19934o implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public static final C19934o f64500a = new C19934o();

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() != -204102970) {
            parcel.setDataPosition(iDataPosition - 4);
            return C19922c.f64475d;
        }
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        C19924e c19924e = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                c19924e = (C19924e) C21207b.m27990f(parcel, i10, C19924e.CREATOR);
            } else if (c10 != 2) {
                C21207b.m28005u(parcel, i10);
            } else {
                zM27996l = C21207b.m27996l(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C19922c(c19924e, zM27996l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new C19922c[i10];
    }
}
