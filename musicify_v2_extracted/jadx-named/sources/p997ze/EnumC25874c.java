package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1364j;

/* JADX INFO: renamed from: ze.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25874c implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");

    public static final Parcelable.Creator<EnumC25874c> CREATOR = new C25864U();
    private final String zzb;

    /* JADX INFO: renamed from: ze.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    EnumC25874c(String str) {
        this.zzb = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC25874c m32247a(String str) throws a {
        for (EnumC25874c enumC25874c : values()) {
            if (str.equals(enumC25874c.zzb)) {
                return enumC25874c;
            }
        }
        throw new a(C1364j.m2297c("Attestation conveyance preference ", str, " not supported"));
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
