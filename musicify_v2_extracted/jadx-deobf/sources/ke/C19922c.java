package ke;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p118F9.C1365k;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ke.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19922c extends AbstractC21206a {
    public static final Parcelable.Creator<C19922c> CREATOR = C19934o.f64500a;

    /* JADX INFO: renamed from: d */
    public static final C19922c f64475d;

    /* JADX INFO: renamed from: a */
    public final C19924e f64476a;

    /* JADX INFO: renamed from: b */
    public final boolean f64477b;

    /* JADX INFO: renamed from: c */
    public boolean f64478c;

    static {
        C19922c c19922c = new C19922c(null, false);
        c19922c.f64478c = false;
        f64475d = c19922c;
        new C19922c(null, false).f64478c = true;
    }

    public C19922c(C19924e c19924e, boolean z10) {
        this.f64476a = c19924e;
        this.f64477b = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19922c)) {
            return false;
        }
        C19922c c19922c = (C19922c) obj;
        return C20854l.m27418a(this.f64476a, c19922c.f64476a) && this.f64478c == c19922c.f64478c && this.f64477b == c19922c.f64477b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f64476a, Boolean.valueOf(this.f64478c), Boolean.valueOf(this.f64477b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f64476a);
        return C1365k.m2299c(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.f64478c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f64476a, i10);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f64477b ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
