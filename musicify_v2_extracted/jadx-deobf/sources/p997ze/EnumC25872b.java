package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1364j;

/* JADX INFO: renamed from: ze.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25872b implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<EnumC25872b> CREATOR = new C25900v();
    private final String zzb;

    /* JADX INFO: renamed from: ze.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    EnumC25872b(String str) {
        this.zzb = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC25872b m32246a(String str) throws a {
        for (EnumC25872b enumC25872b : values()) {
            if (str.equals(enumC25872b.zzb)) {
                return enumC25872b;
            }
        }
        throw new a(C1364j.m2297c("Attachment ", str, " not supported"));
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
