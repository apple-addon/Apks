package p227ke;

import F9.k;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {
    public static final Parcelable.Creator<c> CREATOR = o.f62884a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f62859d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f62860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f62861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f62862c;

    static {
        c cVar = new c(null, false);
        cVar.f62862c = false;
        f62859d = cVar;
        new c(null, false).f62862c = true;
    }

    public c(e eVar, boolean z10) {
        this.f62860a = eVar;
        this.f62861b = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return C5537l.a(this.f62860a, cVar.f62860a) && this.f62862c == cVar.f62862c && this.f62861b == cVar.f62861b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f62860a, Boolean.valueOf(this.f62862c), Boolean.valueOf(this.f62861b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f62860a);
        return k.c(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.f62862c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f62860a, i10);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f62861b ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
