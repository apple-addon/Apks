package p519ze;

import A6.m;
import Je.J;
import Je.N;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f87446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f87447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f87448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f87449d;

    static {
        new N(1L);
        new N(2L);
        new N(3L);
        new N(4L);
    }

    public E(J j10, J j11, J j12, int i10) {
        this.f87446a = j10;
        this.f87447b = j11;
        this.f87448c = j12;
        this.f87449d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return C5537l.a(this.f87446a, e10.f87446a) && C5537l.a(this.f87447b, e10.f87447b) && C5537l.a(this.f87448c, e10.f87448c) && this.f87449d == e10.f87449d;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f87449d);
        return Arrays.hashCode(new Object[]{this.f87446a, this.f87447b, this.f87448c, numValueOf});
    }

    public final String toString() {
        J j10 = this.f87446a;
        String strE = j.e(j10 == null ? null : j10.u());
        J j11 = this.f87447b;
        String strE2 = j.e(j11 == null ? null : j11.u());
        J j12 = this.f87448c;
        String strE3 = j.e(j12 != null ? j12.u() : null);
        StringBuilder sbB = m.b("HmacSecretExtension{coseKeyAgreement=", strE, ", saltEnc=", strE2, ", saltAuth=");
        sbB.append(strE3);
        sbB.append(", getPinUvAuthProtocol=");
        return G8.m.b(this.f87449d, "}", sbB);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        J j10 = this.f87446a;
        C4609h0.l(parcel, 1, j10 == null ? null : j10.u());
        J j11 = this.f87447b;
        C4609h0.l(parcel, 2, j11 == null ? null : j11.u());
        J j12 = this.f87448c;
        C4609h0.l(parcel, 3, j12 != null ? j12.u() : null);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f87449d);
        C4609h0.y(parcel, iX);
    }
}
