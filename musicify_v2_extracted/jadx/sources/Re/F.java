package Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p304oe.a implements Iterable<String> {
    public static final Parcelable.Creator<F> CREATOR = new H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f17241a;

    public F(Bundle bundle) {
        this.f17241a = bundle;
    }

    public final Double a0() {
        return Double.valueOf(this.f17241a.getDouble("value"));
    }

    public final Bundle b0() {
        return new Bundle(this.f17241a);
    }

    public final String d0() {
        return this.f17241a.getString("currency");
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        E e10 = new E();
        e10.f17233a = this.f17241a.keySet().iterator();
        return e10;
    }

    public final String toString() {
        return this.f17241a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.k(parcel, 2, b0());
        C4609h0.y(parcel, iX);
    }
}
