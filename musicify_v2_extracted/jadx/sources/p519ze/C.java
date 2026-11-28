package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87445a;

    public C(String str) {
        C5538m.h(str);
        this.f87445a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f87445a.equals(((C) obj).f87445a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87445a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f87445a);
        C4609h0.y(parcel, iX);
    }
}
