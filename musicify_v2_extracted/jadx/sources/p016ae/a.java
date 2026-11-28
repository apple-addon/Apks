package p016ae;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p304oe.a {
    public static final Parcelable.Creator<a> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f29055c;

    public a(int i10, int i11, Bundle bundle) {
        this.f29053a = i10;
        this.f29054b = i11;
        this.f29055c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f29053a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f29054b);
        C4609h0.k(parcel, 3, this.f29055c);
        C4609h0.y(parcel, iX);
    }
}
