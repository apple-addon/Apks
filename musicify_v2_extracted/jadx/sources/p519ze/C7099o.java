package p519ze;

import H.C1151a;
import J3.B;
import Je.J;
import Je.K;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: renamed from: ze.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7099o extends a {
    public static final Parcelable.Creator<C7099o> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f87497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f87498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f87499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f87500d;

    public C7099o(String str, String str2, String str3, byte[] bArr) {
        C5538m.h(bArr);
        this.f87497a = K.s(bArr.length, bArr);
        C5538m.h(str);
        this.f87498b = str;
        this.f87499c = str2;
        C5538m.h(str3);
        this.f87500d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7099o)) {
            return false;
        }
        C7099o c7099o = (C7099o) obj;
        return C5537l.a(this.f87497a, c7099o.f87497a) && C5537l.a(this.f87498b, c7099o.f87498b) && C5537l.a(this.f87499c, c7099o.f87499c) && C5537l.a(this.f87500d, c7099o.f87500d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87497a, this.f87498b, this.f87499c, this.f87500d});
    }

    public final String toString() {
        StringBuilder sbH = C1151a.h("PublicKeyCredentialUserEntity{\n id=", j.e(this.f87497a.u()), ", \n name='");
        sbH.append(this.f87498b);
        sbH.append("', \n icon='");
        sbH.append(this.f87499c);
        sbH.append("', \n displayName='");
        return B.a(sbH, this.f87500d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.l(parcel, 2, this.f87497a.u());
        C4609h0.s(parcel, 3, this.f87498b);
        C4609h0.s(parcel, 4, this.f87499c);
        C4609h0.s(parcel, 5, this.f87500d);
        C4609h0.y(parcel, iX);
    }
}
