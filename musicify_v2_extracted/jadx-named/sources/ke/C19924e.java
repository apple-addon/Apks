package ke;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ke.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19924e extends AbstractC21206a {
    public static final Parcelable.Creator<C19924e> CREATOR;

    /* JADX INFO: renamed from: a */
    public final int f64479a;

    /* JADX INFO: renamed from: b */
    public final int f64480b;

    /* JADX INFO: renamed from: c */
    public final int f64481c;

    /* JADX INFO: renamed from: d */
    public final boolean f64482d;

    static {
        new C19924e(-1, -1, 0, true);
        CREATOR = new C19936q();
    }

    public C19924e(int i10, int i11, int i12, boolean z10) {
        this.f64479a = i10;
        this.f64480b = i11;
        this.f64481c = i12;
        this.f64482d = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19924e)) {
            return false;
        }
        C19924e c19924e = (C19924e) obj;
        return this.f64479a == c19924e.f64479a && this.f64480b == c19924e.f64480b && this.f64481c == c19924e.f64481c && this.f64482d == c19924e.f64482d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f64479a), Integer.valueOf(this.f64480b), Integer.valueOf(this.f64481c), Boolean.valueOf(this.f64482d)});
    }

    public final String toString() {
        int i10 = this.f64479a;
        int length = String.valueOf(i10).length();
        int i11 = this.f64480b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f64481c;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.f64482d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i10);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f64479a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f64480b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f64481c);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f64482d ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
