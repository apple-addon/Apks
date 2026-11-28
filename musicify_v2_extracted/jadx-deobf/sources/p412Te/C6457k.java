package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import je.C19512b;
import ne.C20812F;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Te.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6457k extends AbstractC21206a {
    public static final Parcelable.Creator<C6457k> CREATOR = new C6458l();

    /* JADX INFO: renamed from: a */
    public final int f21732a;

    /* JADX INFO: renamed from: b */
    public final C19512b f21733b;

    /* JADX INFO: renamed from: c */
    public final C20812F f21734c;

    public C6457k(int i10, C19512b c19512b, C20812F c20812f) {
        this.f21732a = i10;
        this.f21733b = c19512b;
        this.f21734c = c20812f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f21732a);
        C17167h0.m21490r(parcel, 2, this.f21733b, i10);
        C17167h0.m21490r(parcel, 3, this.f21734c, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
