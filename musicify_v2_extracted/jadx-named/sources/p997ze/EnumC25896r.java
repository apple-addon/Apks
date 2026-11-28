package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1364j;

/* JADX INFO: renamed from: ze.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25896r implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<EnumC25896r> CREATOR = new C25859O();
    private final String zzb;

    /* JADX INFO: renamed from: ze.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    EnumC25896r(String str) {
        this.zzb = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC25896r m32252a(String str) throws a {
        for (EnumC25896r enumC25896r : values()) {
            if (str.equals(enumC25896r.zzb)) {
                return enumC25896r;
            }
        }
        throw new a(C1364j.m2297c("Resident key requirement ", str, " not supported"));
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
