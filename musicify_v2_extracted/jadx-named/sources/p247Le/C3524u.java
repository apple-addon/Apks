package p247Le;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Le.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3524u {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f11856a = 0;

    static {
        C3524u.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static <T extends Parcelable> T m5456a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }
}
