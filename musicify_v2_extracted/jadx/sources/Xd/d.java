package Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class d extends p304oe.a {
    public static final Parcelable.Creator<d> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26348f;

    public d(String str, String str2, String str3, String str4, boolean z10, int i10) {
        C5538m.h(str);
        this.f26343a = str;
        this.f26344b = str2;
        this.f26345c = str3;
        this.f26346d = str4;
        this.f26347e = z10;
        this.f26348f = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return C5537l.a(this.f26343a, dVar.f26343a) && C5537l.a(this.f26346d, dVar.f26346d) && C5537l.a(this.f26344b, dVar.f26344b) && C5537l.a(Boolean.valueOf(this.f26347e), Boolean.valueOf(dVar.f26347e)) && this.f26348f == dVar.f26348f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26343a, this.f26344b, this.f26346d, Boolean.valueOf(this.f26347e), Integer.valueOf(this.f26348f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f26343a);
        C4609h0.s(parcel, 2, this.f26344b);
        C4609h0.s(parcel, 3, this.f26345c);
        C4609h0.s(parcel, 4, this.f26346d);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f26347e ? 1 : 0);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f26348f);
        C4609h0.y(parcel, iX);
    }
}
