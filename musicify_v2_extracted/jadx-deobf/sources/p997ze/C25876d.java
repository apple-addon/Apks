package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p006A6.C0087m;
import p134G4.C1505A;
import p195J3.C2446B;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25876d extends AbstractC21206a {
    public static final Parcelable.Creator<C25876d> CREATOR = new C25868Y();

    /* JADX INFO: renamed from: a */
    public final C25884h f89406a;

    /* JADX INFO: renamed from: b */
    public final C25877d0 f89407b;

    /* JADX INFO: renamed from: c */
    public final C25898t f89408c;

    /* JADX INFO: renamed from: d */
    public final C25887i0 f89409d;

    /* JADX INFO: renamed from: e */
    public final C25902x f89410e;

    /* JADX INFO: renamed from: f */
    public final C25904z f89411f;

    /* JADX INFO: renamed from: g */
    public final C25881f0 f89412g;

    /* JADX INFO: renamed from: h */
    public final C25847C f89413h;

    /* JADX INFO: renamed from: j */
    public final C25886i f89414j;

    /* JADX INFO: renamed from: k */
    public final C25851G f89415k;

    /* JADX INFO: renamed from: l */
    public final C25860P f89416l;

    /* JADX INFO: renamed from: x */
    public final C25849E f89417x;

    public C25876d(C25884h c25884h, C25877d0 c25877d0, C25898t c25898t, C25887i0 c25887i0, C25902x c25902x, C25904z c25904z, C25881f0 c25881f0, C25847C c25847c, C25886i c25886i, C25851G c25851g, C25860P c25860p, C25849E c25849e) {
        this.f89406a = c25884h;
        this.f89408c = c25898t;
        this.f89407b = c25877d0;
        this.f89409d = c25887i0;
        this.f89410e = c25902x;
        this.f89411f = c25904z;
        this.f89412g = c25881f0;
        this.f89413h = c25847c;
        this.f89414j = c25886i;
        this.f89415k = c25851g;
        this.f89416l = c25860p;
        this.f89417x = c25849e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25876d)) {
            return false;
        }
        C25876d c25876d = (C25876d) obj;
        return C20854l.m27418a(this.f89406a, c25876d.f89406a) && C20854l.m27418a(this.f89407b, c25876d.f89407b) && C20854l.m27418a(this.f89408c, c25876d.f89408c) && C20854l.m27418a(this.f89409d, c25876d.f89409d) && C20854l.m27418a(this.f89410e, c25876d.f89410e) && C20854l.m27418a(this.f89411f, c25876d.f89411f) && C20854l.m27418a(this.f89412g, c25876d.f89412g) && C20854l.m27418a(this.f89413h, c25876d.f89413h) && C20854l.m27418a(this.f89414j, c25876d.f89414j) && C20854l.m27418a(this.f89415k, c25876d.f89415k) && C20854l.m27418a(this.f89416l, c25876d.f89416l) && C20854l.m27418a(this.f89417x, c25876d.f89417x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89406a, this.f89407b, this.f89408c, this.f89409d, this.f89410e, this.f89411f, this.f89412g, this.f89413h, this.f89414j, this.f89415k, this.f89416l, this.f89417x});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f89406a);
        String strValueOf2 = String.valueOf(this.f89407b);
        String strValueOf3 = String.valueOf(this.f89408c);
        String strValueOf4 = String.valueOf(this.f89409d);
        String strValueOf5 = String.valueOf(this.f89410e);
        String strValueOf6 = String.valueOf(this.f89411f);
        String strValueOf7 = String.valueOf(this.f89412g);
        String strValueOf8 = String.valueOf(this.f89413h);
        String strValueOf9 = String.valueOf(this.f89414j);
        String strValueOf10 = String.valueOf(this.f89415k);
        String strValueOf11 = String.valueOf(this.f89416l);
        StringBuilder sbM226b = C0087m.m226b("AuthenticationExtensions{\n fidoAppIdExtension=", strValueOf, ", \n cableAuthenticationExtension=", strValueOf2, ", \n userVerificationMethodExtension=");
        C1505A.m2596c(sbM226b, strValueOf3, ", \n googleMultiAssertionExtension=", strValueOf4, ", \n googleSessionIdExtension=");
        C1505A.m2596c(sbM226b, strValueOf5, ", \n googleSilentVerificationExtension=", strValueOf6, ", \n devicePublicKeyExtension=");
        C1505A.m2596c(sbM226b, strValueOf7, ", \n googleTunnelServerIdExtension=", strValueOf8, ", \n googleThirdPartyPaymentExtension=");
        C1505A.m2596c(sbM226b, strValueOf9, ", \n prfExtension=", strValueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return C2446B.m3847a(sbM226b, strValueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f89406a, i10);
        C17167h0.m21490r(parcel, 3, this.f89407b, i10);
        C17167h0.m21490r(parcel, 4, this.f89408c, i10);
        C17167h0.m21490r(parcel, 5, this.f89409d, i10);
        C17167h0.m21490r(parcel, 6, this.f89410e, i10);
        C17167h0.m21490r(parcel, 7, this.f89411f, i10);
        C17167h0.m21490r(parcel, 8, this.f89412g, i10);
        C17167h0.m21490r(parcel, 9, this.f89413h, i10);
        C17167h0.m21490r(parcel, 10, this.f89414j, i10);
        C17167h0.m21490r(parcel, 11, this.f89415k, i10);
        C17167h0.m21490r(parcel, 12, this.f89416l, i10);
        C17167h0.m21490r(parcel, 13, this.f89417x, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
