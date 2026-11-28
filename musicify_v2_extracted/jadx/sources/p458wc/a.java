package p458wc;

import F9.j;
import J3.C;
import J3.C1340h;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable {
    public static final C0872a CREATOR = new C0872a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f82298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f82301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f82304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f82305h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f82306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f82307k;

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0872a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            l.g(parcel, "parcel");
            a aVar = new a(null, null, false, null, false, false, false, false, false, 1023);
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            aVar.f82298a = string;
            aVar.f82300c = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 == null) {
                string2 = "";
            }
            aVar.f82301d = string2;
            aVar.f82302e = parcel.readByte() != 0;
            aVar.f82303f = parcel.readByte() != 0;
            aVar.f82304g = parcel.readByte() != 0;
            String string3 = parcel.readString();
            aVar.f82305h = string3 != null ? string3 : "";
            return aVar;
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a() {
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
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f82298a, aVar.f82298a) && l.c(this.f82299b, aVar.f82299b) && this.f82300c == aVar.f82300c && l.c(this.f82301d, aVar.f82301d) && this.f82302e == aVar.f82302e && this.f82303f == aVar.f82303f && this.f82304g == aVar.f82304g && l.c(this.f82305h, aVar.f82305h) && this.f82306j == aVar.f82306j && this.f82307k == aVar.f82307k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82307k) + j.b(C.a(j.b(j.b(j.b(C.a(j.b(C.a(this.f82298a.hashCode() * 31, 31, this.f82299b), 31, this.f82300c), 31, this.f82301d), 31, this.f82302e), 31, this.f82303f), 31, this.f82304g), 31, this.f82305h), 31, this.f82306j);
    }

    public final String toString() {
        String str = this.f82305h;
        StringBuilder sb2 = new StringBuilder("Participant(identity=");
        sb2.append(this.f82298a);
        sb2.append(", uuid=");
        sb2.append(this.f82299b);
        sb2.append(", isResolvable=");
        sb2.append(this.f82300c);
        sb2.append(", displayName=");
        sb2.append(this.f82301d);
        sb2.append(", isSessionHost=");
        sb2.append(this.f82302e);
        sb2.append(", isConnected=");
        sb2.append(this.f82303f);
        sb2.append(", isLocal=");
        sb2.append(this.f82304g);
        sb2.append(", artworkUrl=");
        sb2.append(str);
        sb2.append(", isGuest=");
        sb2.append(this.f82306j);
        sb2.append(", isPendingApproval=");
        return C1340h.b(sb2, this.f82307k, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        l.g(dest, "dest");
        dest.writeString(this.f82298a);
        dest.writeByte(this.f82300c ? (byte) 1 : (byte) 0);
        dest.writeString(this.f82301d);
        dest.writeByte(this.f82302e ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f82303f ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f82304g ? (byte) 1 : (byte) 0);
        dest.writeString(this.f82305h);
    }

    public a(String str, String str2, boolean z10, String str3, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10) {
        str = (i10 & 1) != 0 ? "" : str;
        str2 = (i10 & 2) != 0 ? "" : str2;
        z10 = (i10 & 4) != 0 ? false : z10;
        str3 = (i10 & 8) != 0 ? "" : str3;
        z11 = (i10 & 16) != 0 ? false : z11;
        z12 = (i10 & 32) != 0 ? false : z12;
        z13 = (i10 & 64) != 0 ? false : z13;
        z14 = (i10 & 256) != 0 ? true : z14;
        z15 = (i10 & 512) != 0 ? false : z15;
        this.f82298a = str;
        this.f82299b = str2;
        this.f82300c = z10;
        this.f82301d = str3;
        this.f82302e = z11;
        this.f82303f = z12;
        this.f82304g = z13;
        this.f82305h = "";
        this.f82306j = z14;
        this.f82307k = z15;
    }
}
