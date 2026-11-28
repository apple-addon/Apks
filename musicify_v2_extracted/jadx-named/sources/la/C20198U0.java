package la;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: la.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20198U0 implements Parcelable {
    public static final Parcelable.Creator<C20198U0> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f65384a;

    /* JADX INFO: renamed from: b */
    public final String f65385b;

    /* JADX INFO: renamed from: c */
    public final String f65386c;

    /* JADX INFO: renamed from: d */
    public final String f65387d;

    /* JADX INFO: renamed from: e */
    public final Boolean f65388e;

    /* JADX INFO: renamed from: f */
    public final String f65389f;

    /* JADX INFO: renamed from: g */
    public final List<String> f65390g;

    /* JADX INFO: renamed from: h */
    public final String f65391h;

    /* JADX INFO: renamed from: j */
    public final String f65392j;

    /* JADX INFO: renamed from: k */
    public final String f65393k;

    /* JADX INFO: renamed from: l */
    public final String f65394l;

    /* JADX INFO: renamed from: x */
    public final String f65395x;

    /* JADX INFO: renamed from: y */
    public final String f65396y;

    /* JADX INFO: renamed from: la.U0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C20198U0> {
        @Override // android.os.Parcelable.Creator
        public final C20198U0 createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            C19981l.m26525g(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new C20198U0(string, string2, string3, string4, boolValueOf, parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C20198U0[] newArray(int i10) {
            return new C20198U0[i10];
        }
    }

    public C20198U0(String str, String str2, String str3, String str4, Boolean bool, String str5, List<String> list, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f65384a = str;
        this.f65385b = str2;
        this.f65386c = str3;
        this.f65387d = str4;
        this.f65388e = bool;
        this.f65389f = str5;
        this.f65390g = list;
        this.f65391h = str6;
        this.f65392j = str7;
        this.f65393k = str8;
        this.f65394l = str9;
        this.f65395x = str10;
        this.f65396y = str11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20198U0)) {
            return false;
        }
        C20198U0 c20198u0 = (C20198U0) obj;
        return C19981l.m26521c(this.f65384a, c20198u0.f65384a) && C19981l.m26521c(this.f65385b, c20198u0.f65385b) && C19981l.m26521c(this.f65386c, c20198u0.f65386c) && C19981l.m26521c(this.f65387d, c20198u0.f65387d) && C19981l.m26521c(this.f65388e, c20198u0.f65388e) && C19981l.m26521c(this.f65389f, c20198u0.f65389f) && C19981l.m26521c(this.f65390g, c20198u0.f65390g) && C19981l.m26521c(this.f65391h, c20198u0.f65391h) && C19981l.m26521c(this.f65392j, c20198u0.f65392j) && C19981l.m26521c(this.f65393k, c20198u0.f65393k) && C19981l.m26521c(this.f65394l, c20198u0.f65394l) && C19981l.m26521c(this.f65395x, c20198u0.f65395x) && C19981l.m26521c(this.f65396y, c20198u0.f65396y);
    }

    public final int hashCode() {
        String str = this.f65384a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65385b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65386c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65387d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f65388e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f65389f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.f65390g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.f65391h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f65392j;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f65393k;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f65394l;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f65395x;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f65396y;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArtistInfoDialogData(artistId=");
        sb2.append(this.f65384a);
        sb2.append(", artistName=");
        sb2.append(this.f65385b);
        sb2.append(", artistImageUrl=");
        sb2.append(this.f65386c);
        sb2.append(", bornOrFormed=");
        sb2.append(this.f65387d);
        sb2.append(", isGroup=");
        sb2.append(this.f65388e);
        sb2.append(", origin=");
        sb2.append(this.f65389f);
        sb2.append(", genres=");
        sb2.append(this.f65390g);
        sb2.append(", bioTitle=");
        sb2.append(this.f65391h);
        sb2.append(", bioText=");
        sb2.append(this.f65392j);
        sb2.append(", topSongsBgColorHex=");
        sb2.append(this.f65393k);
        sb2.append(", topSongsArtworkUrl=");
        sb2.append(this.f65394l);
        sb2.append(", bioBgColorHex=");
        sb2.append(this.f65395x);
        sb2.append(", keyColorHex=");
        return C2446B.m3847a(sb2, this.f65396y, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        ?? BooleanValue;
        C19981l.m26525g(dest, "dest");
        dest.writeString(this.f65384a);
        dest.writeString(this.f65385b);
        dest.writeString(this.f65386c);
        dest.writeString(this.f65387d);
        Boolean bool = this.f65388e;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
        dest.writeString(this.f65389f);
        dest.writeStringList(this.f65390g);
        dest.writeString(this.f65391h);
        dest.writeString(this.f65392j);
        dest.writeString(this.f65393k);
        dest.writeString(this.f65394l);
        dest.writeString(this.f65395x);
        dest.writeString(this.f65396y);
    }
}
