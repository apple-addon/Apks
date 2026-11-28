package p079db;

import J3.C;
import J3.C1340h;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0661a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56689e;

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0661a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            l.g(parcel, "parcel");
            return new a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String id2, String title, String str, boolean z10, String str2) {
        l.g(id2, "id");
        l.g(title, "title");
        this.f56685a = id2;
        this.f56686b = title;
        this.f56687c = str;
        this.f56688d = str2;
        this.f56689e = z10;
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
        return l.c(this.f56685a, aVar.f56685a) && l.c(this.f56686b, aVar.f56686b) && l.c(this.f56687c, aVar.f56687c) && l.c(this.f56688d, aVar.f56688d) && this.f56689e == aVar.f56689e;
    }

    public final int hashCode() {
        int iA = C.a(this.f56685a.hashCode() * 31, 31, this.f56686b);
        String str = this.f56687c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f56688d;
        return Boolean.hashCode(this.f56689e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditPlaylistItem(id=");
        sb2.append(this.f56685a);
        sb2.append(", title=");
        sb2.append(this.f56686b);
        sb2.append(", subtitle=");
        sb2.append(this.f56687c);
        sb2.append(", imageUrl=");
        sb2.append(this.f56688d);
        sb2.append(", isShared=");
        return C1340h.b(sb2, this.f56689e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        l.g(dest, "dest");
        dest.writeString(this.f56685a);
        dest.writeString(this.f56686b);
        dest.writeString(this.f56687c);
        dest.writeString(this.f56688d);
        dest.writeInt(this.f56689e ? 1 : 0);
    }
}
