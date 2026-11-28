package p519ze;

import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: renamed from: ze.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7097m extends a {
    public static final Parcelable.Creator<C7097m> CREATOR = new L();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f87495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f87496c;

    public C7097m(String str, String str2, String str3) {
        C5538m.h(str);
        this.f87494a = str;
        C5538m.h(str2);
        this.f87495b = str2;
        this.f87496c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7097m)) {
            return false;
        }
        C7097m c7097m = (C7097m) obj;
        return C5537l.a(this.f87494a, c7097m.f87494a) && C5537l.a(this.f87495b, c7097m.f87495b) && C5537l.a(this.f87496c, c7097m.f87496c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87494a, this.f87495b, this.f87496c});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PublicKeyCredentialRpEntity{\n id='");
        sb2.append(this.f87494a);
        sb2.append("', \n name='");
        sb2.append(this.f87495b);
        sb2.append("', \n icon='");
        return B.a(sb2, this.f87496c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f87494a);
        C4609h0.s(parcel, 3, this.f87495b);
        C4609h0.s(parcel, 4, this.f87496c);
        C4609h0.y(parcel, iX);
    }
}
