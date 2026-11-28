package p372Rf;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1357c;

/* JADX INFO: renamed from: Rf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5421t {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f18529a = 0;

    static {
        C5421t.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m8046a(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m8047b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(C1357c.m2282a(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
