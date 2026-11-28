package Te;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p304oe.a implements p227ke.k {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f21461c;

    public b() {
        this(2, 0, null);
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f21460b == 0 ? Status.f52822e : Status.f52826j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f21459a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f21460b);
        C4609h0.r(parcel, 3, this.f21461c, i10);
        C4609h0.y(parcel, iX);
    }

    public b(int i10, int i11, Intent intent) {
        this.f21459a = i10;
        this.f21460b = i11;
        this.f21461c = intent;
    }
}
