package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20852k extends AbstractC21206a {
    public static final Parcelable.Creator<C20852k> CREATOR = new C20808B();

    /* JADX INFO: renamed from: a */
    public final int f67681a;

    /* JADX INFO: renamed from: b */
    public final int f67682b;

    /* JADX INFO: renamed from: c */
    public final int f67683c;

    /* JADX INFO: renamed from: d */
    public final long f67684d;

    /* JADX INFO: renamed from: e */
    public final long f67685e;

    /* JADX INFO: renamed from: f */
    public final String f67686f;

    /* JADX INFO: renamed from: g */
    public final String f67687g;

    /* JADX INFO: renamed from: h */
    public final int f67688h;

    /* JADX INFO: renamed from: j */
    public final int f67689j;

    public C20852k(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f67681a = i10;
        this.f67682b = i11;
        this.f67683c = i12;
        this.f67684d = j10;
        this.f67685e = j11;
        this.f67686f = str;
        this.f67687g = str2;
        this.f67688h = i13;
        this.f67689j = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67681a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f67682b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67683c);
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f67684d);
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(this.f67685e);
        C17167h0.m21491s(parcel, 6, this.f67686f);
        C17167h0.m21491s(parcel, 7, this.f67687g);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f67688h);
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(this.f67689j);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
