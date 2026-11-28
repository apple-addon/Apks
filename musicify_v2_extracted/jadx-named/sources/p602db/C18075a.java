package p602db;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: db.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18075a implements Parcelable {
    public static final Parcelable.Creator<C18075a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f58191a;

    /* JADX INFO: renamed from: b */
    public final String f58192b;

    /* JADX INFO: renamed from: c */
    public final String f58193c;

    /* JADX INFO: renamed from: d */
    public final String f58194d;

    /* JADX INFO: renamed from: e */
    public final boolean f58195e;

    /* JADX INFO: renamed from: db.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C18075a> {
        @Override // android.os.Parcelable.Creator
        public final C18075a createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new C18075a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C18075a[] newArray(int i10) {
            return new C18075a[i10];
        }
    }

    public C18075a(String id2, String title, String str, boolean z10, String str2) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(title, "title");
        this.f58191a = id2;
        this.f58192b = title;
        this.f58193c = str;
        this.f58194d = str2;
        this.f58195e = z10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18075a)) {
            return false;
        }
        C18075a c18075a = (C18075a) obj;
        return C19981l.m26521c(this.f58191a, c18075a.f58191a) && C19981l.m26521c(this.f58192b, c18075a.f58192b) && C19981l.m26521c(this.f58193c, c18075a.f58193c) && C19981l.m26521c(this.f58194d, c18075a.f58194d) && this.f58195e == c18075a.f58195e;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f58191a.hashCode() * 31, 31, this.f58192b);
        String str = this.f58193c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f58194d;
        return Boolean.hashCode(this.f58195e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EditPlaylistItem(id=");
        sb2.append(this.f58191a);
        sb2.append(", title=");
        sb2.append(this.f58192b);
        sb2.append(", subtitle=");
        sb2.append(this.f58193c);
        sb2.append(", imageUrl=");
        sb2.append(this.f58194d);
        sb2.append(", isShared=");
        return C2501h.m3991b(sb2, this.f58195e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        C19981l.m26525g(dest, "dest");
        dest.writeString(this.f58191a);
        dest.writeString(this.f58192b);
        dest.writeString(this.f58193c);
        dest.writeString(this.f58194d);
        dest.writeInt(this.f58195e ? 1 : 0);
    }
}
