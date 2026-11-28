package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25902x extends AbstractC21206a {
    public static final Parcelable.Creator<C25902x> CREATOR = new C25903y();

    /* JADX INFO: renamed from: a */
    public final long f89455a;

    public C25902x(long j10) {
        this.f89455a = Long.valueOf(j10).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C25902x) && this.f89455a == ((C25902x) obj).f89455a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f89455a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 8);
        parcel.writeLong(this.f89455a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
