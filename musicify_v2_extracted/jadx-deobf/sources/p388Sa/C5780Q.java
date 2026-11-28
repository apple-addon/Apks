package p388Sa;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: Sa.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5780Q implements Parcelable {
    public static final Parcelable.Creator<C5780Q> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final Serializable f19479a;

    /* JADX INFO: renamed from: b */
    public final String f19480b;

    /* JADX INFO: renamed from: c */
    public final String f19481c;

    /* JADX INFO: renamed from: Sa.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C5780Q> {
        @Override // android.os.Parcelable.Creator
        public final C5780Q createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new C5780Q(parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C5780Q[] newArray(int i10) {
            return new C5780Q[i10];
        }
    }

    public C5780Q(Serializable value, String displayValue, String str) {
        C19981l.m26525g(value, "value");
        C19981l.m26525g(displayValue, "displayValue");
        this.f19479a = value;
        this.f19480b = displayValue;
        this.f19481c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5780Q)) {
            return false;
        }
        C5780Q c5780q = (C5780Q) obj;
        return C19981l.m26521c(this.f19479a, c5780q.f19479a) && C19981l.m26521c(this.f19480b, c5780q.f19480b) && C19981l.m26521c(this.f19481c, c5780q.f19481c);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f19479a.hashCode() * 31, 31, this.f19480b);
        String str = this.f19481c;
        return iM3853a + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionItem(value=");
        sb2.append(this.f19479a);
        sb2.append(", displayValue=");
        sb2.append(this.f19480b);
        sb2.append(", secondaryValue=");
        return C2446B.m3847a(sb2, this.f19481c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        C19981l.m26525g(dest, "dest");
        dest.writeSerializable(this.f19479a);
        dest.writeString(this.f19480b);
        dest.writeString(this.f19481c);
    }
}
