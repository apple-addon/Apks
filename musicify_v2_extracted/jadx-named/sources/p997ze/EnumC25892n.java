package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p118F9.C1364j;

/* JADX INFO: renamed from: ze.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25892n implements Parcelable {
    PUBLIC_KEY;

    public static final Parcelable.Creator<EnumC25892n> CREATOR = new C25857M();
    private final String zzb = "public-key";

    /* JADX INFO: renamed from: ze.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    /* JADX INFO: renamed from: a */
    public static EnumC25892n m32251a(String str) throws a {
        for (EnumC25892n enumC25892n : values()) {
            if (str.equals(enumC25892n.zzb)) {
                return enumC25892n;
            }
        }
        throw new a(C1364j.m2297c("PublicKeyCredentialType ", str, " not supported"));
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
