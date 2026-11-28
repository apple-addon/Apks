package ae;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ae.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8491a extends AbstractC21206a {
    public static final Parcelable.Creator<C8491a> CREATOR = new C8493c();

    /* JADX INFO: renamed from: a */
    public final int f29467a;

    /* JADX INFO: renamed from: b */
    public final int f29468b;

    /* JADX INFO: renamed from: c */
    public final Bundle f29469c;

    public C8491a(int i10, int i11, Bundle bundle) {
        this.f29467a = i10;
        this.f29468b = i11;
        this.f29469c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f29467a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f29468b);
        C17167h0.m21483k(parcel, 3, this.f29469c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
