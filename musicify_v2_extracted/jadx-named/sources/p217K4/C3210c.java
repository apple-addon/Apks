package p217K4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p960xj.C25190a;

/* JADX INFO: renamed from: K4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3210c {
    /* JADX INFO: renamed from: a */
    public static <T extends Parcelable, U extends Parcelable> T m5062a(U u9, Parcelable.Creator<T> creator) {
        if (u9 == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            u9.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static <T extends Parcelable, U extends Parcelable> ArrayList<T> m5063b(List<U> list, Parcelable.Creator<T> creator) {
        if (list == null) {
            return null;
        }
        C25190a c25190a = (ArrayList<T>) new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            c25190a.add(m5062a(list.get(i10), creator));
        }
        return c25190a;
    }
}
