package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18732b;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9994i extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final long f36560a;

    /* JADX INFO: renamed from: b */
    public final long f36561b;

    /* JADX INFO: renamed from: c */
    public final boolean f36562c;

    /* JADX INFO: renamed from: d */
    public final boolean f36563d;

    /* JADX INFO: renamed from: e */
    public static final C18732b f36559e = new C18732b("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<C9994i> CREATOR = new C9973V();

    public C9994i(long j10, long j11, boolean z10, boolean z11) {
        this.f36560a = Math.max(j10, 0L);
        this.f36561b = Math.max(j11, 0L);
        this.f36562c = z10;
        this.f36563d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9994i)) {
            return false;
        }
        C9994i c9994i = (C9994i) obj;
        return this.f36560a == c9994i.f36560a && this.f36561b == c9994i.f36561b && this.f36562c == c9994i.f36562c && this.f36563d == c9994i.f36563d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f36560a), Long.valueOf(this.f36561b), Boolean.valueOf(this.f36562c), Boolean.valueOf(this.f36563d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f36560a);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f36561b);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f36562c ? 1 : 0);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f36563d ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
