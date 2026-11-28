package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20836c extends AbstractC21206a {
    public static final Parcelable.Creator<C20836c> CREATOR = new C20861r();

    /* JADX INFO: renamed from: a */
    public final int f67619a;

    /* JADX INFO: renamed from: b */
    public final String f67620b;

    public C20836c(int i10, String str) {
        this.f67619a = i10;
        this.f67620b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C20836c)) {
            return false;
        }
        C20836c c20836c = (C20836c) obj;
        return c20836c.f67619a == this.f67619a && C20854l.m27418a(c20836c.f67620b, this.f67620b);
    }

    public final int hashCode() {
        return this.f67619a;
    }

    public final String toString() {
        int i10 = this.f67619a;
        int length = String.valueOf(i10).length();
        String str = this.f67620b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i10);
        sb2.append(":");
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67619a);
        C17167h0.m21491s(parcel, 2, this.f67620b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
