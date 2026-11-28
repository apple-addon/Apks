package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1364j;

/* JADX INFO: renamed from: ze.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25899u implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<EnumC25899u> CREATOR = new C25866W();
    private final String zze;

    EnumC25899u(String str) {
        this.zze = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC25899u m32254a(String str) throws C25867X {
        for (EnumC25899u enumC25899u : values()) {
            if (str.equals(enumC25899u.zze)) {
                return enumC25899u;
            }
        }
        throw new C25867X(C1364j.m2297c("User verification requirement ", str, " not supported"));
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
