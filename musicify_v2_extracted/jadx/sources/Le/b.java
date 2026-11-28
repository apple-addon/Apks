package Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p304oe.a implements p227ke.k {
    public static final Parcelable.Creator<b> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f11695a;

    static {
        new b(Status.f52822e);
        CREATOR = new c();
    }

    public b(Status status) {
        this.f11695a = status;
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f11695a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f11695a, i10);
        C4609h0.y(parcel, iX);
    }
}
