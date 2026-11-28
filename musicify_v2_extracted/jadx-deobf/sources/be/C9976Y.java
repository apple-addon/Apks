package be;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import me.C20653a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9976Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        double dM27998n = 0.0d;
        String strM27991g = null;
        ArrayList arrayListM27994j = null;
        int iM28001q = 0;
        ArrayList arrayListM27994j2 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 3) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 4) {
                arrayListM27994j2 = C21207b.m27994j(parcel, i10, C9998k.CREATOR);
            } else if (c10 == 5) {
                arrayListM27994j = C21207b.m27994j(parcel, i10, C20653a.CREATOR);
            } else if (c10 != 6) {
                C21207b.m28005u(parcel, i10);
            } else {
                dM27998n = C21207b.m27998n(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        C10000l c10000l = new C10000l();
        c10000l.f36583a = iM28001q;
        c10000l.f36584b = strM27991g;
        c10000l.f36585c = arrayListM27994j2;
        c10000l.f36586d = arrayListM27994j;
        c10000l.f36587e = dM27998n;
        return c10000l;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10000l[i10];
    }
}
