package p144Ge;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p047C3.C0517c0;

/* JADX INFO: renamed from: Ge.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1668c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f5439a = 0;

    static {
        C1668c.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m2798a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m2799b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(C0517c0.m955a(iDataAvail, "Parcel data not fully consumed, unread size: ", new StringBuilder(String.valueOf(iDataAvail).length() + 45)));
        }
    }
}
