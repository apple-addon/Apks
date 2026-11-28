package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p146ge.C4993b;
import p304oe.a;

/* JADX INFO: renamed from: be.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3130t extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4993b f36094d = new C4993b("VideoInfo", null);
    public static final Parcelable.Creator<C3130t> CREATOR = new i0();

    public C3130t(int i10, int i11, int i12) {
        this.f36095a = i10;
        this.f36096b = i11;
        this.f36097c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3130t)) {
            return false;
        }
        C3130t c3130t = (C3130t) obj;
        return this.f36096b == c3130t.f36096b && this.f36095a == c3130t.f36095a && this.f36097c == c3130t.f36097c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f36096b), Integer.valueOf(this.f36095a), Integer.valueOf(this.f36097c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f36095a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f36096b);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f36097c);
        C4609h0.y(parcel, iX);
    }
}
