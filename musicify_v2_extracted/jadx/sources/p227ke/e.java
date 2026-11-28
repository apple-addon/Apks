package p227ke;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f62866d;

    static {
        new e(-1, -1, 0, true);
        CREATOR = new q();
    }

    public e(int i10, int i11, int i12, boolean z10) {
        this.f62863a = i10;
        this.f62864b = i11;
        this.f62865c = i12;
        this.f62866d = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f62863a == eVar.f62863a && this.f62864b == eVar.f62864b && this.f62865c == eVar.f62865c && this.f62866d == eVar.f62866d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f62863a), Integer.valueOf(this.f62864b), Integer.valueOf(this.f62865c), Boolean.valueOf(this.f62866d)});
    }

    public final String toString() {
        int i10 = this.f62863a;
        int length = String.valueOf(i10).length();
        int i11 = this.f62864b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f62865c;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.f62866d;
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
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f62863a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f62864b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f62865c);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f62866d ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
