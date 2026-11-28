package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.O3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5187O3 extends AbstractC21206a {
    public static final Parcelable.Creator<C5187O3> CREATOR = new C5182N3();

    /* JADX INFO: renamed from: a */
    public final String f17730a;

    /* JADX INFO: renamed from: b */
    public final long f17731b;

    /* JADX INFO: renamed from: c */
    public final int f17732c;

    public C5187O3(int i10, long j10, String str) {
        this.f17730a = str;
        this.f17731b = j10;
        this.f17732c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f17730a);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f17731b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f17732c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
