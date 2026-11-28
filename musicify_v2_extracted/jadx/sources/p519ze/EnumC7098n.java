package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7098n implements Parcelable {
    PUBLIC_KEY;

    public static final Parcelable.Creator<EnumC7098n> CREATOR = new M();
    private final String zzb = "public-key";

    /* JADX INFO: renamed from: ze.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    public static EnumC7098n a(String str) throws a {
        for (EnumC7098n enumC7098n : values()) {
            if (str.equals(enumC7098n.zzb)) {
                return enumC7098n;
            }
        }
        throw new a(j.c("PublicKeyCredentialType ", str, " not supported"));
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
