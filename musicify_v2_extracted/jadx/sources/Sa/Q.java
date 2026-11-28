package Sa;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements Parcelable {
    public static final Parcelable.Creator<Q> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f19232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19234c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<Q> {
        @Override // android.os.Parcelable.Creator
        public final Q createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.l.g(parcel, "parcel");
            return new Q(parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Q[] newArray(int i10) {
            return new Q[i10];
        }
    }

    public Q(Serializable value, String displayValue, String str) {
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(displayValue, "displayValue");
        this.f19232a = value;
        this.f19233b = displayValue;
        this.f19234c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return kotlin.jvm.internal.l.c(this.f19232a, q2.f19232a) && kotlin.jvm.internal.l.c(this.f19233b, q2.f19233b) && kotlin.jvm.internal.l.c(this.f19234c, q2.f19234c);
    }

    public final int hashCode() {
        int iA = J3.C.a(this.f19232a.hashCode() * 31, 31, this.f19233b);
        String str = this.f19234c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionItem(value=");
        sb2.append(this.f19232a);
        sb2.append(", displayValue=");
        sb2.append(this.f19233b);
        sb2.append(", secondaryValue=");
        return J3.B.a(sb2, this.f19234c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.l.g(dest, "dest");
        dest.writeSerializable(this.f19232a);
        dest.writeString(this.f19233b);
        dest.writeString(this.f19234c);
    }
}
