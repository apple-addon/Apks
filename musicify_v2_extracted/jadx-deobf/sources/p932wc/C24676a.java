package p932wc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: wc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24676a implements Parcelable {
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public String f84142a;

    /* JADX INFO: renamed from: b */
    public final String f84143b;

    /* JADX INFO: renamed from: c */
    public boolean f84144c;

    /* JADX INFO: renamed from: d */
    public String f84145d;

    /* JADX INFO: renamed from: e */
    public boolean f84146e;

    /* JADX INFO: renamed from: f */
    public boolean f84147f;

    /* JADX INFO: renamed from: g */
    public boolean f84148g;

    /* JADX INFO: renamed from: h */
    public String f84149h;

    /* JADX INFO: renamed from: j */
    public final boolean f84150j;

    /* JADX INFO: renamed from: k */
    public final boolean f84151k;

    /* JADX INFO: renamed from: wc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C24676a> {
        @Override // android.os.Parcelable.Creator
        public final C24676a createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            C24676a c24676a = new C24676a(null, null, false, null, false, false, false, false, false, 1023);
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            c24676a.f84142a = string;
            c24676a.f84144c = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 == null) {
                string2 = "";
            }
            c24676a.f84145d = string2;
            c24676a.f84146e = parcel.readByte() != 0;
            c24676a.f84147f = parcel.readByte() != 0;
            c24676a.f84148g = parcel.readByte() != 0;
            String string3 = parcel.readString();
            c24676a.f84149h = string3 != null ? string3 : "";
            return c24676a;
        }

        @Override // android.os.Parcelable.Creator
        public final C24676a[] newArray(int i10) {
            return new C24676a[i10];
        }
    }

    public C24676a() {
        this(null, null, false, null, false, false, false, false, false, 1023);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24676a)) {
            return false;
        }
        C24676a c24676a = (C24676a) obj;
        return C19981l.m26521c(this.f84142a, c24676a.f84142a) && C19981l.m26521c(this.f84143b, c24676a.f84143b) && this.f84144c == c24676a.f84144c && C19981l.m26521c(this.f84145d, c24676a.f84145d) && this.f84146e == c24676a.f84146e && this.f84147f == c24676a.f84147f && this.f84148g == c24676a.f84148g && C19981l.m26521c(this.f84149h, c24676a.f84149h) && this.f84150j == c24676a.f84150j && this.f84151k == c24676a.f84151k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84151k) + C1364j.m2296b(C2448C.m3853a(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C2448C.m3853a(C1364j.m2296b(C2448C.m3853a(this.f84142a.hashCode() * 31, 31, this.f84143b), 31, this.f84144c), 31, this.f84145d), 31, this.f84146e), 31, this.f84147f), 31, this.f84148g), 31, this.f84149h), 31, this.f84150j);
    }

    public final String toString() {
        String str = this.f84149h;
        StringBuilder sb2 = new StringBuilder("Participant(identity=");
        sb2.append(this.f84142a);
        sb2.append(", uuid=");
        sb2.append(this.f84143b);
        sb2.append(", isResolvable=");
        sb2.append(this.f84144c);
        sb2.append(", displayName=");
        sb2.append(this.f84145d);
        sb2.append(", isSessionHost=");
        sb2.append(this.f84146e);
        sb2.append(", isConnected=");
        sb2.append(this.f84147f);
        sb2.append(", isLocal=");
        sb2.append(this.f84148g);
        sb2.append(", artworkUrl=");
        sb2.append(str);
        sb2.append(", isGuest=");
        sb2.append(this.f84150j);
        sb2.append(", isPendingApproval=");
        return C2501h.m3991b(sb2, this.f84151k, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        C19981l.m26525g(dest, "dest");
        dest.writeString(this.f84142a);
        dest.writeByte(this.f84144c ? (byte) 1 : (byte) 0);
        dest.writeString(this.f84145d);
        dest.writeByte(this.f84146e ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f84147f ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f84148g ? (byte) 1 : (byte) 0);
        dest.writeString(this.f84149h);
    }

    public C24676a(String str, String str2, boolean z10, String str3, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10) {
        str = (i10 & 1) != 0 ? "" : str;
        str2 = (i10 & 2) != 0 ? "" : str2;
        z10 = (i10 & 4) != 0 ? false : z10;
        str3 = (i10 & 8) != 0 ? "" : str3;
        z11 = (i10 & 16) != 0 ? false : z11;
        z12 = (i10 & 32) != 0 ? false : z12;
        z13 = (i10 & 64) != 0 ? false : z13;
        z14 = (i10 & 256) != 0 ? true : z14;
        z15 = (i10 & 512) != 0 ? false : z15;
        this.f84142a = str;
        this.f84143b = str2;
        this.f84144c = z10;
        this.f84145d = str3;
        this.f84146e = z11;
        this.f84147f = z12;
        this.f84148g = z13;
        this.f84149h = "";
        this.f84150j = z14;
        this.f84151k = z15;
    }
}
