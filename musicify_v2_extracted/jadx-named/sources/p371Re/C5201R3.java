package p371Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.R3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5201R3 extends AbstractC21206a {
    public static final Parcelable.Creator<C5201R3> CREATOR = new C5221V3();

    /* JADX INFO: renamed from: a */
    public final long f17838a;

    /* JADX INFO: renamed from: b */
    public byte[] f17839b;

    /* JADX INFO: renamed from: c */
    public final String f17840c;

    /* JADX INFO: renamed from: d */
    public final Bundle f17841d;

    /* JADX INFO: renamed from: e */
    public final int f17842e;

    /* JADX INFO: renamed from: f */
    public final long f17843f;

    /* JADX INFO: renamed from: g */
    public String f17844g;

    public C5201R3(long j10, byte[] bArr, String str, Bundle bundle, int i10, long j11, String str2) {
        this.f17838a = j10;
        this.f17839b = bArr;
        this.f17840c = str;
        this.f17841d = bundle;
        this.f17842e = i10;
        this.f17843f = j11;
        this.f17844g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 8);
        parcel.writeLong(this.f17838a);
        C17167h0.m21484l(parcel, 2, this.f17839b);
        C17167h0.m21491s(parcel, 3, this.f17840c);
        C17167h0.m21483k(parcel, 4, this.f17841d);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f17842e);
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeLong(this.f17843f);
        C17167h0.m21491s(parcel, 7, this.f17844g);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
