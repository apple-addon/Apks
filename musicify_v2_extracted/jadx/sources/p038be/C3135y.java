package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3135y extends a {
    public static final Parcelable.Creator<C3135y> CREATOR = new C3136z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3133w f36101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3133w f36102b;

    public C3135y(C3133w c3133w, C3133w c3133w2) {
        this.f36101a = c3133w;
        this.f36102b = c3133w2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3135y)) {
            return false;
        }
        C3135y c3135y = (C3135y) obj;
        return C4992a.d(this.f36101a, c3135y.f36101a) && C4992a.d(this.f36102b, c3135y.f36102b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36101a, this.f36102b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f36101a, i10);
        C4609h0.r(parcel, 3, this.f36102b, i10);
        C4609h0.y(parcel, iX);
    }
}
