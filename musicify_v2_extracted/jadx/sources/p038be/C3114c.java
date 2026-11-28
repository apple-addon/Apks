package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p146ge.C4992a;
import p146ge.C4993b;
import p304oe.a;

/* JADX INFO: renamed from: be.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3114c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4993b f35971f = new C4993b("AdBreakStatus", null);
    public static final Parcelable.Creator<C3114c> CREATOR = new c0();

    public C3114c(long j10, long j11, String str, String str2, long j12) {
        this.f35972a = j10;
        this.f35973b = j11;
        this.f35974c = str;
        this.f35975d = str2;
        this.f35976e = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3114c)) {
            return false;
        }
        C3114c c3114c = (C3114c) obj;
        return this.f35972a == c3114c.f35972a && this.f35973b == c3114c.f35973b && C4992a.d(this.f35974c, c3114c.f35974c) && C4992a.d(this.f35975d, c3114c.f35975d) && this.f35976e == c3114c.f35976e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f35972a), Long.valueOf(this.f35973b), this.f35974c, this.f35975d, Long.valueOf(this.f35976e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f35972a);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f35973b);
        C4609h0.s(parcel, 4, this.f35974c);
        C4609h0.s(parcel, 5, this.f35975d);
        C4609h0.w(parcel, 6, 8);
        parcel.writeLong(this.f35976e);
        C4609h0.y(parcel, iX);
    }
}
