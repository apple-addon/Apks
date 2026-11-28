package p102Ee;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1357c;

/* JADX INFO: renamed from: Ee.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1085q {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3392a = 0;

    static {
        C1085q.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m1799a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m1800b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(C1357c.m2282a(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1801c(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
