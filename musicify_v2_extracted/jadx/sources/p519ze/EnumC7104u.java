package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7104u implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<EnumC7104u> CREATOR = new W();
    private final String zze;

    EnumC7104u(String str) {
        this.zze = str;
    }

    public static EnumC7104u a(String str) throws X {
        for (EnumC7104u enumC7104u : values()) {
            if (str.equals(enumC7104u.zze)) {
                return enumC7104u;
            }
        }
        throw new X(j.c("User verification requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.zze);
    }
}
