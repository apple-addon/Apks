package p267Me;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1357c;

/* JADX INFO: renamed from: Me.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3707c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f12609a = 0;

    static {
        C3707c.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m5725a(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m5726b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(C1357c.m2282a(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
