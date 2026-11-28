package p519ze;

import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: renamed from: ze.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7092h extends a {
    public static final Parcelable.Creator<C7092h> CREATOR = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87474a;

    public C7092h(String str) {
        C5538m.h(str);
        this.f87474a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7092h) {
            return this.f87474a.equals(((C7092h) obj).f87474a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87474a});
    }

    public final String toString() {
        return B.a(new StringBuilder("FidoAppIdExtension{appid='"), this.f87474a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f87474a);
        C4609h0.y(parcel, iX);
    }
}
