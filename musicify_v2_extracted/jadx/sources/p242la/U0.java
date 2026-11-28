package p242la;

import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements Parcelable {
    public static final Parcelable.Creator<U0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f63756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<String> f63758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f63759h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f63760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f63761k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f63762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f63763y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<U0> {
        @Override // android.os.Parcelable.Creator
        public final U0 createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            l.g(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new U0(string, string2, string3, string4, boolValueOf, parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final U0[] newArray(int i10) {
            return new U0[i10];
        }
    }

    public U0(String str, String str2, String str3, String str4, Boolean bool, String str5, List<String> list, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f63752a = str;
        this.f63753b = str2;
        this.f63754c = str3;
        this.f63755d = str4;
        this.f63756e = bool;
        this.f63757f = str5;
        this.f63758g = list;
        this.f63759h = str6;
        this.f63760j = str7;
        this.f63761k = str8;
        this.l = str9;
        this.f63762x = str10;
        this.f63763y = str11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u9 = (U0) obj;
        return l.c(this.f63752a, u9.f63752a) && l.c(this.f63753b, u9.f63753b) && l.c(this.f63754c, u9.f63754c) && l.c(this.f63755d, u9.f63755d) && l.c(this.f63756e, u9.f63756e) && l.c(this.f63757f, u9.f63757f) && l.c(this.f63758g, u9.f63758g) && l.c(this.f63759h, u9.f63759h) && l.c(this.f63760j, u9.f63760j) && l.c(this.f63761k, u9.f63761k) && l.c(this.l, u9.l) && l.c(this.f63762x, u9.f63762x) && l.c(this.f63763y, u9.f63763y);
    }

    public final int hashCode() {
        String str = this.f63752a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f63753b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f63754c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f63755d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f63756e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f63757f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.f63758g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.f63759h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f63760j;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f63761k;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.l;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f63762x;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f63763y;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArtistInfoDialogData(artistId=");
        sb2.append(this.f63752a);
        sb2.append(", artistName=");
        sb2.append(this.f63753b);
        sb2.append(", artistImageUrl=");
        sb2.append(this.f63754c);
        sb2.append(", bornOrFormed=");
        sb2.append(this.f63755d);
        sb2.append(", isGroup=");
        sb2.append(this.f63756e);
        sb2.append(", origin=");
        sb2.append(this.f63757f);
        sb2.append(", genres=");
        sb2.append(this.f63758g);
        sb2.append(", bioTitle=");
        sb2.append(this.f63759h);
        sb2.append(", bioText=");
        sb2.append(this.f63760j);
        sb2.append(", topSongsBgColorHex=");
        sb2.append(this.f63761k);
        sb2.append(", topSongsArtworkUrl=");
        sb2.append(this.l);
        sb2.append(", bioBgColorHex=");
        sb2.append(this.f63762x);
        sb2.append(", keyColorHex=");
        return B.a(sb2, this.f63763y, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        ?? BooleanValue;
        l.g(dest, "dest");
        dest.writeString(this.f63752a);
        dest.writeString(this.f63753b);
        dest.writeString(this.f63754c);
        dest.writeString(this.f63755d);
        Boolean bool = this.f63756e;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        dest.writeString(this.f63757f);
        dest.writeStringList(this.f63758g);
        dest.writeString(this.f63759h);
        dest.writeString(this.f63760j);
        dest.writeString(this.f63761k);
        dest.writeString(this.l);
        dest.writeString(this.f63762x);
        dest.writeString(this.f63763y);
    }
}
