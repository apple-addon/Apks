package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7086b implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<EnumC7086b> CREATOR = new C7105v();
    private final String zzb;

    /* JADX INFO: renamed from: ze.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    EnumC7086b(String str) {
        this.zzb = str;
    }

    public static EnumC7086b a(String str) throws a {
        for (EnumC7086b enumC7086b : values()) {
            if (str.equals(enumC7086b.zzb)) {
                return enumC7086b;
            }
        }
        throw new a(j.c("Attachment ", str, " not supported"));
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
