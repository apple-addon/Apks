package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p006A6.C0087m;
import p138G8.C1592m;
import p206Je.C2875J;
import p206Je.C2879N;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25849E extends AbstractC21206a {
    public static final Parcelable.Creator<C25849E> CREATOR = new C25850F();

    /* JADX INFO: renamed from: a */
    public final C2875J f89395a;

    /* JADX INFO: renamed from: b */
    public final C2875J f89396b;

    /* JADX INFO: renamed from: c */
    public final C2875J f89397c;

    /* JADX INFO: renamed from: d */
    public final int f89398d;

    static {
        new C2879N(1L);
        new C2879N(2L);
        new C2879N(3L);
        new C2879N(4L);
    }

    public C25849E(C2875J c2875j, C2875J c2875j2, C2875J c2875j3, int i10) {
        this.f89395a = c2875j;
        this.f89396b = c2875j2;
        this.f89397c = c2875j3;
        this.f89398d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25849E)) {
            return false;
        }
        C25849E c25849e = (C25849E) obj;
        return C20854l.m27418a(this.f89395a, c25849e.f89395a) && C20854l.m27418a(this.f89396b, c25849e.f89396b) && C20854l.m27418a(this.f89397c, c25849e.f89397c) && this.f89398d == c25849e.f89398d;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f89398d);
        return Arrays.hashCode(new Object[]{this.f89395a, this.f89396b, this.f89397c, numValueOf});
    }

    public final String toString() {
        C2875J c2875j = this.f89395a;
        String strM16720e = C13012j.m16720e(c2875j == null ? null : c2875j.m4725u());
        C2875J c2875j2 = this.f89396b;
        String strM16720e2 = C13012j.m16720e(c2875j2 == null ? null : c2875j2.m4725u());
        C2875J c2875j3 = this.f89397c;
        String strM16720e3 = C13012j.m16720e(c2875j3 != null ? c2875j3.m4725u() : null);
        StringBuilder sbM226b = C0087m.m226b("HmacSecretExtension{coseKeyAgreement=", strM16720e, ", saltEnc=", strM16720e2, ", saltAuth=");
        sbM226b.append(strM16720e3);
        sbM226b.append(", getPinUvAuthProtocol=");
        return C1592m.m2677b(this.f89398d, "}", sbM226b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C2875J c2875j = this.f89395a;
        C17167h0.m21484l(parcel, 1, c2875j == null ? null : c2875j.m4725u());
        C2875J c2875j2 = this.f89396b;
        C17167h0.m21484l(parcel, 2, c2875j2 == null ? null : c2875j2.m4725u());
        C2875J c2875j3 = this.f89397c;
        C17167h0.m21484l(parcel, 3, c2875j3 != null ? c2875j3.m4725u() : null);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f89398d);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
