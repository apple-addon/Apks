package Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p304oe.a implements p227ke.k {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21463b;

    public g(String str, ArrayList arrayList) {
        this.f21462a = arrayList;
        this.f21463b = str;
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f21463b != null ? Status.f52822e : Status.f52826j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.t(parcel, 1, this.f21462a);
        C4609h0.s(parcel, 2, this.f21463b);
        C4609h0.y(parcel, iX);
    }
}
