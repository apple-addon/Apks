package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import ne.C20836c;
import p329Pe.C4613A;
import p799oe.C21207b;

/* JADX INFO: renamed from: Le.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3528y implements Parcelable.Creator<C3527x> {
    @Override // android.os.Parcelable.Creator
    public final C3527x createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C4613A c4613a = C3527x.f11861e;
        List<C20836c> listM27994j = C3527x.f11860d;
        String strM27991g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                c4613a = (C4613A) C21207b.m27990f(parcel, i10, C4613A.CREATOR);
            } else if (c10 == 2) {
                listM27994j = C21207b.m27994j(parcel, i10, C20836c.CREATOR);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C3527x(c4613a, listM27994j, strM27991g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C3527x[] newArray(int i10) {
        return new C3527x[i10];
    }
}
