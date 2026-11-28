package p371Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5314m extends AbstractC21206a {
    public static final Parcelable.Creator<C5314m> CREATOR = new C5332p();

    /* JADX INFO: renamed from: a */
    public final Bundle f18219a;

    public C5314m(Bundle bundle) {
        this.f18219a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21483k(parcel, 1, this.f18219a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
