package p519ze;

import A6.m;
import G4.A;
import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: ze.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7088d extends a {
    public static final Parcelable.Creator<C7088d> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7092h f87457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f87458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C7103t f87459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f87460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C7107x f87461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C7109z f87462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f87463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C f87464h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7093i f87465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G f87466k;
    public final P l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final E f87467x;

    public C7088d(C7092h c7092h, d0 d0Var, C7103t c7103t, i0 i0Var, C7107x c7107x, C7109z c7109z, f0 f0Var, C c10, C7093i c7093i, G g10, P p8, E e10) {
        this.f87457a = c7092h;
        this.f87459c = c7103t;
        this.f87458b = d0Var;
        this.f87460d = i0Var;
        this.f87461e = c7107x;
        this.f87462f = c7109z;
        this.f87463g = f0Var;
        this.f87464h = c10;
        this.f87465j = c7093i;
        this.f87466k = g10;
        this.l = p8;
        this.f87467x = e10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7088d)) {
            return false;
        }
        C7088d c7088d = (C7088d) obj;
        return C5537l.a(this.f87457a, c7088d.f87457a) && C5537l.a(this.f87458b, c7088d.f87458b) && C5537l.a(this.f87459c, c7088d.f87459c) && C5537l.a(this.f87460d, c7088d.f87460d) && C5537l.a(this.f87461e, c7088d.f87461e) && C5537l.a(this.f87462f, c7088d.f87462f) && C5537l.a(this.f87463g, c7088d.f87463g) && C5537l.a(this.f87464h, c7088d.f87464h) && C5537l.a(this.f87465j, c7088d.f87465j) && C5537l.a(this.f87466k, c7088d.f87466k) && C5537l.a(this.l, c7088d.l) && C5537l.a(this.f87467x, c7088d.f87467x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87457a, this.f87458b, this.f87459c, this.f87460d, this.f87461e, this.f87462f, this.f87463g, this.f87464h, this.f87465j, this.f87466k, this.l, this.f87467x});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f87457a);
        String strValueOf2 = String.valueOf(this.f87458b);
        String strValueOf3 = String.valueOf(this.f87459c);
        String strValueOf4 = String.valueOf(this.f87460d);
        String strValueOf5 = String.valueOf(this.f87461e);
        String strValueOf6 = String.valueOf(this.f87462f);
        String strValueOf7 = String.valueOf(this.f87463g);
        String strValueOf8 = String.valueOf(this.f87464h);
        String strValueOf9 = String.valueOf(this.f87465j);
        String strValueOf10 = String.valueOf(this.f87466k);
        String strValueOf11 = String.valueOf(this.l);
        StringBuilder sbB = m.b("AuthenticationExtensions{\n fidoAppIdExtension=", strValueOf, ", \n cableAuthenticationExtension=", strValueOf2, ", \n userVerificationMethodExtension=");
        A.c(sbB, strValueOf3, ", \n googleMultiAssertionExtension=", strValueOf4, ", \n googleSessionIdExtension=");
        A.c(sbB, strValueOf5, ", \n googleSilentVerificationExtension=", strValueOf6, ", \n devicePublicKeyExtension=");
        A.c(sbB, strValueOf7, ", \n googleTunnelServerIdExtension=", strValueOf8, ", \n googleThirdPartyPaymentExtension=");
        A.c(sbB, strValueOf9, ", \n prfExtension=", strValueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return B.a(sbB, strValueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f87457a, i10);
        C4609h0.r(parcel, 3, this.f87458b, i10);
        C4609h0.r(parcel, 4, this.f87459c, i10);
        C4609h0.r(parcel, 5, this.f87460d, i10);
        C4609h0.r(parcel, 6, this.f87461e, i10);
        C4609h0.r(parcel, 7, this.f87462f, i10);
        C4609h0.r(parcel, 8, this.f87463g, i10);
        C4609h0.r(parcel, 9, this.f87464h, i10);
        C4609h0.r(parcel, 10, this.f87465j, i10);
        C4609h0.r(parcel, 11, this.f87466k, i10);
        C4609h0.r(parcel, 12, this.l, i10);
        C4609h0.r(parcel, 13, this.f87467x, i10);
        C4609h0.y(parcel, iX);
    }
}
