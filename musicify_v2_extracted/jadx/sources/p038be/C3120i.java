package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p146ge.C4993b;
import p304oe.a;

/* JADX INFO: renamed from: be.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3120i extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4993b f36001e = new C4993b("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<C3120i> CREATOR = new V();

    public C3120i(long j10, long j11, boolean z10, boolean z11) {
        this.f36002a = Math.max(j10, 0L);
        this.f36003b = Math.max(j11, 0L);
        this.f36004c = z10;
        this.f36005d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3120i)) {
            return false;
        }
        C3120i c3120i = (C3120i) obj;
        return this.f36002a == c3120i.f36002a && this.f36003b == c3120i.f36003b && this.f36004c == c3120i.f36004c && this.f36005d == c3120i.f36005d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f36002a), Long.valueOf(this.f36003b), Boolean.valueOf(this.f36004c), Boolean.valueOf(this.f36005d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f36002a);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f36003b);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f36004c ? 1 : 0);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f36005d ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
