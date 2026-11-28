package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5278g extends AbstractC21206a {
    public static final Parcelable.Creator<C5278g> CREATOR = new C5272f();

    /* JADX INFO: renamed from: a */
    public final long f18068a;

    /* JADX INFO: renamed from: b */
    public final int f18069b;

    /* JADX INFO: renamed from: c */
    public final long f18070c;

    public C5278g(long j10, int i10, long j11) {
        this.f18068a = j10;
        this.f18069b = i10;
        this.f18070c = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 8);
        parcel.writeLong(this.f18068a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f18069b);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f18070c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
