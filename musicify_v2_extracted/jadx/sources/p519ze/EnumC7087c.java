package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7087c implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");

    public static final Parcelable.Creator<EnumC7087c> CREATOR = new U();
    private final String zzb;

    /* JADX INFO: renamed from: ze.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    EnumC7087c(String str) {
        this.zzb = str;
    }

    public static EnumC7087c a(String str) throws a {
        for (EnumC7087c enumC7087c : values()) {
            if (str.equals(enumC7087c.zzb)) {
                return enumC7087c;
            }
        }
        throw new a(j.c("Attestation conveyance preference ", str, " not supported"));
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
