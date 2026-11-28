package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum r implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<r> CREATOR = new O();
    private final String zzb;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    r(String str) {
        this.zzb = str;
    }

    public static r a(String str) throws a {
        for (r rVar : values()) {
            if (str.equals(rVar.zzb)) {
                return rVar;
            }
        }
        throw new a(j.c("Resident key requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.zzb);
    }
}
